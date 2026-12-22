scoreboard players set @s GenerateRoom 0
execute positioned ~ ~ ~2 run execute if entity @e[tag=2hw,dz=400] run scoreboard players add @s GenerateRoom 1
execute positioned ~ ~ ~-2 run execute if entity @e[tag=2hw,dz=-400] run scoreboard players add @s GenerateRoom 2
execute if score @s GenerateRoom matches 1 run tag @s add LeftEdge
execute if score @s GenerateRoom matches 2 run tag @s add RightEdge