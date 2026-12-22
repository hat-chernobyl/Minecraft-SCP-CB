execute if entity @s[type=item,nbt={Item:{id:"scp:mcard"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:keycard2",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:mcard"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:pcard"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:keycard2",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:pcard"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:scp500"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:scp427",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:scp500"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:bhand"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:hand",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:bhand"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:hand"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:bhand",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:hand"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard1"}}] run function scp:room/914/keycard/level1
execute if score 914Refine 914Random matches ..4 run execute if entity @s[type=item,nbt={Item:{id:"scp:keycard1"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:keycard2",Count:1}}
execute if score 914Refine 914Random matches 5 run execute if entity @s[type=item,nbt={Item:{id:"scp:keycard1"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:mcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard1"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard2"}}] run function scp:room/914/keycard/level2
execute if score 914Refine 914Random matches ..3 run execute if entity @s[type=item,nbt={Item:{id:"scp:keycard2"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:keycard3",Count:1}}
execute if score 914Refine 914Random matches 4 run execute if entity @s[type=item,nbt={Item:{id:"scp:keycard2"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:mcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard2"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard3"}}] run function scp:room/914/keycard/level3
execute if score 914Refine 914Random matches 20 run execute if entity @s[type=item,nbt={Item:{id:"scp:keycard3"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:keycard4",Count:1}}
execute if score 914Refine 914Random matches ..19 run execute if entity @s[type=item,nbt={Item:{id:"scp:keycard3"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:pcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard3"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard4"}}] run function scp:room/914/keycard/level4
execute if score 914Refine 914Random matches ..3 run execute if entity @s[type=item,nbt={Item:{id:"scp:keycard4"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:keycard5",Count:1}}
execute if score 914Refine 914Random matches 4 run execute if entity @s[type=item,nbt={Item:{id:"scp:keycard4"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:mcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard4"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard5"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:mcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard5"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:gasmaski"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:sgasmaski",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:gasmaski"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:medkit"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:smedkit",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:medkit"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:bmedkit"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:smedkit",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:bmedkit"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:nvgi"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:nvgredi",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:nvgi"}}] run kill @s

execute if entity @s[tag=!RefineHold] run tp @s ~ ~ ~-9