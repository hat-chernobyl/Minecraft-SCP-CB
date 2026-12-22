execute if entity @s[tag=north] run fill ~5 ~-2 ~1 ~-5 ~-2 ~1 minecraft:redstone_block replace minecraft:black_concrete
execute if entity @s[tag=east] run fill ~-1 ~-2 ~5 ~-1 ~-2 ~-5 minecraft:redstone_block replace minecraft:black_concrete
execute if entity @s[tag=west] run fill ~1 ~-2 ~-5 ~-1 ~-2 ~5 minecraft:redstone_block replace minecraft:black_concrete
execute if entity @s[tag=south] run fill ~-5 ~-2 ~-1 ~5 ~-2 ~-1 minecraft:redstone_block replace minecraft:black_concrete

tag @s remove global
tag @s remove 513