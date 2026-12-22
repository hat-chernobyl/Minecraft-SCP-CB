execute as @p at @s run function scp:spiral/save/storeinv

playsound scp:general.save master @a ~ ~ ~ 1 1 1
clear @a minecraft:warped_fungus_on_a_stick
execute as @p at @s run tp @e[tag=SaveHold] ~ ~100 ~ facing ^ ^ ^1000

#activate structure blocks
execute as @e[tag=saveslotmarker] at @s run setblock ~-1 ~2 ~ redstone_block
execute as @e[tag=saveslotmarker] at @s run setblock ~-1 ~2 ~ air

#save scores
scoreboard players operation SS1 LCZMusic = Music LCZMusic
scoreboard players operation SS1 DeconTime = Decon DeconTime
scoreboard players operation SS1 049Idle = SFX 049Idle
scoreboard players operation SS1 Difficulty = Difficulty Difficulty
scoreboard players operation SS1 HP = @p HP
scoreboard players operation SS1 LockTime = @e[tag=lockroom] LockTime
scoreboard players operation SS1 BreachTime = Intro BreachTime
scoreboard players operation SS1 BreachAlarm = Intro BreachAlarm
scoreboard players operation SS1 1025Reading = 1025 1025Reading
scoreboard players operation SS1 914RefineTime = 914Refine 914RefineTime
scoreboard players operation SS1 HCZMusic = Music HCZMusic
scoreboard players operation SS1 Maynard = Event Maynard
scoreboard players operation SS1 IntroP = Intro IntroP
scoreboard players operation SS1 106ChanceTime = SCPSpawnR 106ChanceTime
scoreboard players operation SS1 106ChaseTime = SCPSpawnR 106ChaseTime
scoreboard players operation SS1 106CoolDown = SCPSpawnR 106CoolDown
scoreboard players operation SS1 106SinkTime = SCPSpawnR 106SinkTime
scoreboard players operation SS1 106SpawnTime = SCPSpawnR 106SpawnTime
scoreboard players operation SS1 TeslaCoil = @e[tag=room2tesla_lcz] TeslaCoil
scoreboard players operation SS1 BDoorTime = @e[tag=BDoor] BDoorTime
scoreboard players operation SS1 Blink = @p Blink
scoreboard players operation SS1 Breach173Time = Intro Breach173Time
scoreboard players operation SS1 Stamina = @p Stamina
scoreboard players operation SS1 049SLSS1 = Event 049SL
scoreboard players operation SS1 StoreRoomTime = Event StoreRoomTime
scoreboard players operation SS1 049SLTime = Event 049SLTime

tag @a add savecooldown
schedule function scp:tick/player/items/spiral/save 40t

