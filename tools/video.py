#!/usr/bin/env python3
"""Makes the 60-second introduction video of Ultimate Doors from real gameplay, without a graphics card.

  ./gradlew runFilm -Pfilm          starts the game on the display FILM_DISPLAY, in the world runs/film/saves/film (seed 2024)
  tools/video.py shoot [scene...]   plays the scenes in this game and records them to runs/film/video/<scene>.mkv
  tools/video.py edit               adds the captions and the cards: runs/film/video/ultimate-doors-intro.mp4

Needs Xvfb, ffmpeg, Pillow and the Noto Sans CJK font. The game runs at a quarter of its speed (/tick rate 5) and the
film is sped up four times. The method and the editing come from tools/video.py of Universal Advanced Finder.
"""
import concurrent.futures as cf
import glob, os, socket, subprocess, sys, time

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
OUT = f"{ROOT}/runs/film/video"
DISPLAY = os.environ.get("FILM_DISPLAY", ":95")
SLOW = 4  # times slower than normal while recording
VERSION = "1.1.1"
X, Y, Z = -1318, 88, 662  # the middle of the walls, in front of a poplar grove; the camera is in the north


class Game:
    """The running game: see tests/film/java/ultimatedoors/tests/Film.java."""
    def __init__(self):
        self.socket = socket.create_connection(("127.0.0.1", 25800)); self.file = self.socket.makefile("rw", encoding="utf-8")
        while self.c("ready") != "true": time.sleep(1)
        self.c("options")

    def c(self, *command):
        self.file.write("\t".join(map(str, command)) + "\n"); self.file.flush(); answer = self.file.readline().strip()
        assert not answer.startswith("ERROR"), f"{command}: {answer}"
        return answer

    def s(self, command): return self.c("s", command)
    def speed(self, slow): self.s(f"tick rate {20 // SLOW if slow else 20}")
    def go(self, x, y, z, yaw, pitch, wait=2):
        self.s(f"tp @a {x} {y} {z} {yaw} {pitch}"); time.sleep(wait); self.c("cam", x, y, z, yaw, pitch); time.sleep(0.3)

    def glide(self, a, b, seconds, command="cam", at=()):
        """Moves the camera, or only turns it; at: what to do on the way, (seconds of the film, function). All times are those of the film."""
        start, at = time.time(), list(at)
        while True:
            now = (time.time() - start) / SLOW; u = min(1, now / seconds); e = u * u * (3 - 2 * u)
            while at and now >= at[0][0]: at.pop(0)[1]()
            if a: self.c(command, *(round(p + (q - p) * e, 4) for p, q in zip(a, b)))
            if u >= 1: break
            time.sleep(0.015)
        for _, action in at: action()

    def wait(self, seconds, at=()): self.glide(None, None, seconds, at=at)
    def shot(self, name): subprocess.run(["import", "-display", DISPLAY, "-window", "root", "-resize", "960", f"{OUT}/{name}.png"], check=True)

    def clear(self):
        self.s(f"fill {X - 17} {Y} {Z - 22} {X + 17} {Y + 9} {Z + 4} air"); self.s(f"fill {X - 17} {Y - 1} {Z - 22} {X + 17} {Y - 1} {Z + 3} grass_block")
        self.s(f"fill {X - 17} {Y - 3} {Z - 22} {X + 17} {Y - 2} {Z + 3} dirt")
        self.s("kill @e[type=item]"); self.s("kill @e[type=experience_orb]"); self.s("clear @a"); self.s("time set 3000"); self.s("weather clear")

    def record(self, name): return Recording(self, name)


class Recording:
    def __init__(self, game, name): self.game, self.name = game, name
    def __enter__(self):
        self.game.speed(slow=True); time.sleep(0.5)
        self.p = subprocess.Popen(["ffmpeg", "-loglevel", "error", "-y", "-f", "x11grab", "-draw_mouse", "0", "-framerate", "15", "-video_size", "1920x1080", "-i", DISPLAY,
                                   "-c:v", "libx264", "-preset", "ultrafast", "-crf", "12", f"{OUT}/{self.name}.mkv"], stdin=subprocess.PIPE)
        self.start = time.time() + 0.4; time.sleep(0.8); self.marks, self.frames = [], int(self.game.c("frames"))
        return self
    def mark(self, what): self.marks.append(f"{what} {(time.time() - self.start) / SLOW:.1f}")
    def __exit__(self, *_):
        time.sleep(0.5); frames = int(self.game.c("frames")) - self.frames; fps = frames / (time.time() - self.start) * SLOW
        self.mark("end"); self.p.communicate(b"q"); self.game.speed(slow=False)
        print(f"{self.name}: {', '.join(self.marks)} ({fps:.0f} fps in the film)", flush=True)


def door(t, id, x, height, y=Y, z=Z):
    """Closed, on the ground, seen from the outside."""
    if height == 1: t.s(f"setblock {x} {y} {z} {id}[facing=south]")
    if height == 2:
        for half, dy in (("lower", 0), ("upper", 1)): t.s(f"setblock {x} {y + dy} {z} {id}[facing=south,half={half}] strict")
    if height == 3:
        for third, dy in (("lower", 0), ("middle", 1), ("upper", 2)): t.s(f"setblock {x} {y + dy} {z} {id}[facing=south,third={third}] strict")


def wall(t, doors, height, brick="stone_bricks", top="spruce_planks"):
    """The doors with a pillar on each side of them. Returns the x of each."""
    t.clear(); left = X - len(doors); xs = [left + 1 + 2 * i for i in range(len(doors))]
    t.s(f"fill {left} {Y} {Z} {left + 2 * len(doors)} {Y + height} {Z} {brick}")
    t.s(f"fill {left - 1} {Y + height + 1} {Z - 1} {left + 2 * len(doors) + 1} {Y + height + 1} {Z + 1} {top.replace('_planks', '')}_slab")
    t.s(f"fill {left} {Y - 1} {Z - 1} {left + 2 * len(doors)} {Y - 1} {Z - 1} {top.replace('purpur', 'purpur_block')}")
    for x, (id, h) in zip(xs, doors):
        t.s(f"fill {x} {Y} {Z} {x} {Y + h - 1} {Z} air"); door(t, id, x, h)
        t.s(f"setblock {x} {Y - 1} {Z} smooth_stone")
    for x in range(left, left + 2 * len(doors) + 1, 4): t.s(f"setblock {x} {Y + height} {Z - 1} lantern[hanging=true]")
    for x in (left - 1, left + 2 * len(doors) + 1): t.s(f"fill {x} {Y} {Z} {x} {Y + 1} {Z} oak_leaves[persistent=true]")
    return xs


def power(t, xs, on):
    """Redstone under the doors."""
    for x in xs: t.s(f"setblock {x} {Y - 1} {Z} {'redstone_block' if on else 'smooth_stone'}")
def wave(t, xs, start, step, on): return [(start + i * step, lambda x=x: power(t, [x], on)) for i, x in enumerate(xs)]


def view(t, mode, *place, fov=70, hud=False, wait=2):
    t.s(f"gamemode {mode} @a"); t.c("fov", fov); show_hud(t, hud); t.go(*place, wait=wait)


def title(t):
    wall(t, [("mcwdoors:poplar_barn_door", 2), ("mcwdoors:oak_japanese_door", 2), ("dramaticdoors:tall_macaw_poplar_barn_door", 3), ("dramaticdoors:tall_oak_door", 3),
             ("extradoors:gold_door", 2), ("extradoors:purpur_door", 2)], 3)
    view(t, "spectator", X + 7, Y + 4, Z - 17, 22, 6, fov=55, wait=4)
    with t.record("title"): t.glide((X + 7, Y + 4, Z - 17, 24, 4), (X + 2.5, Y + 1.5, Z - 12, 12, 0), 5.6)


def macaw(t):
    xs = wall(t, [("mcwdoors:poplar_barn_door", 2), ("mcwdoors:oak_japanese_door", 2), ("mcwdoors:spruce_stable_door", 2), ("mcwdoors:sliding_glass_door", 2), ("mcwdoors:cherry_modern_door", 2),
                  ("mcwdoors:dark_oak_glass_door", 2), ("mcwdoors:metal_warning_door", 2), ("mcwdoors:jail_door", 2)], 2)
    view(t, "spectator", X + 5, Y, Z - 6, 8, 0, fov=50)
    with t.record("macaw"): t.glide((X - 5.5, Y - .3, Z - 6, -8, -4), (X + 5.5, Y - .3, Z - 6, 8, -4), 8.2, at=wave(t, xs, .9, .42, True) + wave(t, xs, 5.0, .25, False))


def tall(t):
    xs = wall(t, [("dramaticdoors:tall_macaw_oak_barn_door", 3), ("dramaticdoors:tall_macaw_spruce_glass_door", 3), ("dramaticdoors:tall_macaw_cherry_stable_door", 3), ("dramaticdoors:tall_poplar_door", 3),
                  ("dramaticdoors:tall_iron_door", 3), ("dramaticdoors:short_oak_door", 1), ("dramaticdoors:short_cherry_door", 1)], 3, "deepslate_bricks", "dark_oak_planks")
    view(t, "spectator", X, Y, Z - 7, 0, -4, fov=55)
    with t.record("tall"): t.glide((X - 4, Y, Z - 7, -8, -4), (X + 4, Y, Z - 6.5, 8, -4), 6.6, at=wave(t, xs, .9, .4, True) + wave(t, xs, 4.6, .2, False))


BIG = [("malisisdoors:medieval_door", -6), ("malisisdoors:big_door_spruce_3x3", -1), ("malisisdoors:carriage_door", 5)]


def big(t):
    t.clear(); view(t, "creative", X - 2, Y, Z - 9, 0, 0, fov=60)
    for id, x in BIG: t.c("place", X + x, Y - 1, Z, id)
    t.s(f"fill {X - 10} {Y - 1} {Z - 1} {X + 7} {Y - 1} {Z} polished_andesite")
    use = lambda start: [(start + i * .55, lambda x=x: t.c("useblock", X + x, Y, Z)) for i, (_, x) in enumerate(BIG)]
    with t.record("big"): t.glide((X + 1.5, Y, Z - 9.5, 10, -6), (X - 4, Y, Z - 8.5, -8, -6), 6.6, at=use(.8) + use(4.2))


def windows(t):
    xs = wall(t, [(f"extradoors:{name}_door", 2) for name in ("oak_glass", "glass", "iron_glass", "purpur_glass", "crimson_glass", "warped_glass", "dark_oak_glass")], 2, "deepslate_bricks", "dark_oak_planks")
    view(t, "spectator", X, Y, Z - 6, 0, -4, fov=50)
    with t.record("windows"): t.glide((X + 3.5, Y - .3, Z - 6, 6, -4), (X - 3.5, Y - .3, Z - 6, -6, -4), 5, at=wave(t, xs[::-1], .7, .3, True) + wave(t, xs[::-1], 3.4, .15, False))


def click(t, what="use"): return lambda: t.c("click", what)


def gold(t):
    wall(t, [("extradoors:gold_door", 2)], 2); t.s(f"fill {X - 5} {Y} {Z} {X - 2} {Y + 2} {Z} stone_bricks"); t.s(f"fill {X + 2} {Y} {Z} {X + 5} {Y + 2} {Z} stone_bricks")
    lever = (X - 1, Y + 1, Z - 1); t.s("setblock {} {} {} lever[face=wall,facing=north]".format(*lever))
    here = (X + .5, Y, Z - 2.4); front, leaf, side = (*here, 0, 14), (*here, -10.5, 14), (*here, 25, 4)
    is_open = lambda: "passed" in t.s(f"execute if block {X} {Y} {Z} extradoors:gold_door[open=true]")
    view(t, "survival", *front, hud=True); t.c("subtitles", 1); seen = []
    with t.record("gold") as r:
        t.wait(.6); t.c("click", "use"); t.wait(.6); seen.append(is_open()); t.glide(front, leaf, .4); t.c("click", "use"); t.wait(.6); seen.append(is_open())
        t.glide(leaf, side, .7); t.c("click", "use"); r.mark("lever"); t.wait(.6); seen.append(is_open()); t.glide(side, front, .7)
        for _ in range(3): t.c("click", "use"); r.mark("locked"); t.wait(.5)
        t.wait(.5); seen.append(is_open())
    t.c("subtitles", 0); print(seen, t.s("execute if block {} {} {} lever[powered=true]".format(*lever)))


def purpur(t):
    wall(t, [("extradoors:purpur_door", 2)] * 3, 2, "end_stone_bricks", "purpur"); view(t, "survival", X + .5, Y, Z - 2.4, 0, 8, hud=True)
    with t.record("purpur") as r:
        t.wait(.9); t.c("click", "use"); t.wait(1.0); r.mark("through"); x, y, z = map(float, t.c("pos").split()); assert z > Z, z
        # the door turns the player to itself
        t.glide((x, y, z, 180, 8), (x, y, z + 1, 330, 2), 1.0); t.wait(.7); t.glide((x, y, z + 1, 330, 2), (x, y, z + .5, 180, 8), 1.0); t.wait(.3)
        t.c("click", "use"); r.mark("back"); t.wait(.6); x, y, z = map(float, t.c("pos").split()); t.glide((x, y, z, 0, 8), (x, y, z - 1.5, 0, 8), .9); t.wait(.4)
    assert float(t.c("pos").split()[2]) < Z


def knock(t):
    wall(t, [("mcwdoors:spruce_western_door", 2), ("mcwdoors:oak_barn_door", 2), ("mcwdoors:oak_cottage_door", 2)], 2); view(t, "survival", X + .5, Y, Z - 2.2, 0, 6, hud=True); t.c("subtitles", 1)
    with t.record("knock"): t.wait(4, at=[(.6, click(t, "attack")), (1.0, click(t, "attack")), (1.4, click(t, "attack")), (2.6, click(t, "attack")), (3.0, click(t, "attack"))])
    t.c("subtitles", 0)


def mouse(x, y, *do):
    """The real mouse and keyboard, in the window."""
    subprocess.run(["xdotool", "mousemove", str(x), str(y), "sleep", "0.35", *do], env={**os.environ, "DISPLAY": DISPLAY}, check=True)


def factory(t):
    t.clear(); t.s(f"fill {X - 4} {Y} {Z} {X + 3} {Y + 2} {Z} stone_bricks"); t.s(f"fill {X - 2} {Y} {Z} {X - 2} {Y + 1} {Z} air")
    view(t, "survival", X + .5, Y, Z - 3, 0, 20, hud=True); t.c("place", X, Y - 1, Z - 1, "malisisdoors:door_factory")
    for n, item in enumerate(("stripped_oak_log", "glass", "poplar_planks")): t.s(f"item replace entity @p hotbar.{n} with {item}")
    here = (X + .5, Y, Z - 3); t.glide((*here, 0, 20), (*here, 0, 36), .3); shift = ("keydown", "shift", "click", "1", "sleep", "0.1", "keyup", "shift")
    with t.record("factory") as r:
        t.wait(.5); t.c("click", "use"); t.wait(.5)
        for x in (739, 793, 847): mouse(x, 831, *shift); t.wait(.25)
        mouse(1025, 593, "click", "1"); r.mark("made"); t.wait(.5); mouse(1207, 596, "key", "1"); t.wait(.5); t.shot("factory"); t.c("close"); t.c("select", 0)
        t.glide((*here, 0, 36), (*here, 29.7, 22), .6); t.wait(.2); t.c("click", "use"); r.mark("placed"); t.wait(.6); t.glide((*here, 29.7, 22), (*here, 29.7, 14), .2)
        t.c("click", "use"); r.mark("opened"); t.wait(1.2)
    print(t.s("data get block %d %d %d" % (X - 2, Y, Z)))


def end(t):
    xs = wall(t, [("mcwdoors:oak_barn_door", 2), ("mcwdoors:cherry_japanese_door", 2), ("dramaticdoors:tall_poplar_door", 3), ("dramaticdoors:tall_macaw_oak_barn_door", 3), ("extradoors:gold_door", 2), ("extradoors:warped_glass_door", 2)], 3)
    view(t, "spectator", X - 6, Y + 2, Z - 13, -20, 2, fov=55, wait=4)
    with t.record("end"): t.glide((X - 6, Y + 2, Z - 13, -22, 2), (X - 3, Y + 3, Z - 16, -10, 4), 6.4)


SCENES = [title, macaw, big, tall, windows, gold, purpur, knock, factory, end]


def shoot(names):
    os.makedirs(OUT, exist_ok=True); t = Game()
    for rule in ("advance_time false", "advance_weather false", "spawn_mobs false", "send_command_feedback false", "keep_inventory true", "show_advancement_messages false", "log_admin_commands false"): t.s("gamerule " + rule)
    t.s("difficulty peaceful"); t.s("recipe give @a *"); time.sleep(8)
    for scene in SCENES:
        if not names or scene.__name__ in names: scene(t)


def show_hud(t, on):
    if (t.c("hudshown") == "true") != on: t.c("hud")


TITLE = [(430, "Ultimate Doors", 150, "gold"), (590, "五個門模組，合成一個", 70, "white"), (690, "Five door mods in one", 48, "white")]
END = [(300, "Ultimate Doors", 120, "gold"), (450, "Minecraft 1.18.2 – 26.4.1", 62, "white"), (545, "Fabric · Forge · NeoForge", 54, "white"),
       (625, "CurseForge Project ID 1896395", 46, "gold"),
       (715, "移植自以下模組，多謝原作者  |  Ported from, with thanks to the authors of", 30, "gold"),
       (770, "Macaw's Doors · Malisis Doors · Dramatic Doors · Extra Doors · Door Knocking", 36, "white"),
       (900, f"影片使用 26.4 版（{VERSION}）拍攝，舊版的門款式會較少  |  Filmed on 26.4 ({VERSION}). Older versions have fewer doors.", 27, "white"),
       (985, "NOT AN OFFICIAL MINECRAFT PRODUCT. NOT APPROVED BY OR ASSOCIATED WITH MOJANG OR MICROSOFT.", 22, "white")]
# recording, start, length, then either a card or captions (from, to, Chinese, English); all in seconds of the film
FILM = [
    ("title", .2, 4.4, TITLE),
    ("macaw", .3, 7.6, [(0, 4, "日式、穀倉、玻璃、金屬……多款門任你選", "Japanese, barn, glass, metal: lots of styles"), (4, 9, "開門關門都有流暢動畫", "Smooth opening and closing animations")]),
    ("big", .3, 6.3, [(0, 9, "大型門：馬車門、中世紀門、3×3 大門", "Big doors: carriage, medieval and 3×3")]),
    ("tall", .4, 6.0, [(0, 3.9, "三格高的高門", "Tall doors, three blocks high"), (3.9, 9, "還有一格高的矮門", "And short doors, one block high")]),
    ("windows", .3, 4.7, [(0, 9, "玻璃門和有窗的門，看得到外面", "Glass doors and doors with windows")]),
    ("gold", .3, 6.4, [(0, 2.5, "金門平時用手就能開關", "The gold door opens by hand"), (2.5, 4.2, "拉下拉桿，通上紅石信號……", "Give it a redstone signal..."), (4.2, 9, "它就會鎖上，按多少次也打不開！", "...and it is locked. No click opens it!")]),
    ("purpur", .4, 6.7, [(0, 1.2, "紫珀門不會打開", "The purpur door never opens"), (1.2, 4.4, "它會把你傳送到門的另一邊", "It teleports you to the other side"), (4.4, 9, "再按一次就傳送回來", "Click again to come back")]),
    ("knock", .2, 3.9, [(0, 9, "空手打一下門就會敲門（右下角字幕：Door shakes）", "Hit a door with an empty hand to knock")]),
    ("factory", .2, 6.5, [(0, 2.2, "門工廠：放入門框和兩種方塊", "Door Factory: put in a frame and two blocks"), (2.2, 4.2, "按 Create door，自訂的門就完成", "Create door, and your own door is ready"), (4.2, 9, "裝上就能用！", "Place it and use it!")]),
    ("end", .3, 5.8, END),
]


def edit():
    from PIL import Image, ImageDraw, ImageFont
    path = next(p for p in glob.glob("/usr/share/fonts/**/NotoSansCJK-Bold.ttc", recursive=True))
    face = next(i for i in range(10) if ImageFont.truetype(path, 20, index=i).getname()[0] == "Noto Sans CJK TC")
    font = lambda size: ImageFont.truetype(path, size, index=face)
    gold, dark = (255, 214, 102), (8, 14, 32)

    def card(file, lines):
        im = Image.new("RGBA", (1920, 1080), (*dark, 120)); d = ImageDraw.Draw(im)
        for y, text, size, color in lines: d.text((960, y), text, font=font(size), fill=gold if color == "gold" else color, anchor="mm", stroke_width=3 if size > 30 else 2, stroke_fill=dark)
        im.save(file)

    def caption(file, zh, en):
        im = Image.new("RGBA", (1920, 1080)); d = ImageDraw.Draw(im); a, b = font(54), font(34); w = max(d.textlength(zh, a), d.textlength(en, b))
        if w > 1700: sys.exit(f"caption too long: {zh}")
        d.rounded_rectangle((916 - w / 2, 34, 1004 + w / 2, 190), 22, fill=(14, 22, 44, 225), outline=(224, 164, 40, 255), width=4)
        d.text((960, 82), zh, font=a, fill="white", anchor="mm"); d.text((960, 150), en, font=b, fill=gold, anchor="mm"); im.save(file)

    def segment(job):
        n, (clip, start, length, text) = job
        inputs = ["-ss", str(start * SLOW), "-t", str(length * SLOW + 1), "-i", f"{OUT}/{clip}.mkv"]
        graph = f"[0:v]setpts=(PTS-STARTPTS)/{SLOW},fps=30,tpad=stop_mode=clone:stop_duration=1"
        still = lambda file: ["-loop", "1", "-framerate", "30", "-i", file]
        if text and len(text[0]) == 4 and isinstance(text[0][1], str):  # a card
            card(f"{OUT}/card{n}.png", text); inputs += still(f"{OUT}/card{n}.png")
            graph += (",gblur=sigma=5" if n else "") + "[a];[1:v]format=rgba,fade=in:st=0.2:d=0.5:alpha=1[b];[a][b]overlay,fade=in:0:12" + (f",fade=out:st={length - .6}:d=0.6" if n else "")
        else:
            for k, (since, until, zh, en) in enumerate(text, 1):
                file = f"{OUT}/caption{n}_{k}.png"; caption(file, zh, en); inputs += still(file)
                graph += f"[v{k}];[v{k}][{k}:v]overlay=enable='gte(t,{since})*lt(t,{until})'"
        subprocess.run(["ffmpeg", "-loglevel", "error", "-y", *inputs, "-filter_complex", graph + ",format=yuv420p[o]", "-map", "[o]", "-t", str(length), "-r", "30",
                        "-c:v", "libx264", "-crf", "21", "-threads", "2", f"{OUT}/part{n}.mp4"], check=True)

    with cf.ThreadPoolExecutor(2) as pool: list(pool.map(segment, enumerate(FILM)))
    with open(f"{OUT}/parts.txt", "w") as f: f.writelines(f"file part{n}.mp4\n" for n in range(len(FILM)))
    film = f"{OUT}/ultimate-doors-intro.mp4"  # with a silent sound track, which some sites want
    subprocess.run(["ffmpeg", "-loglevel", "error", "-y", "-f", "concat", "-i", f"{OUT}/parts.txt", "-f", "lavfi", "-i", "anullsrc=r=48000:cl=stereo",
                    "-c:v", "copy", "-c:a", "aac", "-shortest", "-movflags", "+faststart", film], check=True)
    subprocess.run(["ffmpeg", "-loglevel", "error", "-y", "-i", film, "-vf", "fps=1/2,scale=480:-1,tile=6x5", "-frames:v", "1", f"{OUT}/overview.png"], check=True)
    print(film, "\nLook at", f"{OUT}/overview.png")


if __name__ == "__main__":
    if sys.argv[1:2] == ["shoot"]: shoot(sys.argv[2:])
    elif sys.argv[1:] == ["edit"]: edit()
    else: sys.exit(__doc__)
