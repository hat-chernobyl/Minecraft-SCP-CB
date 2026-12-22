function scp:events/1123/blind
tag @e[tag=room1123] remove run

execute as @e[tag=room1123] at @s run tp @a ~ ~5 ~

scoreboard players set Event 1123EventP 1
scoreboard players set Event 1123EventTime 0

playsound scp:1123.touch master @a ~ ~ ~ 1 1 1

execute positioned as @e[tag=1123door1] run function scp:events/1123/door/close/west
execute positioned as @e[tag=1123door2] run function scp:events/1123/door/close/south
execute positioned as @e[tag=1123door3] run fill ~ ~ ~ ~ ~1 ~ air
execute positioned as @e[tag=1123tp2] run setblock ~ ~ ~ air

execute positioned as @e[tag=officerpos1] run tp @e[tag=officer] ~ ~ ~ facing ~-3 ~ ~