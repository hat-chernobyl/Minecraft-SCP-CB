attribute @s minecraft:generic.movement_speed base set 0.525

#execute as @e[tag=SCP173] at @s run execute positioned ~ ~0.1 ~ run execute if block ^ ^ ^1 #scp:nonsolid run execute positioned ~ ~-1 ~ run execute unless block ^ ^ ^0.5 #scp:nonsolid run tag @s add go
#execute as @e[tag=SCP173] at @s run execute positioned ~ ~0.1 ~ run execute if block ^ ^ ^1 #scp:nonsolid run execute positioned ~ ~-1 ~ run execute unless block ^ ^ ^0.5 #scp:door[open=true] run tag @s add go
#execute if entity @e[tag=SCP173,tag=go] run execute positioned ~ ~0.9 ~ run tp @s ^ ^ ^1 facing entity @p
#tag @e[tag=SCP173] remove go
#execute as @e[tag=SCP173] at @s run tp @s ~ 25 ~ facing entity @p

data merge entity @s {NoAI:0}

execute if entity @p[tag=!dead,distance=..1.25,gamemode=adventure] run function scp:spiral/death/scp/173