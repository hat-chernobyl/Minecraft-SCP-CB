execute as @e[tag=SCP049] at @s run tp @s ~ ~ ~-0.125 facing ~ ~ ~-1

execute as @e[tag=room2sl] at @s run execute positioned ~ ~ ~-11 run execute if entity @e[tag=SCP049,distance=..0.5] run function scp:events/survroom/049/finish