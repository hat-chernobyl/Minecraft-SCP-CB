summon minecraft:marker ~ ~ ~ {Tags:["keycardmarker"]}
summon minecraft:marker ~ ~ ~2 {Tags:["keycardmarker"]}
playsound scp:door.keycard master @a ~ ~ ~ 1 1 1
playsound scp:door.checkpoint_door master @a ~ ~ ~ 1 1 1
function scp:door/keycard/door/open/east
execute positioned ~ ~ ~2 run function scp:door/keycard/door/open/east

title @a actionbar "The keycard was inserted into the slot."

schedule function scp:door/checkpoints/lcz/off/alarm 75 append
schedule function scp:door/checkpoints/lcz/off/close 120t append