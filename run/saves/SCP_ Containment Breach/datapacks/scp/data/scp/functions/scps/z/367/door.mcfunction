execute store result score SCPSpawnR PandyDoor run random value 1..5
execute if score SCPSpawnR PandyDoor matches 1 run execute as @p at @s run playsound scp:sdoor_open096 master @a ~ ~ ~ 0.05 1 0.05

schedule function scp:scps/z/367/door 10t