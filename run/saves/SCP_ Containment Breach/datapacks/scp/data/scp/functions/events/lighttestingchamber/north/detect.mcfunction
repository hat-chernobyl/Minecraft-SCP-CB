execute positioned ~3 ~ ~-1 run execute unless entity @e[dx=5,dy=2,dz=-6,tag=SCP173] run tag @e[tag=SCP173] remove glass

execute positioned ~3 ~ ~-1 run execute if entity @p[dx=5,dy=2,dz=4] run tag @e[tag=SCP173] add breakglass

execute if entity @p[tag=Blink] run execute if entity @e[tag=SCP173,tag=breakglass] run function scp:events/lighttestingchamber/north/glass