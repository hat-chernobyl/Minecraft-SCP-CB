scoreboard players add SCPSpawnR 106SpawnTime 1

execute as @e[tag=SCP106] at @s run tp @s ~ ~0.00833333333333 ~ facing entity @p[gamemode=adventure]

execute if score SCPSpawnR 106SpawnTime matches 240.. run function scp:scps/scp106/emerge/stop