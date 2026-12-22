#generate the next room..

#4b
execute store result score Room GenerateRoom run random value 1..2

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1 run function scp:generate/order/lcz/b/18/2hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 2 run function scp:generate/order/lcz/b/18/de

tag @e[tag=Base] remove Active

#generate the room
summon minecraft:armor_stand 97 9 138 {Tags:["18achw","a","chw","RoomMarker","Temp","north"]}
