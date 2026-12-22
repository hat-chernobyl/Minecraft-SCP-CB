#hold onto the score rq
scoreboard players operation Room GenerateRoomHold = Room GenerateRoom

execute store result score Room GenerateRoom run random value 1..2

#variation 1 water
execute if score Room GenerateRoom matches 1 run function scp:generate/rooms/lcz/south/3hw/water

#variation 2 electric
execute if score Room GenerateRoom matches 2 run function scp:generate/rooms/lcz/south/3hw/electric

scoreboard players operation Room GenerateRoom = Room GenerateRoomHold