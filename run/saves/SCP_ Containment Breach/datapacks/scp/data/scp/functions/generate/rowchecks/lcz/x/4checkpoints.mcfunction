scoreboard players set Room GenerateRoom 0

execute as @e[tag=x,tag=checkpoint] run scoreboard players add Room GenerateRoom 1

execute as @e[tag=checkpoint] at @s run execute positioned ~ ~ ~19 run execute if entity @e[tag=checkpoint,distance=..1] run scoreboard players add Room GenerateRoom 5

execute unless score Room GenerateRoom matches 4..5 run function scp:generate/runtime/start