scoreboard players set Event 1123EventP 2

playsound scp:1123.officer2 master @a ~ ~ ~ 1 1 1
function scp:events/1123/blind
execute positioned as @e[tag=1123door3] run function scp:events/1123/door/close/west
execute positioned as @e[tag=1123door2] run function scp:events/1123/door/close/south
execute positioned as @e[tag=1123tp2] run tp @a ~ ~ ~
execute positioned as @e[tag=1123tp2] run setblock ~ ~ ~ minecraft:redstone_wire

scoreboard players set Event 1123EventTime 100