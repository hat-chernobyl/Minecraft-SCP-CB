scoreboard players set Room GenerateRoom 0

execute as @e[tag=2hw] run scoreboard players add Room GenerateRoom 1

execute unless score Room GenerateRoom matches 16..19 run function scp:generate/runtime/start