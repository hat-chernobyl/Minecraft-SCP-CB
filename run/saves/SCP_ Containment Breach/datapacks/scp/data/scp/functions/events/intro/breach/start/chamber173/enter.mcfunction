setblock 8 28 -24 air

execute as @e[tag=173ChamberBD] at @s run function scp:door/blast/switch

scoreboard players set Zone InZone 1

scoreboard players set Intro IntroP 13

scoreboard players set Intro IntroPTime 900