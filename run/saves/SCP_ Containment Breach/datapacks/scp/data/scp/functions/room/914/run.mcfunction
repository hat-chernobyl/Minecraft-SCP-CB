execute if entity @s[tag=!global] run execute if block ~ ~ ~ minecraft:stone_button[powered=true] run function scp:room/914/refine

execute as @e[tag=914ChamberBD] at @s run execute unless entity @p[tag=keycard] run function scp:room/914/door/run

#music
execute if entity @s[tag=west] run execute positioned ~5 ~ ~-6 run execute if entity @p[dx=-9,dy=10,dz=12] run scoreboard players set Zone InZone 7
execute if entity @s[tag=north] run execute positioned ~6 ~ ~5 run execute if entity @p[dx=-12,dy=10,dz=-9] run scoreboard players set Zone InZone 7
execute if entity @s[tag=east] run execute positioned ~-5 ~ ~6 run execute if entity @p[dx=9,dy=10,dz=-12] run scoreboard players set Zone InZone 7
execute if entity @s[tag=south] run execute positioned ~-6 ~ ~-5 run execute if entity @p[dx=12,dy=10,dz=9] run scoreboard players set Zone InZone 7