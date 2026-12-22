execute store result score SCPSpawnR PandyLights run random value 1..25
execute if score SCPSpawnR PandyLights matches 1 run execute as @p at @s run execute positioned ~-10 ~-10 ~-10 run function scp:events/misc/bulb

schedule function scp:scps/z/367/lights 3t