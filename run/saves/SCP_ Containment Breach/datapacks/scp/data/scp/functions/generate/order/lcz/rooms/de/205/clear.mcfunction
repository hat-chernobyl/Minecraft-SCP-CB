tag @s remove generic

execute if entity @s[tag=north] run function scp:generate/rooms/lcz/north/de/205
execute if entity @s[tag=east] run function scp:generate/rooms/lcz/east/de/205
execute if entity @s[tag=south] run function scp:generate/rooms/lcz/south/de/205
execute if entity @s[tag=west] run function scp:generate/rooms/lcz/west/de/205

tag @s add BigRoom