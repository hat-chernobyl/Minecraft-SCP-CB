execute if entity @s[tag=north] run execute positioned ~14 ~-9 ~8 run execute if entity @p[dx=-24,dy=10,dz=-16] run scoreboard players set Zone InZone 8
#execute if entity @s[tag=west]
execute if entity @s[tag=east] run execute positioned ~8 ~-9 ~-14 run execute if entity @p[dx=-16,dy=10,dz=24] run scoreboard players set Zone InZone 8
execute if entity @s[tag=south] run execute positioned ~-14 ~-9 ~-8 run execute if entity @p[dx=24,dy=10,dz=16] run scoreboard players set Zone InZone 8
