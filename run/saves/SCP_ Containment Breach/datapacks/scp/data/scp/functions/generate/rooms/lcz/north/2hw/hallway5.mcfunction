execute store result score Room GenerateRoom run random value 1..2

execute if score Room GenerateRoom matches 3 run place template scp:rooms/lcz/2hw/variation_5/northguard ~-9 ~1 ~-9

execute if score Room GenerateRoom matches 1..2 run place template scp:rooms/lcz/2hw/variation_5/north ~-9 ~1 ~-9

#no guard variant at the moment