#hold onto the score rq
scoreboard players operation Room GenerateRoomHold = Room GenerateRoom

execute store result score Room GenerateRoom run random value 1..3

#variation 1 no catwalk
execute if score Room GenerateRoom matches 1 run function scp:generate/rooms/lcz/4hw/generic

#variation 2 catwalk
execute if score Room GenerateRoom matches 2 run function scp:generate/rooms/lcz/4hw/catwalk

#variation 3 one with the pizza day poster
execute if score Room GenerateRoom matches 3 run function scp:generate/rooms/lcz/4hw/pizza

#okay put it back now pls thx
scoreboard players operation Room GenerateRoom = Room GenerateRoomHold