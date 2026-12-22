execute if entity @s[tag=closed] run function scp:door/blast/closing

execute if entity @s[tag=open] run function scp:door/blast/opening

scoreboard players add @s BDoorTime 1