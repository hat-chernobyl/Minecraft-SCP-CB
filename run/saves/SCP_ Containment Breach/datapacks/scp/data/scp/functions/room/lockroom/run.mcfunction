execute positioned ~-9 ~ ~-9 run execute if entity @p[dx=18,dy=2,dz=18] run function scp:sfx/gas/score

execute if entity @s[tag=eastnorth] run function scp:room/lockroom/eastnorth/run
execute if entity @s[tag=eastsouth] run function scp:room/lockroom/eastsouth/run
execute if entity @s[tag=westnorth] run function scp:room/lockroom/westnorth/run
execute if entity @s[tag=westsouth] run function scp:room/lockroom/westsouth/run

execute if entity @e[tag=SCP173,distance=..34] run setblock ~ ~1 ~ oak_wood