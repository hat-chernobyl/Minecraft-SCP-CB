execute store result score Room GenerateRoom run random value 1..4

execute if score Room GenerateRoom matches 1 run place template scp:rooms/lcz/2hw/teslacoil/northoff ~-9 ~1 ~-9

execute if score Room GenerateRoom matches 2..10 run place template scp:rooms/lcz/2hw/teslacoil/north ~-9 ~1 ~-9