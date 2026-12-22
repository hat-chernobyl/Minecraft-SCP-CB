#maynard
execute store result score Room GenerateRoom run random value 1..3
execute if score Room GenerateRoom matches 1..2 run execute as @e[tag=room3,limit=1,sort=random] at @s run tag @s add maynard

tag @e[tag=room3,tag=!maynard] add canhavesinkhole
tag @e[tag=room4,tag=!maynard] add canhavesinkhole

#sinkhole
execute store result score Room GenerateRoom run random value 1..2
#execute if score Room GenerateRoom matches 2 run say meow meow meow meow
#execute if score Room GenerateRoom matches 2 run execute as @e[tag=canhavesinkhole,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/3hw/events/sinkhole/clear