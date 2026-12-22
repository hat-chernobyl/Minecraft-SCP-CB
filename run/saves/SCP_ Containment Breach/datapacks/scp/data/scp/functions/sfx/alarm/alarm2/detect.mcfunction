scoreboard players add SFX Alarm2 1
execute if entity @p[distance=..7,tag=!alarm2] run function scp:sfx/alarm/alarm2/run
execute if score SFX Alarm2 matches 34.. run tag @p remove alarm2
execute if entity @p[distance=7..8] run tag @p remove alarm2