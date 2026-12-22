summon minecraft:marker ~ ~ ~ {Tags:["keycardmarker"]}
playsound scp:door.keycard master @a ~ ~ ~ 1 1 1
function scp:door/keycard/door/open/east

title @a actionbar "The keycard was inserted into the slot."

schedule function scp:door/keycard/door/close/east/marker 35t append