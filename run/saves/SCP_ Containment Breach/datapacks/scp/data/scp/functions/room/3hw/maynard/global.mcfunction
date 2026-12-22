scoreboard players add Event Maynard 1

execute if score Event Maynard matches 1 run function scp:room/3hw/maynard/start

execute if score Event Maynard matches 10 run setblock ~1 ~6 ~ scp:corrosion

execute if score Event Maynard matches 20 run setblock ~-1 ~6 ~ scp:corrosion

execute if score Event Maynard matches 30 run setblock ~ ~6 ~1 scp:corrosion

execute if score Event Maynard matches 40 run setblock ~ ~6 ~-1 scp:corrosion

execute if score Event Maynard matches 50 run function scp:room/3hw/maynard/drop

execute if score Event Maynard matches 55.. run execute as @e[type=scp:maynard] at @s run execute if block ~ ~-0.1 ~ scp:concrete run function scp:room/3hw/maynard/impact