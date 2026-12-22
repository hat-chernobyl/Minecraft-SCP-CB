playsound scp:player.useitem master @a ~ ~ ~ 1 1 1
clear @a scp:battery 1

execute if entity @e[tag=SCP173,distance=..10] run tag @a add found
execute if entity @e[tag=SCP106,distance=..10] run tag @a add found
execute if entity @e[tag=SCP049,distance=..10] run tag @a add found
execute if entity @e[tag=SCP096,distance=..10] run tag @a add found
execute if entity @e[tag=SCP096Rage,distance=..10] run tag @a add found
execute if entity @e[tag=SCP096Chase,distance=..10] run tag @a add found

execute if entity @e[tag=SCP173,distance=..10] run tellraw @a [{"text":"SCP173","color":"#bfbfbf"},{"text":" [..10 Blocks Nearby]","color":"#d90006"}]
execute if entity @e[tag=SCP106,distance=..10] run tellraw @a [{"text":"SCP106","color":"#bfbfbf"},{"text":" [..10 Blocks Nearby]","color":"#d90006"}]
execute if entity @e[tag=SCP049,distance=..10] run tellraw @a [{"text":"SCP049","color":"#bfbfbf"},{"text":" [..10 Blocks Nearby]","color":"#d90006"}]
execute if entity @e[tag=SCP096,distance=..10] run tellraw @a [{"text":"SCP096","color":"#bfbfbf"},{"text":" [..10 Blocks Nearby]","color":"#d90006"}]
execute if entity @e[tag=SCP096Rage,distance=..10] run tellraw @a [{"text":"SCP096","color":"#bfbfbf"},{"text":" [..10 Blocks Nearby]","color":"#d90006"}]
execute if entity @e[tag=SCP096Chase,distance=..10] run tellraw @a [{"text":"SCP096","color":"#bfbfbf"},{"text":" [..10 Blocks Nearby]","color":"#d90006"}]

execute if entity @p[tag=!found] run tellraw @a [{"text":"[No SCPs Found Nearby]"}]

tag @a remove found