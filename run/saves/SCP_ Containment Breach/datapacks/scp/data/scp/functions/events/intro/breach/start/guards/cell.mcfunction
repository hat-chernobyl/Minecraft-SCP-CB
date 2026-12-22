execute positioned -5 29 -1 run execute if entity @p[distance=..1.1] run function scp:events/intro/breach/start/stepout

scoreboard players add Intro CellDeathTime 1

execute if score Intro CellDeathTime matches 220 run playsound scp:character.ulgrin.cellrefuse1 master @a ~ ~ ~ 1 1 1

execute if score Intro CellDeathTime matches 440 run playsound scp:character.ulgrin.cellrefuse2 master @a ~ ~ ~ 1 1 1

execute if score Intro CellDeathTime matches 660 run function scp:events/intro/breach/start/guards/cellkill

execute if score Intro CellDeathTime matches 760..859 run function scp:events/intro/breach/start/guards/gas

execute if score Intro CellDeathTime matches 820 run function scp:events/intro/breach/start/guards/celldie
execute if score Intro CellDeathTime matches 820..919 run execute as @p at @s run tp @s @e[tag=DeathMarker,limit=1]

execute if score Intro CellDeathTime matches 920 run function scp:events/intro/breach/start/die