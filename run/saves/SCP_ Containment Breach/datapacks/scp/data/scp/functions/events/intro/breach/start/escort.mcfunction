execute if score @e[tag=!convo,tag=Ulgrin,limit=1] IntroP matches 7 run function scp:events/intro/breach/start/guards/conversation

execute if score Intro IntroPTime matches 446 run scoreboard players set @e[tag=Ulgrin] IntroP 5

execute if score Intro IntroPTime matches 540 run playsound scp:intro.scripted master @a ~ ~ ~ 1 1 1

execute as @e[tag=Ulgrin,scores={IntroP=5}] at @s run tp @s ~0.09 ~ ~0.09 facing ~2 ~ ~2

execute positioned -6 29 0 run execute as @e[distance=..0.1,tag=Ulgrin] run scoreboard players set @s IntroP 6

execute positioned -6 29 2 run execute as @e[distance=..0.1,tag=Ulgrin] run scoreboard players set @e[tag=Escort] IntroP 6

execute as @e[tag=Escort,scores={IntroP=6}] at @s run tp @s ~ ~ ~0.09 facing ~ ~ ~2

execute positioned -6 29 27 run execute as @e[distance=..0.1,tag=Escort] run scoreboard players set @s IntroP 7

execute as @e[tag=Escort,scores={IntroP=7}] at @s run tp @s ~0.09 ~ ~ facing ~2 ~ ~

execute positioned 9 29 27 run execute as @e[distance=..0.1,tag=Escort] run scoreboard players set @s IntroP 8

execute as @e[tag=Escort,scores={IntroP=8}] at @s run tp @s ~ ~ ~-0.09 facing ~ ~ ~-2

execute positioned 9 29 -14 run execute as @e[distance=..0.1,tag=Escort2] run scoreboard players set @s IntroP 9

execute positioned 9 29 -20 run execute as @e[distance=..0.1,tag=Ulgrin] run scoreboard players set @e[tag=Escort] IntroP 9

execute if score @e[tag=Ulgrin,limit=1] IntroP matches 9 run execute if entity @e[tag=Escort2,tag=go] run scoreboard players set @e[tag=Escort2] IntroP 10