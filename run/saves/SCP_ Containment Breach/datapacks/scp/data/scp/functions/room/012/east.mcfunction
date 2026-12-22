execute positioned as @e[type=marker,tag=012keycardnorth] run execute unless entity @p[tag=keycard] run function scp:door/keycard/room/north/3

execute positioned ~ ~-5 ~ run execute if entity @p[distance=..4,tag=!012d] run function scp:room/012/door/east