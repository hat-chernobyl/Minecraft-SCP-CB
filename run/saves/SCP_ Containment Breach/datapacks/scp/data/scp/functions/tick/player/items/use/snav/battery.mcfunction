execute store result score @s HaveBattery run clear @a scp:battery 0

execute if score @s HaveBattery matches 1.. run function scp:tick/player/items/use/snav/snav

execute if score @s HaveBattery matches 0 run title @p actionbar "COULD NOT CONNECT TO SITE DATABASE"

scoreboard players set @s snavuse 0