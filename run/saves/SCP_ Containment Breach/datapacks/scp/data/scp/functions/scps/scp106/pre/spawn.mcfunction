scoreboard players set SCPSpawnR 106Chance 0

tag @e[tag=SCP106] add 106active
tag @e[tag=SCP106] add 106spawning

execute as @p at @s run function scp:scps/scp106/pre/player

playsound scp:106.spawn master @a ~ ~ ~ 1 1 1