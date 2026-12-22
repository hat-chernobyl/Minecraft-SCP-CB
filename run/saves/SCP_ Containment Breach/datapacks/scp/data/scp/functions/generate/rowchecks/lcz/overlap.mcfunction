scoreboard players set @s RoomOverlapCheck 0

summon minecraft:marker ~ ~ ~ {Tags:["OverLapCheck"]}

execute store result score @s RoomOverlapCheck run execute if entity @e[distance=..1,tag=OverLapCheck]

execute if score @s RoomOverlapCheck matches 2.. run function scp:generate/runtime/start