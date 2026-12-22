scoreboard players add SCPSpawnR 106SinkTime 1

execute as @e[tag=SCP106] at @s run tp @s ~ ~-0.21 ~

execute if score SCPSpawnR 106SinkTime matches 15.. run function scp:scps/scp106/despawn/gone