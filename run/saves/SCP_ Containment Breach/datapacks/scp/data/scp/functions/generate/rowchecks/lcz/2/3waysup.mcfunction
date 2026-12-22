scoreboard players set Room GenerateRoom 0

execute as @e[tag=a,tag=!StartRoom,tag=3hw] run scoreboard players add Room GenerateRoom 1
execute as @e[tag=a,tag=4hw] run scoreboard players add Room GenerateRoom 1
execute as @e[tag=a,tag=chw] run scoreboard players add Room GenerateRoom 1

execute unless score Room GenerateRoom matches 4..5 run function scp:generate/runtime/start

execute if score Room GenerateRoom matches 4..5 run execute as @e[tag=LCZRow3] at @s run function scp:generate/rowchecks/lcz/3/2waysup