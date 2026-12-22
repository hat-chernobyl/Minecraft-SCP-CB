tag @a remove saw173
execute as @e[tag=prop173] at @s facing entity @p feet positioned ~ ~1.63 ~ positioned ^ ^ ^0.75 run function scp:events/intro/breach/173/look
execute if entity @p[tag=saw173,tag=!seen173] run function scp:events/intro/breach/173/sfx

execute if score Intro IntroPTime matches 1020 run playsound scp:character.franklin.1 master @a ~ ~ ~ 1 1 1

execute if score Intro IntroPTime matches 1140.. run execute positioned -1 29 -37 run execute unless entity @e[tag=PropD2,distance=..0.2] run execute as @e[tag=PropD2] at @s run tp @s ~ ~ ~-0.1
execute positioned -1 29 -37 run execute if entity @e[tag=PropD2,distance=..0.2] run function scp:events/intro/breach/start/chamber173/d2

execute if score Intro IntroPTime matches 1155.. run execute positioned 0 29 -36 run execute unless entity @e[tag=PropD3,distance=..1.2] run execute as @e[tag=PropD3] at @s run tp @s ~ ~ ~-0.1
execute positioned 0 29 -36 run execute if entity @e[tag=PropD3,distance=..1.2] run execute as @e[tag=PropD3] at @s run tp @s ~ ~ ~ facing entity @e[tag=prop173,limit=1]