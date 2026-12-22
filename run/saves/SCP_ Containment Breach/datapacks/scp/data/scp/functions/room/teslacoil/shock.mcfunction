execute if entity @s[tag=north] run fill ~1 ~ ~ ~-1 ~4 ~ scp:electricity[facing=north]
execute if entity @s[tag=east] run fill ~ ~ ~1 ~ ~4 ~-1 scp:electricity[facing=east]

execute positioned ~-1.25 ~ ~-1.25 run execute as @e[tag=!dead,dx=1.5,dy=4,dz=1.5,tag=shock] at @s run function scp:room/teslacoil/kill

tag @p remove teslaidle