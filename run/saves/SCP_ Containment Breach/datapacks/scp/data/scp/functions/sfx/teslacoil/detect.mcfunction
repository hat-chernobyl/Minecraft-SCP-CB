scoreboard players add SFX TeslaIdle 1
execute if entity @p[distance=..7,tag=!teslaidle] run function scp:sfx/teslacoil/run
execute if score SFX TeslaIdle matches 38.. run tag @p remove teslaidle
execute if entity @p[distance=7..8] run tag @p remove teslaidle