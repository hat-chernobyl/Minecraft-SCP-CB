execute positioned -4 29 -40 run execute if entity @p[dx=6,dz=6,dy=8] run function scp:events/intro/breach/start/chamber173/chamberenter

scoreboard players add Intro CellDeathTime 1

execute if score Intro CellDeathTime matches 90 run playsound scp:character.franklin.refuse1 master @a ~ ~ ~ 1 1 1

execute if score Intro CellDeathTime matches 220 run playsound scp:character.franklin.refuse2 master @a ~ ~ ~ 1 1 1

execute if score Intro CellDeathTime matches 420 run function scp:events/intro/breach/start/chamber173/termination

execute if score Intro CellDeathTime matches 610 run function scp:events/intro/breach/start/guards/shoot
execute if score Intro CellDeathTime matches 610..709 run execute as @p at @s run tp @s @e[tag=DeathMarker,limit=1]

execute if score Intro CellDeathTime matches 710 run function scp:events/intro/breach/start/die