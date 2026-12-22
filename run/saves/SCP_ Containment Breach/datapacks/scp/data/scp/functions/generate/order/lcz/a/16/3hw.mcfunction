#generate the 2 adjacent rooms..

#4a
execute store result score Room GenerateRoom run random value 1..2

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1 run function scp:generate/order/lcz/a/17/2hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 2 run function scp:generate/order/lcz/a/17/de

#5b
execute store result score Room GenerateRoom run random value 1..3

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1..2 run function scp:generate/order/lcz/b/16/2hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 3 run function scp:generate/order/lcz/b/16/de

tag @e[tag=Base] remove Active

#generate the room
summon minecraft:marker 97 9 102 {Tags:["east","a","3hw","RoomMarker"]}
