#pre
execute if entity @e[tag=SCP106,tag=!106active,tag=!106cooldown] run scoreboard players add SCPSpawnR 106ChanceTime 1
execute if score SCPSpawnR 106ChanceTime matches 200.. run function scp:scps/scp106/pre/randomize

#spawning
execute if entity @e[tag=106active] run function scp:scps/scp106/active
execute if entity @e[tag=106leaving] run function scp:scps/scp106/despawn/sink
execute if entity @e[tag=106cooldown] run scoreboard players add SCPSpawnR 106CoolDown 1

scoreboard players add SFX 106Breathe 1
execute if score SFX 106Breathe matches 49.. run function scp:scps/scp106/breathe

execute if score SCPSpawnR 106CoolDown matches 1200.. run function scp:scps/scp106/cooldown

execute if entity @e[tag=106spawning] run scoreboard players set Zone InZone 0
execute if entity @e[tag=106chase] run scoreboard players set Zone InZone 16