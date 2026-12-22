execute as @e[tag=SCP049] at @s run tp @s ~ ~ ~ facing ~-4 ~2 ~-1

schedule clear scp:sfx/scp/scp049/step
execute if score Event 049SLTime matches 310 run execute as @e[tag=SCP049] at @s run playsound scp:events.049sr1 master @a ~ ~ ~ 1 1 1
execute if score Event 049SLTime matches 500 run scoreboard players add Event 049SL 1
execute if score Event 049SLTime matches 500 run function scp:sfx/scp/scp049/step