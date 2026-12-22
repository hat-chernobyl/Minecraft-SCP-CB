execute if score SCPSpawnR 106ChaseTime matches 1500.. run tag @e[tag=SCP106] add 106timerup
execute if score SCPSpawnR 106ChaseTime matches 3600.. run function scp:scps/scp106/despawn/leave

execute as @e[tag=SCP106] at @s run tp @s ^ ^ ^0.105 facing entity @p[gamemode=adventure]
