#generate the next room..

#8a
execute store result score Room GenerateRoom run random value 1..2

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1 run function scp:generate/order/lcz/a/8/3hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 2 run function scp:generate/order/lcz/a/8/2hw

tag @e[tag=Base] remove Active

#generate the room
summon minecraft:marker 97 9 -24 {Tags:["north","a","2hw","RoomMarker","NoBigRoom"]}
