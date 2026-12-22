#hold onto the score rq
scoreboard players operation Room GenerateRoomHold = Room GenerateRoom

execute store result score Room GenerateRoom run random value 1..4

#locker
execute if score Room GenerateRoom matches 1 run function scp:generate/rooms/lcz/chw/eastsouth/locker

#locker (broken)
execute if score Room GenerateRoom matches 2 run function scp:generate/rooms/lcz/chw/eastsouth/brokenlocker

#variation 1
execute if score Room GenerateRoom matches 3 run function scp:generate/rooms/lcz/chw/eastsouth/corner1

#variation 2
execute if score Room GenerateRoom matches 4 run function scp:generate/rooms/lcz/chw/eastsouth/corner2

#okay put it back now pls thx
scoreboard players operation Room GenerateRoom = Room GenerateRoomHold