scoreboard players set Zone InZone 1

#ROOMS

#939 storage area
execute positioned as @e[type=marker,tag=room3storage_1] run execute positioned ~-1 ~-1 ~-1 run execute if entity @p[dx=47,dy=17,dz=65] run function scp:room/939storage/run

#maynard
execute positioned as @e[type=marker,tag=!maynardran,tag=maynard] run execute if entity @p[distance=..15] run execute positioned ~-8 ~ ~-8 run execute if entity @p[dx=16,dy=8,dz=16] run function scp:room/3hw/maynard/run

#lockroom
execute as @e[type=marker,tag=lockroom] at @s run execute if entity @p[distance=..15] run function scp:room/lockroom/run

#security gateway
execute as @e[type=marker,tag=room2gw] at @s run execute if entity @p[distance=..15] run function scp:room/securitygate/run

#tesla
execute as @e[type=marker,tag=room2tesla_lcz] at @s run execute if entity @p[distance=..15] run execute positioned ~-8 ~ ~-8 run execute if entity @p[dx=16,dz=16,dy=5] run execute positioned ~8 ~ ~8 run execute unless score @s TeslaCoil matches 0..35 run function scp:room/teslacoil/detect

#tshapedlockroom
execute positioned as @e[type=marker,tag=room2doors] run execute if entity @p[distance=..15] run function scp:room/tshapedlocker/run

#controom5
execute positioned as @e[type=marker,tag=room2scps] run execute if entity @p[distance=..15] run function scp:room/storage/run

#controom5
execute positioned as @e[type=marker,tag=room2scps2] run execute if entity @p[distance=..35] run function scp:room/cont5/run

#914
execute as @e[type=marker,tag=914,tag=!global] at @s run execute if entity @p[distance=..15] run function scp:room/914/run

#012
execute as @e[type=marker,tag=room012] at @s run execute if entity @p[distance=..15] run function scp:room/012/run

#205
execute as @e[type=marker,tag=room205] at @s run execute if entity @p[distance=..15] run function scp:room/205/run

#archive
execute as @e[type=marker,tag=room1archive] at @s run execute if entity @p[distance=..15] run function scp:room/archive/run

#970
execute positioned as @e[type=marker,tag=room2storage] run execute if entity @p[distance=..15] run function scp:room/970/run

#1123
execute positioned as @e[type=marker,tag=room1123] run execute if entity @p[distance=..15] run function scp:room/1123/run

#light testing chamber
execute positioned as @e[type=marker,tag=room2testroom2] run execute if entity @p[distance=..15] run function scp:room/lighttestingchamber/run

#surveillance room
execute positioned as @e[type=marker,tag=room2sl,tag=!global] run execute if entity @p[distance=..15] run function scp:room/survroom/run

#EVENTS

#storeroom
execute positioned as @e[type=marker,tag=room2closets] run execute if entity @p[distance=..15] run execute if entity @e[type=scp:statue,tag=SCP173,tag=!Contained] run function scp:room/storeroom/run

#SFX

#water3hw
execute positioned as @e[type=marker,tag=room3,tag=water] run execute if entity @p[distance=..15] run function scp:sfx/water/detect

#endroom
execute positioned as @e[type=marker,tag=endroom] run execute if entity @p[distance=..15] run execute positioned ~-8 ~ ~-8 run function scp:sfx/alarm/detect