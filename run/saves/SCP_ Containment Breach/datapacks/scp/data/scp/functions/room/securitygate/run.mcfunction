execute if entity @s[tag=!room2gw_b,tag=north] run function scp:room/securitygate/north/run
execute if entity @s[tag=!room2gw_b,tag=east] run function scp:room/securitygate/east/run

execute if entity @s[tag=room2gw_b] run function scp:room/securitygate/broken

execute if score Decon DeconTime matches 0..150 run scoreboard players add Decon DeconTime 1