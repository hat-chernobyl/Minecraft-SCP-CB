#escort on the other side
execute positioned 8 29 -1 run execute if entity @p[dx=15,dz=15,dy=5] run tag @e[tag=OtherEscort] add go

execute positioned 29 31 22 run tag @e[tag=OtherEscort,distance=..0.5] remove go
execute as @e[tag=OtherEscort,tag=go] at @s run tp @s ~ ~ ~0.09 facing ~ ~ ~5

#franklin
execute positioned 1 25 -14 run execute if entity @p[dx=11,dz=15,dy=11] run tag @e[tag=Franklin,tag=!173] add go
execute positioned -2 25 -6 run execute if entity @e[tag=Franklin,distance=..0.5] run function scp:events/intro/breach/start/franklin
execute as @e[tag=Franklin,tag=go,tag=!173] at @s run tp @s ~-0.16 ~ ~ facing ~-3 ~ ~

#random ahh guard listening to music
execute as @e[tag=OtherGuard] at @s run tp @s ~ ~ ~ facing entity @p