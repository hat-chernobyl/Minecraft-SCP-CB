execute if entity @s[tag=north] run execute positioned ~6 ~-1 ~4 run execute as @e[dx=-2,dy=2,dz=-2] at @s run function scp:room/914/north/run
execute if entity @s[tag=east] run execute positioned ~-4 ~-1 ~6 run execute as @e[dx=2,dy=2,dz=-2] at @s run function scp:room/914/east/run
execute if entity @s[tag=west] run execute positioned ~4 ~-1 ~-6 run execute as @e[dx=-2,dy=2,dz=2] at @s run function scp:room/914/west/run
execute if entity @s[tag=south] run execute positioned ~-6 ~-1 ~-4 run execute as @e[dx=2,dy=2,dz=2] at @s run function scp:room/914/south/run