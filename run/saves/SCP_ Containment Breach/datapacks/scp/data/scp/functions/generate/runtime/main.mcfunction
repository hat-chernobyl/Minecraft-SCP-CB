execute if score Room GenerateTime matches 0 run function scp:generate/runtime/start

#1 corner pls
execute if score Room GenerateTime matches 2 run function scp:generate/rowchecks/lcz/1corner

#determining row 3
execute if score Room GenerateTime matches 4 run function scp:generate/order/lcz/row3/determine

#determining row 4
execute if score Room GenerateTime matches 6 run execute if entity @e[tag=row4] run function scp:generate/order/lcz/row4/all

#check for exactly 4 checkpoints
execute if score Room GenerateTime matches 8 run function scp:generate/rowchecks/lcz/x/4checkpoints

#at least 4 deadends
execute if score Room GenerateTime matches 10 run function scp:generate/rowchecks/lcz/de/least4

#no more or less than 15-18 hallways
execute if score Room GenerateTime matches 12 run function scp:generate/rowchecks/lcz/hallway/check

#check for overlapping rooms
execute if score Room GenerateTime matches 13 run execute as @e[tag=RoomMarker] at @s run function scp:generate/rowchecks/lcz/overlap

#beyond here, rooms begin to generate.

execute if score Room GenerateTime matches 6 run tag @e[tag=checkpoint,limit=1,sort=random] add fakecheckpoint

execute if score Room GenerateTime matches 14 run tag @e[tag=2hw] add generic
execute if score Room GenerateTime matches 14 run tag @e[tag=3hw] add generic
execute if score Room GenerateTime matches 14 run tag @e[tag=4hw] add generic
execute if score Room GenerateTime matches 14 run tag @e[tag=chw] add generic
execute if score Room GenerateTime matches 14 run tag @e[tag=de] add generic

execute if score Room GenerateTime matches 15 run function scp:generate/runtime/clear/setup

execute if score Room GenerateTime matches 20..110 run execute as @e[tag=lczdeath] at @s run function scp:generate/runtime/clear/lcz

#spawn important rooms
execute if score Room GenerateTime matches 120 run function scp:generate/order/lcz/rooms/de/main
execute if score Room GenerateTime matches 130 run function scp:generate/order/lcz/rooms/2hw/main
execute if score Room GenerateTime matches 140 run function scp:generate/order/lcz/rooms/3hw/main
#execute if score Room GenerateTime matches 150 run function scp:generate/order/lcz/rooms/4hw/main

#spawn rooms
execute if score Room GenerateTime matches 160 run execute as @e[tag=checkpoint] at @s run function scp:generate/order/lcz/rooms/spawn/checkpoint
execute if score Room GenerateTime matches 170 run execute as @e[tag=4hw,tag=generic] at @s run function scp:generate/order/lcz/rooms/spawn/4hw
execute if score Room GenerateTime matches 180 run execute as @e[tag=chw,tag=generic] at @s run function scp:generate/order/lcz/rooms/spawn/chw
execute if score Room GenerateTime matches 190 run execute as @e[tag=de,tag=generic] at @s run function scp:generate/order/lcz/rooms/spawn/de
execute if score Room GenerateTime matches 200 run execute as @e[tag=2hw,tag=generic] at @s run function scp:generate/order/lcz/rooms/spawn/2hw
execute if score Room GenerateTime matches 210 run execute as @e[tag=3hw,tag=generic] at @s run function scp:generate/order/lcz/rooms/spawn/3hw

#spawn events
execute if score Room GenerateTime matches 220 run function scp:generate/order/lcz/rooms/3hw/events/main

#intro office
execute if score Room GenerateTime matches 225 run place template scp:rooms/lcz/de/intro_office 60 23 -41

#cleaning up the zone
execute if score Room GenerateTime matches 230 run function scp:generate/order/lcz/finish

#hcz
execute if score Room GenerateTime matches 240 run execute as @e[tag=checkpoint,tag=!fakecheckpoint] run execute positioned ~19 ~ ~ run function scp:generate/order/hcz/row1


#for lcz
#some quick rules to make it easier for myself to remember.
#row 2; no rooms leading downwards; deadends only after at least 1 room; corners only after at least 5 rooms
#row 3; only vertical hallways and deadends
#row 4;randomly decides if it will be horizontal or vertical and generates accordingly
#row 5; vertical hallways, 3ways, and 4ways only
