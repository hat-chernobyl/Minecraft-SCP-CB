execute if entity @e[tag=SCP049,tag=Active] if entity @e[tag=SCP173,tag=!Contained] run scoreboard players set SCPSpawn WhichSCP 3
execute if entity @e[tag=SCP049,tag=Active] if entity @e[tag=SCP173,tag=Contained] run scoreboard players set SCPSpawn WhichSCP 2
execute if entity @e[tag=SCP049,tag=!Active] if entity @e[tag=SCP173,tag=!Contained] run scoreboard players set SCPSpawn WhichSCP 1
execute if entity @e[tag=SCP049,tag=!Active] if entity @e[tag=SCP173,tag=Contained] run scoreboard players set SCPSpawn WhichSCP 0

execute if score SCPSpawn WhichSCP matches 3 run function scp:scps/spawn/all/spawns/all
execute if score SCPSpawn WhichSCP matches 2 run function scp:scps/spawn/all/spawns/049096
execute if score SCPSpawn WhichSCP matches 1 run function scp:scps/spawn/all/spawns/173096
execute if score SCPSpawn WhichSCP matches 0 run function scp:scps/spawn/spawns/096