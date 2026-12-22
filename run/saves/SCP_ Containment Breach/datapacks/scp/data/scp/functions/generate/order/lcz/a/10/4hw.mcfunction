#generate the 3 adjacent rooms

#9a
function scp:generate/order/lcz/a/9/2hw

#10b
execute store result score Room GenerateRoom run random value 1..3

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1..2 run function scp:generate/order/lcz/b/10/2hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 3 run function scp:generate/order/lcz/b/10/de

tag @e[tag=Base] remove Active

#11a
function scp:generate/order/lcz/a/11/2hw

#generate the room
summon minecraft:marker 97 9 -6 {Tags:["10a4hw","a","4hw","StartRoom","RoomMarker"]}
