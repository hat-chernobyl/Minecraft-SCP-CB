execute if entity @p[dx=-6,dy=2,dz=-6] run tag @p add Gas
execute unless entity @p[dx=-6,dy=2,dz=-6] run tag @p remove Gas

execute if entity @e[dx=-6,dy=2,dz=-6,tag=SCP173] run execute positioned ~2 ~ ~2 run function scp:room/lockroom/eastsouth/cctv/1
execute unless entity @e[dx=-6,dy=2,dz=-6,tag=SCP173] run execute positioned ~2 ~ ~2 run function scp:room/lockroom/eastsouth/cctv/2