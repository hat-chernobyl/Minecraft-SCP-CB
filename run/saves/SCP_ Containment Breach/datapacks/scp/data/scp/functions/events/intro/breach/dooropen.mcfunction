setblock 74 28 -24 minecraft:redstone_block
playsound scp:sdoor_open master @a ~ ~ ~ 1 1 1

title @a actionbar "Use the Save item to save your progress."
playsound scp:intro.confirm master @a ~ ~ ~ 1 1 1

execute as @a at @s run function scp:spiral/save/pre
