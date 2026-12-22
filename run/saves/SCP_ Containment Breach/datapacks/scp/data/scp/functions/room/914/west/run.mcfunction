tag @e[tag=914] add global

scoreboard players set 914Refine 914RefineTime 0

execute positioned as @e[tag=914] run fill ~1 ~-2 ~-5 ~-1 ~-2 ~5 minecraft:black_concrete replace minecraft:redstone_block

execute if entity @e[tag=914Option,nbt={ItemRotation:5b}] run function scp:room/914/west/refine/rough
execute if entity @e[tag=914Option,nbt={ItemRotation:6b}] run function scp:room/914/west/refine/coarse
execute if entity @e[tag=914Option,nbt={ItemRotation:7b}] run function scp:room/914/west/refine/equal
execute if entity @e[tag=914Option,nbt={ItemRotation:0b}] run function scp:room/914/west/refine/fine
execute if entity @e[tag=914Option,nbt={ItemRotation:1b}] run function scp:room/914/west/refine/veryfine