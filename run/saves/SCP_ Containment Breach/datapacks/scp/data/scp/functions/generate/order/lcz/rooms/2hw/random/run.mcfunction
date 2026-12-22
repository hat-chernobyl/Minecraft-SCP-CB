execute store result score Room GenerateRoom run random value 1..4

tag @e[tag=Base] add Active

#tesla coil
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1..2 run function scp:generate/order/lcz/rooms/2hw/teslacoil/clear

#t shaped locker
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 3 run function scp:generate/order/lcz/rooms/2hw/tshapedlocker/clear

#security gateway
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 4 run function scp:generate/order/lcz/rooms/2hw/securitygateway/clear