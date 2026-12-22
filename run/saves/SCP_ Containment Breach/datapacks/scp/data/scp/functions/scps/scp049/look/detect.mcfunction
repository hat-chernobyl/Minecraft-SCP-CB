tag @a remove 049See
tag @s[scores={PlayerSight=101}] add PlayerSearch
scoreboard players set @s[scores={PlayerSight=101}] PlayerSight 0
scoreboard players add @s PlayerSight 1
execute positioned ~ ~-1.63 ~ as @e[tag=SCP049,distance=..0.15] at @s run summon area_effect_cloud ^ ^ ^1 {Tags:["PlayerSight"]}

execute positioned ~ ~-1.63 ~ if entity @e[tag=SCP049,distance=..0.15] positioned ^-0.3 ^ ^-1 if entity @e[tag=PlayerSight,distance=..1] run scoreboard players set @e[tag=SCP049] SCP049See 1
execute positioned ~ ~-1.63 ~ if entity @e[tag=SCP049,distance=..0.15] positioned ^0.3 ^ ^-1 if entity @e[tag=PlayerSight,distance=..1] run scoreboard players set @e[tag=SCP049] SCP049See 1
execute positioned ~ ~-1.63 ~ if entity @e[tag=SCP049,distance=..0.15] run scoreboard players set @s PlayerSight 101
tag @s[scores={PlayerSight=100}] remove PlayerSearch

execute if entity @s[scores={PlayerSight=..100}] positioned ^ ^ ^0.25 if block ~ ~ ~ #scp:nonsolid run tag @a add 049See
execute if entity @s[scores={PlayerSight=..100}] positioned ^ ^ ^0.25 if block ~ ~ ~ #scp:door[open=true] run tag @a add 049See

execute if entity @p[tag=049See] run execute if entity @s[scores={PlayerSight=..100}] positioned ^ ^ ^0.25 run function scp:scps/scp049/look/detect