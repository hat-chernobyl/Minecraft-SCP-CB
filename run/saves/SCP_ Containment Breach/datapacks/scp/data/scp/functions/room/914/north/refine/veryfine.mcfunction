execute if entity @s[type=item,nbt={Item:{id:"scp:keycard1"}}] run summon minecraft:item ~-9 ~ ~ {Item:{id:"scp:mcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard1"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard2"}}] run summon minecraft:item ~-9 ~ ~ {Item:{id:"scp:mcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard2"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard3"}}] run summon minecraft:item ~-9 ~ ~ {Item:{id:"scp:mcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard3"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard4"}}] run summon minecraft:item ~-9 ~ ~ {Item:{id:"scp:mcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard4"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:keycard5"}}] run summon minecraft:item ~-9 ~ ~ {Item:{id:"scp:mcard",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:keycard5"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:nav"}}] run summon minecraft:item ~-9 ~ ~ {Item:{id:"scp:navult",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:nav"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:mcard"}}] run summon minecraft:item ~-9 ~ ~ {Item:{id:"scp:keycard2",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:mcard"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:pcard"}}] run summon minecraft:item ~-9 ~ ~ {Item:{id:"scp:keycard2",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:pcard"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:bhand"}}] run summon minecraft:item ~-9 ~ ~ {Item:{id:"scp:hand",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:bhand"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:hand"}}] run summon minecraft:item ~-9 ~ ~ {Item:{id:"scp:bhand",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:hand"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:nvgredi"}}] run summon minecraft:item ~-9 ~ ~ {Item:{id:"scp:nvgbluei",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:nvgredi"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:gasmaski"}}] run summon minecraft:item ~-9 ~ ~ {Item:{id:"scp:sgasmaski",Count:1}}
execute if entity @s[type=item,nbt={Item:{id:"scp:gasmaski"}}] run kill @s

tp @s[tag=!RefineHold] ~-9 ~ ~