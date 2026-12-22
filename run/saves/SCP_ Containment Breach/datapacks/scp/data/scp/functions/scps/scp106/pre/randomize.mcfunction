scoreboard players set SCPSpawnR 106ChanceTime 0

execute if score Difficulty Difficulty matches 1 run execute store result score SCPSpawnR 106Chance run random value 1..30
execute if score Difficulty Difficulty matches 2 run execute store result score SCPSpawnR 106Chance run random value 1..28
execute if score Difficulty Difficulty matches 3 run execute store result score SCPSpawnR 106Chance run random value 1..23

execute if score SCPSpawnR 106Chance matches 1 run function scp:scps/scp106/pre/spawn