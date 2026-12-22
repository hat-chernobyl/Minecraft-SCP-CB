#hold onto the score rq
scoreboard players operation Room GenerateRoomHold = Room GenerateRoom

execute store result score Room GenerateRoom run random value 1..5

#variation 1 water
execute if score Room GenerateRoom matches 1..2 run function scp:generate/rooms/lcz/east/3hw/water

#variation 2 electric
execute if score Room GenerateRoom matches 3..4 run function scp:generate/rooms/lcz/east/3hw/electric

#variation 3 pipes
execute if score Room GenerateRoom matches 5 run function scp:generate/rooms/lcz/east/3hw/pipes

scoreboard players operation Room GenerateRoom = Room GenerateRoomHold