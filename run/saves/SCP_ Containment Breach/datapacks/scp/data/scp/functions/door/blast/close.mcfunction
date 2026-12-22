execute if entity @s[tag=north] run function scp:door/blast/physical/half/north
execute if entity @s[tag=east] run function scp:door/blast/physical/half/east

playsound scp:door.bdoor_close master @a ~ ~ ~ 1 1 1

stopsound @a master scp:door.bdoor_open