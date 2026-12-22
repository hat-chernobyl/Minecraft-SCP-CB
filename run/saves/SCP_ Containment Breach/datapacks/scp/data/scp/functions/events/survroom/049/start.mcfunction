scoreboard players add Event 049SL 1
function scp:sfx/scp/scp049/step
playsound scp:door.error master @a ~ ~ ~ 1 1 1
playsound scp:sdoor_open master @a ~ ~ ~ 1 1 1
tag @e[tag=survroomkeycardeast] add forceopen
tag @e[tag=survroomkeycardnorth] add forceopen
tag @e[tag=survroomkeycardupeast] add forceopen
tag @e[tag=survroomkeycardupnorth] add forceopen
tag @e[tag=room2sl] add door
tag @e[tag=room2sl] add music
tag @e[tag=SCP049] add breathe