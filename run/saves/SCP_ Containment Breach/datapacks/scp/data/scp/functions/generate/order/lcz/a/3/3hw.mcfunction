#generate the 2 adjacent rooms..

#2a
execute store result score Room GenerateRoom run random value 1..2

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1 run function scp:generate/order/lcz/a/2/2hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 2 run function scp:generate/order/lcz/a/2/de

#3b
execute store result score Room GenerateRoom run random value 1..3

tag @e[tag=Base] add Active
execute if score Room GenerateRoom matches 1..2 run function scp:generate/order/lcz/b/3/2hw
execute if score Room GenerateRoom matches 3 run function scp:generate/order/lcz/b/3/de

tag @e[tag=Base] remove Active

#generate the room
summon minecraft:marker 97 9 -132 {Tags:["east","a","3hw","RoomMarker"]}
