#generate the 2 adjacent rooms..

#6a
execute store result score Room GenerateRoom run random value 1..3

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1..2 run function scp:generate/order/lcz/a/6/2hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 3 run function scp:generate/order/lcz/a/6/de

#7b
execute store result score Room GenerateRoom run random value 1..3

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1..2 run function scp:generate/order/lcz/b/7/2hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 3 run function scp:generate/order/lcz/b/7/de

tag @e[tag=Base] remove Active

#generate the room
summon minecraft:marker 97 9 -60 {Tags:["east","a","3hw","RoomMarker"]}
