#generate the next room..

#7a
execute store result score Room GenerateRoom run random value 1..5

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1..2 run function scp:generate/order/lcz/a/7/3hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 3..4 run function scp:generate/order/lcz/a/7/2hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 5 run function scp:generate/order/lcz/a/7/de

tag @e[tag=Base] remove Active

#generate the room
summon minecraft:marker 97 9 -42 {Tags:["north","a","2hw","RoomMarker","NoBigRoom"]}
