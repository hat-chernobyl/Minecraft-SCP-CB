scoreboard players add TV CheckpointFlash 1

execute if score TV CheckpointFlash matches 15..29 run setblock ~-2 ~2 ~1 scp:lockdownlczon[facing=west]

execute if score TV CheckpointFlash matches 30..44 run setblock ~-2 ~2 ~1 scp:lockdownlczoff[facing=west]

execute if score TV CheckpointFlash matches 45.. run scoreboard players set TV CheckpointFlash 15

execute unless entity @p[tag=keycard] run function scp:door/checkpoints/lcz/on/room