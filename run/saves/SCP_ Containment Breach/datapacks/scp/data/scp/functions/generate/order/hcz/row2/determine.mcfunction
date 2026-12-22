execute store result score Room GenerateRoom run random value 1..2

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1 run function scp:generate/order/hcz/row2/vertical
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 2 run function scp:generate/order/hcz/row2/horizontal

tag @e[tag=Base] remove Active