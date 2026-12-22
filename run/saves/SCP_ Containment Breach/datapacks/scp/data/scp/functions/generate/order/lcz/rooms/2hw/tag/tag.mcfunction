execute if entity @s[tag=north] run execute positioned ~18 ~ ~ run execute if entity @e[tag=RoomMarker,distance=..2] run tag @s add NoBigRoom
execute if entity @s[tag=north] run execute positioned ~-18 ~ ~ run execute if entity @e[tag=RoomMarker,distance=..2] run tag @s add NoBigRoom

execute if entity @s[tag=east] run execute positioned ~ ~ ~18 run execute if entity @e[tag=RoomMarker,distance=..2] run tag @s add NoBigRoom
execute if entity @s[tag=east] run execute positioned ~ ~ ~-18 run execute if entity @e[tag=RoomMarker,distance=..2] run tag @s add NoBigRoom

function scp:generate/order/lcz/rooms/2hw/tag/find