scoreboard players add SFX Water 1
execute if entity @p[distance=..5,tag=!water] run function scp:sfx/water/run
execute if score SFX Water matches 100.. run tag @p remove water
execute if entity @p[distance=5..6] run tag @p remove water