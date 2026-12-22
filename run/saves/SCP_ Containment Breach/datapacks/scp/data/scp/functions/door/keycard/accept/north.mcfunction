summon minecraft:marker ~ ~ ~ {Tags:["keycardmarker"]}
playsound scp:door.keycard master @a ~ ~ ~ 1 1 1
function scp:door/keycard/door/open/north

title @a actionbar "The keycard was inserted into the slot."

schedule function scp:door/keycard/door/close/north/marker 35t append