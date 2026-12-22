tag @s remove generic

execute if entity @s[tag=north] run function scp:generate/rooms/lcz/north/3hw/939
execute if entity @s[tag=east] run function scp:generate/rooms/lcz/east/3hw/939
execute if entity @s[tag=south] run function scp:generate/rooms/lcz/south/3hw/939
execute if entity @s[tag=west] run function scp:generate/rooms/lcz/west/3hw/939

place template minecraft:room3storage_d1 ~-42 ~-26 ~-32
place template minecraft:room3storage_d2 ~-42 ~-26 ~16