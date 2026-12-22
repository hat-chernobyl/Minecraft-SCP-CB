tag @e[tag=room2sl] remove 049sl
tag @e[tag=room2sl] remove global
tag @e[tag=room2sl] remove music
tag @e[tag=SCP049] add Active
scoreboard players set Event 049SL 0
schedule clear scp:sfx/scp/scp049/step
data merge entity @e[tag=SCP049,limit=1] {NoAI:0}