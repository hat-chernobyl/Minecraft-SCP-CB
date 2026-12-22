execute if entity @e[tag=049nodeN,distance=..0.1] run function scp:events/survroom/049/turn
execute unless entity @e[tag=049nodeN,distance=..0.5] run tag @e[tag=room2sl] remove turn

execute as @e[tag=SCP049,tag=breathe] at @s run function scp:scps/scp049/active

execute if score @e[tag=SCP049,limit=1] SCP049See matches 1 run function scp:events/survroom/049/spot