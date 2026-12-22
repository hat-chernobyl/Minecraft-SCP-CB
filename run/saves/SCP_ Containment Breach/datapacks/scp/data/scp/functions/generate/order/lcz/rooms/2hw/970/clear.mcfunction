tag @s remove generic

execute if entity @s[tag=north] run function scp:generate/rooms/lcz/north/2hw/970
execute if entity @s[tag=east] run function scp:generate/rooms/lcz/east/2hw/970

tag @s add BigRoom

execute if entity @s[tag=east] run execute positioned ~18 ~ ~ run execute if entity @e[tag=RoomMarker,distance=..2] run tag @s add NoBigRoom
execute if entity @s[tag=east] run execute positioned ~-18 ~ ~ run execute if entity @e[tag=RoomMarker,distance=..2] run tag @s add NoBigRoom

execute if entity @s[tag=north] run execute positioned ~ ~ ~18 run execute if entity @e[tag=RoomMarker,distance=..2] run tag @s add NoBigRoom
execute if entity @s[tag=north] run execute positioned ~ ~ ~-18 run execute if entity @e[tag=RoomMarker,distance=..2] run tag @s add NoBigRoom