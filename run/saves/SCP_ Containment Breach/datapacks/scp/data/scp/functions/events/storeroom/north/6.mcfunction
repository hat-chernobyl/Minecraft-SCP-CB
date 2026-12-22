playsound scp:statue_attack master @a ~4 ~ ~ 1 1 1

execute as @e[tag=StoreRoomScientist] at @s run summon scp:scientistdead ~ ~ ~ {NoAI:1,PersistenceRequired:1,Invulnerable:1,Silent:1}
execute as @e[tag=StoreRoomScientist] at @s run tp @s ~ ~-5 ~