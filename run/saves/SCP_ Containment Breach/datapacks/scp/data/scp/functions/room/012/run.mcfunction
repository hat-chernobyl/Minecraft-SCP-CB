execute if entity @e[type=marker,tag=room012,tag=north] run function scp:room/012/north
execute if entity @e[type=marker,tag=room012,tag=east] run function scp:room/012/east

execute positioned ~-8 ~-6 ~-8 if entity @p[tag=012d,dx=16,dz=16,dy=11] run scoreboard players set Zone InZone 9

execute positioned as @e[type=marker,tag=scp012kill] run execute if entity @p[distance=..1] run function scp:tick/player/death/music