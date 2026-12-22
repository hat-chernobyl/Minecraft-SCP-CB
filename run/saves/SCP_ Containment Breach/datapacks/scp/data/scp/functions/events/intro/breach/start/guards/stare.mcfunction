execute as @e[tag=Escort] at @s run tp @s ~ ~ ~ facing entity @p

scoreboard players add Intro CellDeathTime 1

execute if score Intro CellDeathTime matches 110 run playsound scp:character.ulgrin.escortrun1 master @a ~ ~ ~ 1 1 1

execute if score Intro CellDeathTime matches 300 run playsound scp:character.ulgrin.escortrun2 master @a ~ ~ ~ 1 1 1

execute if score Intro CellDeathTime matches 490 run playsound scp:character.ulgrin.escortrun3 master @a ~ ~ ~ 1 1 1

execute if score Intro CellDeathTime matches 680 run playsound scp:character.ulgrin.escortrunkill master @a ~ ~ ~ 1 1 1

execute if score Intro CellDeathTime matches 770 run function scp:events/intro/breach/start/guards/shoot
execute if score Intro CellDeathTime matches 770..869 run execute as @p at @s run tp @s @e[tag=DeathMarker,limit=1]