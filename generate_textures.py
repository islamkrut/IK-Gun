import os
import json
from PIL import Image, ImageDraw

MOD_ID = "ikgun"
BASE_RES = f"src/main/resources/assets/{MOD_ID}"
RECIPES_DIR = f"src/main/resources/data/{MOD_ID}/recipes"

for d in [
    f"{BASE_RES}/textures/item",
    f"{BASE_RES}/textures/block",
    f"{BASE_RES}/textures/entity",
    f"{BASE_RES}/textures/models/armor",
    f"{BASE_RES}/models/item",
    f"{BASE_RES}/models/block",
    f"{BASE_RES}/blockstates",
    RECIPES_DIR,
]:
    os.makedirs(d, exist_ok=True)

weapons = {
    "assault_rifle": ((45, 50, 55), (100, 65, 30), "minecraft:iron_ingot", "minecraft:redstone"),
    "shotgun": ((65, 65, 70), (110, 70, 35), "minecraft:iron_ingot", "minecraft:flint"),
    "sniper_rifle": ((35, 55, 40), (75, 50, 25), "minecraft:diamond", "minecraft:iron_ingot"),
    "rocket_launcher": ((55, 75, 45), (30, 30, 30), "minecraft:iron_block", "minecraft:tnt"),
}

for w_name, (body_col, stock_col, main_ing, extra_ing) in weapons.items():
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    draw = ImageDraw.Draw(img)
    draw.rectangle([2, 6, 14, 8], fill=(*body_col, 255))
    draw.rectangle([1, 7, 4, 11], fill=(*stock_col, 255))
    draw.rectangle([7, 8, 9, 12], fill=(25, 25, 25, 255))
    img.save(f"{BASE_RES}/textures/item/{w_name}.png")

    with open(f"{BASE_RES}/models/item/{w_name}.json", "w") as f:
        json.dump({"parent": "item/generated", "textures": {"layer0": f"{MOD_ID}:item/{w_name}"}}, f)

    with open(f"{RECIPES_DIR}/{w_name}.json", "w") as f:
        json.dump({
            "type": "minecraft:crafting_shaped",
            "pattern": ["MMM", " ME", "M  "],
            "key": {"M": {"item": main_ing}, "E": {"item": extra_ing}},
            "result": {"item": f"{MOD_ID}:{w_name}"}
        }, f, indent=2)

armor_sets = {
    "tactical": ((60, 80, 50), "minecraft:iron_block"),
    "assault": ((40, 45, 55), "minecraft:netherite_ingot"),
    "hazmat": ((220, 185, 30), "minecraft:gold_ingot"),
}

pieces = {
    "helmet": ["XXX", "X X"],
    "chestplate": ["X X", "XXX", "XXX"],
    "leggings": ["XXX", "X X", "X X"],
    "boots": ["X X", "X X"],
}

for set_name, (col, ing) in armor_sets.items():
    for layer in ["layer_1", "layer_2"]:
        layer_img = Image.new("RGBA", (64, 32), (*col, 255))
        layer_img.save(f"{BASE_RES}/textures/models/armor/{set_name}_{layer}.png")

    for p_name, pattern in pieces.items():
        item_id = f"{set_name}_{p_name}"
        img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
        draw = ImageDraw.Draw(img)
        draw.rectangle([3, 3, 12, 12], fill=(*col, 255), outline=(20, 20, 20, 255))
        img.save(f"{BASE_RES}/textures/item/{item_id}.png")

        with open(f"{BASE_RES}/models/item/{item_id}.json", "w") as f:
            json.dump({"parent": "item/generated", "textures": {"layer0": f"{MOD_ID}:item/{item_id}"}}, f)

        with open(f"{RECIPES_DIR}/{item_id}.json", "w") as f:
            json.dump({
                "type": "minecraft:crafting_shaped",
                "pattern": pattern,
                "key": {"X": {"item": ing}},
                "result": {"item": f"{MOD_ID}:{item_id}"}
            }, f, indent=2)

nukes = {
    "tactical_nuke": ((55, 65, 45), (235, 195, 25), (60, 255, 60), "minecraft:iron_block", "minecraft:tnt"),
    "tsar_nuke": ((45, 25, 25), (255, 80, 20), (255, 220, 40), "minecraft:netherite_ingot", "minecraft:nether_star"),
    "neutron_bomb": ((30, 50, 65), (70, 220, 255), (150, 255, 180), "minecraft:diamond_block", "minecraft:tnt"),
}

for n_name, (base_col, stripe_col, core_col, frame_ing, core_ing) in nukes.items():
    img = Image.new("RGBA", (16, 16), (*base_col, 255))
    draw = ImageDraw.Draw(img)
    draw.rectangle([0, 0, 15, 3], fill=(*stripe_col, 255))
    draw.rectangle([0, 12, 15, 15], fill=(*stripe_col, 255))
    draw.ellipse([5, 5, 10, 10], fill=(*core_col, 255))
    img.save(f"{BASE_RES}/textures/block/{n_name}.png")

    with open(f"{BASE_RES}/models/block/{n_name}.json", "w") as f:
        json.dump({"parent": "block/cube_all", "textures": {"all": f"{MOD_ID}:block/{n_name}"}}, f)

    with open(f"{BASE_RES}/models/item/{n_name}.json", "w") as f:
        json.dump({"parent": f"{MOD_ID}:block/{n_name}"}, f)

    with open(f"{BASE_RES}/blockstates/{n_name}.json", "w") as f:
        json.dump({"variants": {"": {"model": f"{MOD_ID}:block/{n_name}"}}}, f)

    with open(f"{RECIPES_DIR}/{n_name}.json", "w") as f:
        json.dump({
            "type": "minecraft:crafting_shaped",
            "pattern": ["FTF", "TCT", "FTF"],
            "key": {"F": {"item": frame_ing}, "T": {"item": "minecraft:tnt"}, "C": {"item": core_ing}},
            "result": {"item": f"{MOD_ID}:{n_name}"}
        }, f, indent=2)

soldier = Image.new("RGBA", (64, 64), (55, 75, 42, 255))
s_draw = ImageDraw.Draw(soldier)
s_draw.rectangle([8, 8, 15, 15], fill=(220, 180, 140, 255))
s_draw.rectangle([9, 10, 10, 11], fill=(15, 15, 15, 255))
s_draw.rectangle([13, 10, 14, 11], fill=(15, 15, 15, 255))
soldier.save(f"{BASE_RES}/textures/entity/soldier.png")

print("IK Gun textures, models, blockstates, and recipes generated!")
