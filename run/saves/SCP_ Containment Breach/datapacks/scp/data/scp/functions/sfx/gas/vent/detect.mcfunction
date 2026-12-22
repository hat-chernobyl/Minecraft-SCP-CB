scoreboard players add SFX Vent 1
execute if entity @p[distance=..7,tag=!vent] run function scp:sfx/gas/vent/run
execute if score SFX Vent matches 58.. run tag @p remove vent
execute if entity @p[distance=7..8] run tag @p remove vent