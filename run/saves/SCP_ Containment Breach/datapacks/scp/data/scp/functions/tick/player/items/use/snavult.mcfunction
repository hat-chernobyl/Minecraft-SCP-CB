scoreboard players set @a snavultuse 0
playsound scp:player.useitem master @a ~ ~ ~ 1 1 1

execute if entity @e[tag=SCP173,distance=..24] run tag @a add found
execute if entity @e[tag=SCP106,distance=..24] run tag @a add found
execute if entity @e[tag=SCP049,distance=..24] run tag @a add found
execute if entity @e[tag=SCP096,distance=..24] run tag @a add found
execute if entity @e[tag=SCP096Rage,distance=..24] run tag @a add found
execute if entity @e[tag=SCP096Chase,distance=..160] run tag @a add found

execute if entity @e[tag=SCP173,distance=17..24] run tellraw @a [{"text":"SCP173","color":"#bfbfbf"},{"text":" [..24 Blocks Nearby]","color":"#d90006"}]
execute if entity @e[tag=SCP106,distance=17..24] run tellraw @a [{"text":"SCP106","color":"#bfbfbf"},{"text":" [..24 Blocks Nearby]","color":"#d90006"}]
execute if entity @e[tag=SCP049,distance=17..24] run tellraw @a [{"text":"SCP049","color":"#bfbfbf"},{"text":" [..24 Blocks Nearby]","color":"#d90006"}]
execute if entity @e[tag=SCP096,distance=17..24] run tellraw @a [{"text":"SCP096","color":"#bfbfbf"},{"text":" [..24 Blocks Nearby]","color":"#d90006"}]
execute if entity @e[tag=SCP096Rage,distance=17..24] run tellraw @a [{"text":"SCP096","color":"#bfbfbf"},{"text":" [..24 Blocks Nearby]","color":"#d90006"}]

execute if entity @e[tag=SCP173,distance=9..16] run tellraw @a [{"text":"SCP173","color":"#bfbfbf"},{"text":" [..16 Blocks Nearby]","color":"dark_red"}]
execute if entity @e[tag=SCP106,distance=9..16] run tellraw @a [{"text":"SCP106","color":"#bfbfbf"},{"text":" [..16 Blocks Nearby]","color":"dark_red"}]
execute if entity @e[tag=SCP049,distance=9..16] run tellraw @a [{"text":"SCP049","color":"#bfbfbf"},{"text":" [..16 Blocks Nearby]","color":"dark_red"}]
execute if entity @e[tag=SCP096,distance=9..16] run tellraw @a [{"text":"SCP096","color":"#bfbfbf"},{"text":" [..16 Blocks Nearby]","color":"dark_red"}]
execute if entity @e[tag=SCP096Rage,distance=9..16] run tellraw @a [{"text":"SCP096","color":"#bfbfbf"},{"text":" [..16 Blocks Nearby]","color":"dark_red"}]

execute if entity @e[tag=SCP173,distance=..8] run tellraw @a [{"text":"SCP173","color":"#bfbfbf"},{"text":" [..8 Blocks Nearby]","color":"dark_red"}]
execute if entity @e[tag=SCP106,distance=..8] run tellraw @a [{"text":"SCP106","color":"#bfbfbf"},{"text":" [..8 Blocks Nearby]","color":"dark_red"}]
execute if entity @e[tag=SCP049,distance=..8] run tellraw @a [{"text":"SCP049","color":"#bfbfbf"},{"text":" [..8 Blocks Nearby]","color":"dark_red"}]
execute if entity @e[tag=SCP096,distance=..8] run tellraw @a [{"text":"SCP096","color":"#bfbfbf"},{"text":" [..8 Blocks Nearby]","color":"dark_red"}]
execute if entity @e[tag=SCP096Rage,distance=..8] run tellraw @a [{"text":"SCP096","color":"#bfbfbf"},{"text":" [..8 Blocks Nearby]","color":"dark_red"}]

execute if entity @e[tag=SCP096Chase,distance=..160] run tellraw @a [{"text":"Impending Doom approaches.","color":"dark_red"}]

execute if entity @p[tag=!found] run tellraw @a [{"text":"[No SCPs Found Nearby]"}]

tag @a remove found