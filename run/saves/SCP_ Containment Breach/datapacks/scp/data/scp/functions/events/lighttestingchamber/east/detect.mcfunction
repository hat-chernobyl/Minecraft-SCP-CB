execute positioned ~1 ~ ~3 run execute unless entity @e[dx=6,dy=2,dz=5,tag=SCP173] run tag @e[tag=SCP173] remove glass

execute positioned ~1 ~ ~3 run execute if entity @p[dx=-4,dy=2,dz=5] run tag @e[tag=SCP173] add breakglass

execute if entity @p[tag=Blink] run execute if entity @e[tag=SCP173,tag=breakglass] run function scp:events/lighttestingchamber/east/glass