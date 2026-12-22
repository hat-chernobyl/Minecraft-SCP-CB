execute as @e[tag=SCP049] at @s run tp @s ~ ~ ~ facing ~ ~ ~-1

schedule clear scp:sfx/scp/scp049/step
execute if score Event 049SLTime matches 280 run scoreboard players add Event 049SL 1
execute if score Event 049SLTime matches 280 run function scp:sfx/scp/scp049/step