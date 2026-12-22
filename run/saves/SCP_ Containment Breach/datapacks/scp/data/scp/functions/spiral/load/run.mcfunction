tag @a remove dead

#KILL EVEYRTHING
#tp @e[x=54,y=9,z=-185,dx=315,dy=48,dz=274,type=!minecraft:item_frame,type=!minecraft:player,tag=!SaveHold] 100000 -10000 100000
execute positioned as @e[tag=saveslotmarker,tag=room3storage_1] run execute unless entity @e[tag=thisentityexiststoprotectsomething,distance=..5] run execute positioned ~1 ~-1 ~ run kill @e[dx=46,dy=18,dz=65,tag=!SaveHold,tag=!DeathMarker,type=!minecraft:player]
kill @e[x=54,y=8,z=-185,dx=315,dy=48,dz=385,tag=!SaveHold,tag=!DeathMarker,type=!minecraft:player]
kill @e[x=19,y=-60,z=21,dx=7,dy=3,dz=7,tag=!SaveHold,tag=!DeathMarker,type=!minecraft:player]

#return inventory
execute as @e[tag=inv_store] at @s run function scp:spiral/load/slot/startreturn

#activate structure blocks
execute as @e[tag=saveslotmarker] at @s run setblock ~-1 ~1 ~ redstone_block
execute as @e[tag=saveslotmarker] at @s run setblock ~-1 ~1 ~ air

#reset doors and buttons because fuck you minecraft
fill 54 9 -185 222 43 173 scp:sbutton[facing=north,powered=false] replace scp:sbutton[facing=north,powered=true]
fill 54 9 -185 222 43 173 scp:sbutton[facing=west,powered=false] replace scp:sbutton[facing=west,powered=true]
fill 54 9 -185 222 43 173 scp:sbutton[facing=south,powered=false] replace scp:sbutton[facing=south,powered=true]
fill 54 9 -185 222 43 173 scp:sbutton[facing=east,powered=false] replace scp:sbutton[facing=east,powered=true]

fill 54 9 -185 222 43 173 scp:kbutton[facing=north,powered=false] replace scp:kbutton[facing=north,powered=true]
fill 54 9 -185 222 43 173 scp:kbutton[facing=west,powered=false] replace scp:kbutton[facing=west,powered=true]
fill 54 9 -185 222 43 173 scp:kbutton[facing=south,powered=false] replace scp:kbutton[facing=south,powered=true]
fill 54 9 -185 222 43 173 scp:kbutton[facing=east,powered=false] replace scp:kbutton[facing=east,powered=true]

#player stuff
execute as @e[tag=SaveHold] at @s run tp @a ~ ~-99.5 ~ facing ^ ^ ^1000
playsound scp:horror.load master @a ~ ~ ~ 1 1 1
title @a times 0 1 3
title @a title {"text":"\uE000"}

#save scores
scoreboard players operation Music LCZMusic = SS1 LCZMusic
scoreboard players operation Decon DeconTime = SS1 DeconTime
scoreboard players operation SFX 049Idle = SS1 049Idle
scoreboard players operation Difficulty Difficulty = SS1 Difficulty
scoreboard players operation @p HP = SS1 HP
scoreboard players operation @e[tag=lockroom] LockTime = SS1 LockTime
scoreboard players operation Intro BreachTime = SS1 BreachTime
scoreboard players operation Intro BreachAlarm = SS1 BreachAlarm
scoreboard players operation 1025 1025Reading = SS1 1025Reading
scoreboard players operation 914Refine 914RefineTime = SS1 914RefineTime
scoreboard players operation Music HCZMusic = SS1 HCZMusic
scoreboard players operation Event Maynard = SS1 Maynard
scoreboard players operation Intro IntroP = SS1 IntroP
scoreboard players operation SCPSpawnR 106ChanceTime = SS1 106ChanceTime
scoreboard players operation SCPSpawnR 106ChaseTime = SS1 106ChaseTime
scoreboard players operation SCPSpawnR 106CoolDown = SS1 106CoolDown
scoreboard players operation SCPSpawnR 106SinkTime = SS1 106SinkTime
scoreboard players operation SCPSpawnR 106SpawnTime = SS1 106SpawnTime
scoreboard players operation @e[tag=room2tesla_lcz] TeslaCoil = SS1 TeslaCoil
scoreboard players operation @e[tag=BDoor] BDoorTime = SS1 BDoorTime
scoreboard players operation @p Blink = SS1 Blink
scoreboard players operation Intro Breach173Time = SS1 Breach173Time
scoreboard players operation @p Stamina = SS1 Stamina
scoreboard players operation Event 049SL = SS1 049SL
scoreboard players operation Event StoreRoomTime = SS1 StoreRoomTime
scoreboard players operation Event 049SLTime = SS1 049SLTime

tag @a remove savecooldown
execute unless entity @e[tag=IntroOffice] run function scp:spiral/load/na