scoreboard players set Room GenerateRoom 0

execute as @e[tag=de] run scoreboard players add Room GenerateRoom 1

execute unless score Room GenerateRoom matches 4.. run function scp:generate/runtime/start