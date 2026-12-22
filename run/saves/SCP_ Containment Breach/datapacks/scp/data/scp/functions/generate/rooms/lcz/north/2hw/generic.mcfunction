execute store result score Room GenerateRoom run random value 1..23

execute if score Room GenerateRoom matches 2..23 run place template scp:rooms/lcz/2hw/generic/north ~-9 ~1 ~-9

execute if score Room GenerateRoom matches 1 run place template scp:rooms/lcz/2hw/generic/northluka ~-9 ~1 ~-9