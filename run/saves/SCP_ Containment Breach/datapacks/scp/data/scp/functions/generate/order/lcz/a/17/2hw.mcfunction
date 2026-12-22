#generate the next room..

#2a
execute store result score Room GenerateRoom run random value 1..5

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1..2 run function scp:generate/order/lcz/a/18/chw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 3..5 run function scp:generate/order/lcz/a/18/de

tag @e[tag=Base] remove Active

#generate the room
summon minecraft:marker 97 9 120 {Tags:["north","a","2hw","RoomMarker"]}
