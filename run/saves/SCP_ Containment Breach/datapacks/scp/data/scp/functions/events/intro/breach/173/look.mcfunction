tag @s[scores={Prop173Sight=101}] add Prop173Sight
scoreboard players set @s[scores={Prop173Sight=101}] Prop173Sight 0
scoreboard players add @s Prop173Sight 1
execute positioned ~ ~-1.63 ~ as @a[distance=..0.15] at @s run summon area_effect_cloud ^ ^ ^1 {Tags:["PlayerProp173Sight"]}

execute positioned ~ ~-1.63 ~ if entity @a[distance=..0.15] positioned ^-0.3 ^ ^-1 if entity @e[tag=PlayerProp173Sight,distance=..0.8] run tag @p add saw173
execute positioned ~ ~-1.63 ~ if entity @a[distance=..0.15] positioned ^0.3 ^ ^-1 if entity @e[tag=PlayerProp173Sight,distance=..0.8] run tag @p add saw173
execute positioned ~ ~-1.63 ~ if entity @a[distance=..0.15] run scoreboard players set @s Prop173Sight 101
tag @s[scores={Prop173Sight=100}] remove Prop173Sight

execute if entity @s[scores={Prop173Sight=..100}] positioned ^ ^ ^0.25 if block ~ ~ ~ #scp:nonsolid run function scp:events/intro/breach/173/look