#generate the next room..

#4a
execute store result score Room GenerateRoom run random value 1..7

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1 run function scp:generate/order/lcz/a/16/3hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 2..3 run function scp:generate/order/lcz/a/16/2hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 4..5 run function scp:generate/order/lcz/a/16/de
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 6..7 run function scp:generate/order/lcz/a/16/chw

tag @e[tag=Base] remove Active

#generate the room
summon minecraft:marker 97 9 84 {Tags:["north","a","2hw","RoomMarker"]}
