execute as @p at @s run function scp:scps/scp106/marker/teleport

scoreboard players add SCPSpawnR 106ChaseTime 1

execute if score Difficulty Difficulty matches 1 run function scp:scps/scp106/difficulty/1
execute if score Difficulty Difficulty matches 2 run function scp:scps/scp106/difficulty/2
execute if score Difficulty Difficulty matches 3 run function scp:scps/scp106/difficulty/3

execute if entity @p[distance=16..] run function scp:scps/scp106/despawn/teleport

execute if entity @p[tag=!dead,distance=..1,gamemode=adventure] run function scp:spiral/death/scp/106nopd