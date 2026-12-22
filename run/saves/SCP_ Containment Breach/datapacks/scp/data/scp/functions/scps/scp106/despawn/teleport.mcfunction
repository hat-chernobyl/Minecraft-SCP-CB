execute unless entity @s[tag=106timerup] run tp @s @e[tag=106tpmarker,limit=1,sort=random]
execute if entity @s[tag=106timerup] run function scp:scps/scp106/despawn/leave

playsound scp:oldman_ambient master @a ~ ~ ~ 1 1 1