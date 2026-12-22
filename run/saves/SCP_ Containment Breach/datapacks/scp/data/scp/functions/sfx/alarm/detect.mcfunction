scoreboard players add SFX Alarm 1
execute if entity @p[dx=16,dz=16,dy=5,tag=!alarm] run execute positioned ~8 ~ ~8 run function scp:sfx/alarm/run
execute if score SFX Alarm matches 55.. run tag @p remove alarm
execute unless entity @p[dx=16,dz=16,dy=5] run tag @p remove alarm