execute if entity @s[type=item,nbt={Item:{id:"scp:mcard"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:coin",Count:4}}
execute if entity @s[type=item,nbt={Item:{id:"scp:mcard"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:nvgblue"}}] run summon minecraft:item ~ ~ ~-9 {Item:{id:"scp:nvg",Count:4}}
execute if entity @s[type=item,nbt={Item:{id:"scp:nvgblue"}}] run kill @s

execute if entity @s[type=item,nbt={Item:{id:"scp:scp513"}}] run tag @e[tag=914] add 513

kill @s[type=item]
execute if entity @s[tag=!RefineHold] run tp @s ~ ~ ~-9