tag @e[tag=Escort2] remove go
execute unless score @e[tag=Escort2,limit=1] IntroP matches 9.. run execute as @e[tag=EscortCheck] at @s run execute if entity @p[distance=..2.5] run tag @e[tag=Escort2] add go
execute if score @e[tag=Escort2,limit=1] IntroP matches 9.. run execute positioned 4 29 -24 run execute if entity @p[dx=9,dz=7.5] run tag @e[tag=Escort2] add go

execute if entity @e[tag=Escort2,tag=!go] run function scp:events/intro/breach/start/guards/stare