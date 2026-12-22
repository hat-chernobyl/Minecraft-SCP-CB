execute if entity @s[type=item,nbt={Item:{id:"scp:keycard1"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:pcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard1"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard2"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:pcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard2"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard3"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:pcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard3"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard4"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:pcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard4"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard5"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:pcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard5"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:pcard"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:keycard1",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:pcard"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:mcard"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:keycard1",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:mcard"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:bhand"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:hand",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:bhand"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:hand"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:bhand",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:hand"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:medkit"}}] run execute store result score @e[name=Bob] MedKitRandom run random value 2..4
execute if entity @e[name=Bob,scores={MedKitRandom=3}] run execute if entity @s[type=item,nbt={Item:{id:"scp:medkit"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:bmedkit",Count:1}}
execute if entity @e[name=Bob,scores={MedKitRandom=3}] run execute if entity @s[type=item,nbt={Item:{id:"scp:medkit"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:bmedkit"}}] run execute store result score @e[name=Bob] MedKitRandom run random value 2..4
execute if entity @e[name=Bob,scores={MedKitRandom=3}] run execute if entity @s[type=item,nbt={Item:{id:"scp:bmedkit"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:medkit",Count:1}}
execute if entity @e[name=Bob,scores={MedKitRandom=3}] run execute if entity @s[type=item,nbt={Item:{id:"scp:bmedkit"}}] run kill @s

tp @s[tag=!RefineHold] ~ ~ ~-9