tag @s remove generic

execute if entity @s[tag=north] run function scp:generate/rooms/lcz/north/2hw/teslacoil
execute if entity @s[tag=east] run function scp:generate/rooms/lcz/east/2hw/teslacoil

tag @e[tag=Base] remove Active