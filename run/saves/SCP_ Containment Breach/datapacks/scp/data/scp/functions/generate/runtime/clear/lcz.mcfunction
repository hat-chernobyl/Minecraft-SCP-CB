tp @s ~ ~ ~-5

execute unless entity @e[tag=lczdeath,z=-183,dz=-50] run execute positioned ~ ~ ~-3 run fill ~ ~ ~ ~-98 ~30 ~8 air
#execute unless entity @e[tag=lczdeath,z=-183,dz=-50] run execute positioned ~ ~-5 ~-3 run fill ~ ~ ~ ~-137 ~-30 ~8 air
execute unless entity @e[tag=lczdeath,z=-183,dz=-50] run execute positioned ~ ~ ~-3 run kill @e[tag=!DeathMarker,tag=!SaveNode,tag=!RoomMarker,tag=!RowMarker,tag=!lczdeath,dx=-98,dy=30,dz=8]

execute if entity @e[tag=lczdeath,z=-183,dz=-50] run kill @s