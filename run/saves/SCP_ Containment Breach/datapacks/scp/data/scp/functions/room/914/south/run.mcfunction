tag @e[tag=914] add global

scoreboard players set 914Refine 914RefineTime 0

execute positioned as @e[tag=914] run fill ~-5 ~-2 ~-1 ~5 ~-2 ~-1 minecraft:black_concrete replace minecraft:redstone_block

execute if entity @e[tag=914Option,nbt={ItemRotation:5b}] run function scp:room/914/south/refine/rough
execute if entity @e[tag=914Option,nbt={ItemRotation:6b}] run function scp:room/914/south/refine/coarse
execute if entity @e[tag=914Option,nbt={ItemRotation:7b}] run function scp:room/914/south/refine/equal
execute if entity @e[tag=914Option,nbt={ItemRotation:0b}] run function scp:room/914/south/refine/fine
execute if entity @e[tag=914Option,nbt={ItemRotation:1b}] run function scp:room/914/south/refine/veryfine