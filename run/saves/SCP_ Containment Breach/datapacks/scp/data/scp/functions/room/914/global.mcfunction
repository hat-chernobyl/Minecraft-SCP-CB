scoreboard players add 914Refine 914RefineTime 1

execute if score 914Refine 914RefineTime matches 1 run playsound scp:914.refine master @a ~ ~ ~ 1 1 1

execute if entity @s[tag=513] run execute if score 914Refine 914RefineTime matches 154 run playsound scp:513.refine master @a ~ ~ ~ 1 1 1

execute if score 914Refine 914RefineTime matches 300 run function scp:room/914/dooropen

execute as @e[tag=914ChamberBD] at @s run execute unless entity @p[tag=keycard] run function scp:room/914/door/run

#music
execute if entity @s[tag=west] run execute positioned ~5 ~ ~-6 run execute if entity @p[dx=-9,dy=10,dz=12] run scoreboard players set Zone InZone 7
execute if entity @s[tag=north] run execute positioned ~6 ~ ~5 run execute if entity @p[dx=-12,dy=10,dz=-9] run scoreboard players set Zone InZone 7
execute if entity @s[tag=east] run execute positioned ~-5 ~ ~6 run execute if entity @p[dx=9,dy=10,dz=-12] run scoreboard players set Zone InZone 7
execute if entity @s[tag=south] run execute positioned ~-6 ~ ~-5 run execute if entity @p[dx=12,dy=10,dz=9] run scoreboard players set Zone InZone 7