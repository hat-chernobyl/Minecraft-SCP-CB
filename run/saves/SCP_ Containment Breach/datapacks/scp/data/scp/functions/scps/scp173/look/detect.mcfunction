tag @s[scores={173Sight=101}] add Search
scoreboard players set @s[scores={173Sight=101}] 173Sight 0
scoreboard players add @s 173Sight 1
execute positioned ~ ~-1.63 ~ as @a[distance=..0.15] at @s run summon area_effect_cloud ^ ^ ^1 {Tags:["PlayerSight"]}

execute positioned ~ ~-1.63 ~ if entity @a[distance=..0.15] positioned ^-0.3 ^ ^-1 if entity @e[tag=PlayerSight,distance=..1] run function scp:scps/scp173/look/immobilize
execute positioned ~ ~-1.63 ~ if entity @a[distance=..0.15] positioned ^0.3 ^ ^-1 if entity @e[tag=PlayerSight,distance=..1] run function scp:scps/scp173/look/immobilize
execute positioned ~ ~-1.63 ~ if entity @a[distance=..0.15] run scoreboard players set @s 173Sight 101
tag @s[scores={173Sight=100}] remove Search

execute if entity @s[scores={173Sight=..100}] positioned ^ ^ ^0.25 run function scp:scps/scp173/look/detect

#if block ~ ~ ~ #scp173:nonsolid