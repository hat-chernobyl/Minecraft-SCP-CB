execute if score SCPSpawnR 106ChaseTime matches 1200.. run tag @s add 106timerup
execute if score SCPSpawnR 106ChaseTime matches 3600.. run function scp:scps/scp106/despawn/leave

tp @s ^ ^ ^0.1 facing entity @p[gamemode=adventure]