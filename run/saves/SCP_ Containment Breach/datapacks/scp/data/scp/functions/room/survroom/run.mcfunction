execute if entity @e[tag=survroomkeycardnorth] run function scp:room/survroom/north/run
execute if entity @e[tag=survroomkeycardeast] run function scp:room/survroom/east/run

execute as @e[tag=upsl] at @s run execute if block ~ ~ ~ scp:skdoor[open=true] run execute unless entity @e[tag=room2sl,tag=ran] run function scp:events/survroom/run

 execute as @e[tag=049sl,tag=north] at @s run function scp:events/survroom/049/north/run
 execute as @e[tag=049sl,tag=east] at @s run function scp:events/survroom/049/east/run
 execute as @e[tag=room2sl,tag=music] at @s run execute positioned ~-16 ~ ~-16 run execute if entity @p[dx=27,dz=27,dy=10] run tag @s add play
 execute as @e[tag=room2sl] at @s run execute positioned ~-16 ~ ~-16 run function scp:room/survroom/music