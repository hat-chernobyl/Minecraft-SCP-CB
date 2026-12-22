#execute as @p at @s run execute as @e[tag=validspawn,distance=16..48,limit=1,sort=random] at @s run function scp:scps/spawn/all/main
execute if score Difficulty Difficulty matches 1 run execute store result score SCPSpawnR WhichSCP run random value 1..125
execute if score Difficulty Difficulty matches 2 run execute store result score SCPSpawnR WhichSCP run random value 1..100
execute if score Difficulty Difficulty matches 3 run execute store result score SCPSpawnR WhichSCP run random value 1..50

execute if score SCPSpawnR WhichSCP matches 25 run execute as @p at @s run execute as @e[tag=validspawn,distance=24..58,limit=1,sort=random] at @s run function scp:scps/spawn/all/main

schedule function scp:scps/spawn/run 2t