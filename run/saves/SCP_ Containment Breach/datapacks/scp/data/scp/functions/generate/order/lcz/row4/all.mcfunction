#im really not going to optimize any of this

#find edges of hallways going upwards
execute as @e[tag=c,tag=2hw] at @s run function scp:generate/order/lcz/row4/findrow3/as

#generate base rooms
execute store result score Room GenerateRoom run random value 1..2

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1 run execute as @e[tag=c,tag=2hw,tag=!LeftEdge,tag=!RightEdge] at @s run execute positioned ~18 ~ ~ run function scp:generate/order/lcz/row4/rooms/3hw/west
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 2 run execute as @e[tag=c,tag=2hw,tag=!LeftEdge,tag=!RightEdge] at @s run execute positioned ~18 ~ ~ run function scp:generate/order/lcz/row4/rooms/4hw

execute store result score Room GenerateRoom run random value 1..3

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1 run execute as @e[tag=c,tag=2hw,tag=LeftEdge] at @s run execute positioned ~18 ~ ~ run function scp:generate/order/lcz/row4/rooms/3hw/south
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 2 run execute as @e[tag=c,tag=2hw,tag=LeftEdge] at @s run execute positioned ~18 ~ ~ run function scp:generate/order/lcz/row4/rooms/3hw/west
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 3 run execute as @e[tag=c,tag=2hw,tag=LeftEdge] at @s run execute positioned ~18 ~ ~ run function scp:generate/order/lcz/row4/rooms/chw/westsouth

execute store result score Room GenerateRoom run random value 1..3

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1 run execute as @e[tag=c,tag=2hw,tag=RightEdge] at @s run execute positioned ~18 ~ ~ run function scp:generate/order/lcz/row4/rooms/3hw/north
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 2 run execute as @e[tag=c,tag=2hw,tag=RightEdge] at @s run execute positioned ~18 ~ ~ run function scp:generate/order/lcz/row4/rooms/3hw/west
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 3 run execute as @e[tag=c,tag=2hw,tag=RightEdge] at @s run execute positioned ~18 ~ ~ run function scp:generate/order/lcz/row4/rooms/chw/westnorth

#now... the rooms.
execute as @e[tag=LeftEdge] at @s run execute positioned ~18 ~ ~18 run function scp:generate/order/lcz/row4/generate/right
execute as @e[tag=LeftEdge] at @s run execute positioned ~18 ~ ~-18 run function scp:generate/order/lcz/row4/generate/left