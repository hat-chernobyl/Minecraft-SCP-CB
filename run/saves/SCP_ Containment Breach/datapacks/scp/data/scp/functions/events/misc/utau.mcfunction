execute store result score Random RandomEvent run random value 1..10000

execute if score Random RandomEvent matches 2 run playsound scp:funny.teto master @a ~ ~ ~ 1 1 1

execute if score Random RandomEvent matches 3 run execute as @p at @s run execute positioned ~-10 ~-10 ~-10 run function scp:events/misc/bulb

schedule function scp:events/misc/utau 1200t