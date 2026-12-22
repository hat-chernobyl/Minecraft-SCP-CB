kill @s

#generate
summon minecraft:armor_stand ~ ~ ~ {Tags:["d","3hw","RoomMarker","east","Temp"]}

summon minecraft:armor_stand ~18 ~ ~ {Tags:["x","checkpoint","RoomMarker","Temp"]}

execute positioned ~ ~ ~18 run function scp:generate/order/lcz/row4/determine

#next room
tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute as @e[tag=TempRoomDeterminer] at @s run execute if score Room GenerateRoom matches 0 run function scp:generate/order/lcz/d/no
execute if entity @e[tag=Active] run execute as @e[tag=TempRoomDeterminer] at @s run execute if score Room GenerateRoom matches 1..2 run function scp:generate/order/lcz/d/right/2hw
execute if entity @e[tag=Active] run execute as @e[tag=TempRoomDeterminer] at @s run execute if score Room GenerateRoom matches 3 run function scp:generate/order/lcz/d/directional/north/de
execute if entity @e[tag=Active] run execute as @e[tag=TempRoomDeterminer] at @s run execute if score Room GenerateRoom matches 4 run function scp:generate/order/lcz/d/directional/south/de
execute if entity @e[tag=Active] run execute as @e[tag=TempRoomDeterminer] at @s run execute if score Room GenerateRoom matches 5 run function scp:generate/order/lcz/d/right/skip

tag @e[tag=Base] remove Active