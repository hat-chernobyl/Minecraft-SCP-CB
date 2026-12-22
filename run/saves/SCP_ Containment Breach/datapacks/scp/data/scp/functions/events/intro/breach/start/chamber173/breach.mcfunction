execute if score Intro IntroPTime matches 1540..1550 run execute as @e[tag=PropD2] at @s run tp @s ^ ^ ^0.1

execute if score Intro IntroPTime matches 1590 run execute as @e[tag=173ChamberBD] at @s run function scp:door/blast/switch

execute if score Intro IntroPTime matches 1590..1850 run execute positioned -4 29 -31 run execute if entity @p[dx=8,dz=5,dy=5] run execute as @e[tag=PropGuard3,tag=!alert] at @s run function scp:events/intro/breach/start/chamber173/balconyalert

execute if score Intro IntroPTime matches 1610 run playsound scp:character.franklin.3 master @a ~ ~ ~ 1 1 1

execute if score Intro IntroPTime matches 1760 run playsound scp:character.dlcass.dontlike master @a ~ ~ ~ 1 1 1

execute if score Intro IntroPTime matches 1850 run playsound scp:character.dlcass.whatthe master @a ~ ~ ~ 1 1 1

execute if score Intro IntroPTime matches 1850 run tag @a add Blind
execute if score Intro IntroPTime matches 1850 run playsound scp:general.flicker master @a ~ ~ ~ 1 1 1

execute if score Intro IntroPTime matches 1860 run function scp:events/intro/breach/start/chamber173/balcony

execute if score Intro IntroPTime matches 1865 run playsound scp:statue_attack master @a ~ ~ ~ 1 1 1
execute if score Intro IntroPTime matches 1865 run execute as @e[tag=PropD2] at @s run function scp:events/intro/breach/start/chamber173/kill1

execute if score Intro IntroPTime matches 1870 run tag @a remove Blind

execute if score Intro IntroPTime matches 1875 run tag @a add Blind
execute if score Intro IntroPTime matches 1875 run playsound scp:general.flicker master @a ~ ~ ~ 1 1 1

execute if score Intro IntroPTime matches 1880 run playsound scp:statue_attack master @a ~ ~ ~ 1 1 1
execute if score Intro IntroPTime matches 1880 run execute as @e[tag=PropD3] at @s run function scp:events/intro/breach/start/chamber173/kill2

execute if score Intro IntroPTime matches 1885 run tag @a remove Blind
execute if score Intro IntroPTime matches 1885 run playsound scp:horror.horrorintro master @a ~ ~ ~ 1 1 1

execute if score Intro IntroPTime matches 1995 run tag @a add Blind
execute if score Intro IntroPTime matches 1995 run playsound scp:general.flicker master @a ~ ~ ~ 1 1 1
execute if score Intro IntroPTime matches 2000 run execute positioned -4 29 -40 run function scp:events/intro/breach/start/chamber173/lightsout

execute if score Intro IntroPTime matches 2010 run tag @a remove Blind

execute if score Intro IntroPTime matches 2020 run function scp:sfx/gun/shot
execute if score Intro IntroPTime matches 2040 run schedule clear scp:sfx/gun/shot

execute if score Intro IntroPTime matches 2035 run tag @a add Blind
execute if score Intro IntroPTime matches 2035 run playsound scp:general.flicker master @a ~ ~ ~ 1 1 1
execute if score Intro IntroPTime matches 2040 run function scp:events/intro/breach/start