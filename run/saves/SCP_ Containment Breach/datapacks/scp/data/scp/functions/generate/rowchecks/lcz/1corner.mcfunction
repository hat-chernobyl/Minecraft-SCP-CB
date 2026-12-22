scoreboard players set Room GenerateRoom 0

execute as @e[tag=chw] run scoreboard players add Room GenerateRoom 1

execute unless score Room GenerateRoom matches 1.. run function scp:generate/runtime/start