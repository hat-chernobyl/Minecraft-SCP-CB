execute positioned ~-4 ~ ~-2 run execute if entity @p[dx=7,dz=-2,dy=4] run tag @p add gateway
execute positioned ~-4 ~ ~-2 run execute unless entity @p[dx=7,dz=-2,dy=4] run function scp:room/securitygate/tag

execute if entity @p[tag=gateway,tag=!decon] run function scp:room/securitygate/start

execute if entity @p[tag=decon] run function scp:room/securitygate/east/time

execute if score Decon DeconTime matches 1 run function scp:room/securitygate/east/door/close

execute if score Decon DeconTime matches 25 run playsound scp:general.air master @a ~ ~ ~ 1 1 1

execute if score Decon DeconTime matches 25..100 run particle dust 1 1 1 7 ~ ~2 ~-3 -2 1 0 25 5

execute if score Decon DeconTime matches 150 run function scp:room/securitygate/east/door/open