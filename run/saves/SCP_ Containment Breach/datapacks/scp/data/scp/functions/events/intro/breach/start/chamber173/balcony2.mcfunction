tp @e[tag=prop173] -8 32 -28 facing entity @e[tag=PropGuard3,limit=1]
playsound scp:character.balcony.ohshit master @a ~ ~ ~ 1 1 1
execute as @e[tag=PropGuard3] at @s run tp @s ~ ~ ~ facing entity @e[tag=prop173,limit=1]