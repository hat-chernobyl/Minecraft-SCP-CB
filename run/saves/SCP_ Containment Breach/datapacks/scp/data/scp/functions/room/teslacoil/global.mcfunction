scoreboard players add @s TeslaCoil 1

execute if score @s TeslaCoil matches 1 run playsound scp:tesla.wind master @a ~ ~ ~ 1 1 1

execute if score @s TeslaCoil matches 10 run playsound scp:tesla.shock master @a ~ ~ ~ 1 1 1

execute if score @s TeslaCoil matches 10..20 run function scp:room/teslacoil/shock

execute if score @s TeslaCoil matches 21 run function scp:room/teslacoil/recharge

execute if score @s TeslaCoil matches 36 run tag @s remove global