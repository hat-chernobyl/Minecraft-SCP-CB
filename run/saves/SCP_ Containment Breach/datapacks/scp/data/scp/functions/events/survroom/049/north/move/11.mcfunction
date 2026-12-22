execute as @e[tag=SCP049] at @s run tp @s ~ ~ ~ facing ~-1 ~ ~-4

schedule clear scp:sfx/scp/scp049/step
execute if score Event 049SLTime matches 410 run execute as @e[tag=SCP049] at @s run playsound scp:events.049sr2 master @a ~ ~ ~ 1 1 1
execute if score Event 049SLTime matches 530 run scoreboard players add Event 049SL 1
execute if score Event 049SLTime matches 530 run function scp:sfx/scp/scp049/step