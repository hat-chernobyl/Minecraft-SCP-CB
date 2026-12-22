execute if score Difficulty Difficulty matches 1 run execute store result score SCPSpawn WhichSCP run random value 1..5
execute if score Difficulty Difficulty matches 2 run execute store result score SCPSpawn WhichSCP run random value 2..5
execute if score Difficulty Difficulty matches 3 run execute store result score SCPSpawn WhichSCP run random value 3..5

execute if score SCPSpawn WhichSCP matches 1..4 run function scp:scps/spawn/spawns/173
execute if score SCPSpawn WhichSCP matches 5 run function scp:scps/spawn/spawns/049