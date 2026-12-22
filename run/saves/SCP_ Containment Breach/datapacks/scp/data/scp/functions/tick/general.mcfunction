scoreboard players add Room GenerateTime 1
function scp:generate/runtime/main

#funny

#ZONES

#intro
execute if score Intro IntroP matches 1..100 run function scp:events/intro/breach/run

#lcz
execute if entity @p[x=60,y=-20,z=-185,dx=108,dy=63,dz=358] run function scp:tick/zone/lcz

#global
execute unless entity @p[tag=dead] run execute if entity @e[type=marker,tag=global] run function scp:tick/global

#checkpoints
execute positioned as @e[type=marker,tag=checkpoint1] run execute if entity @p[distance=..15] run function scp:room/checkpoint/run

#MENU
execute unless block 8 -61 25 stone run execute unless entity Dev run function scp:events/intro/menu/startup

#ui
scoreboard players operation Health UI = @p HP
scoreboard players operation Stamina UI = @p Stamina
scoreboard players operation Blink UI = @p Blink

#PLAYER
execute as @a at @s run function scp:tick/player/run

#No fun allowed
clear @a[gamemode=adventure] minecraft:item_frame
kill @e[type=item,nbt={Item:{id:"minecraft:item_frame"}}]
kill @e[type=item,nbt={Item:{id:"minecraft:warped_fungus_on_a_stick"}}]
kill @e[type=item,nbt={Item:{id:"minecraft:carrot_on_a_stick"}}]

#SCPS

#spawn

#049
execute as @e[type=scp:plague,tag=SCP049,tag=Active] at @s run function scp:scps/scp049/active

#173
execute as @e[type=scp:statue,tag=SCP173,tag=!Contained] at @s run execute if entity @p[distance=..40] run function scp:scps/scp173/run

#106
execute if entity @e[tag=106activated] run function scp:scps/scp106/run

#DOORS

execute as @e[tag=BDoor] at @s run execute if score @s BDoorTime matches 0..63 run function scp:door/blast/run

#MUSIC

execute if entity @p[tag=pandy] run function scp:scps/z/367/active

#stop
execute if score Zone InZone matches 0 run function scp:sfx/music/stop

#thedread
execute if score Zone InZone matches 1 run function scp:sfx/music/lcz/thedread/stop

#hcz
execute if score Zone InZone matches 2 run function scp:sfx/music/hcz/hcz/stop

#914chamber
execute if score Zone InZone matches 7 run function scp:sfx/music/lcz/room914/stop

#205
execute if score Zone InZone matches 8 run function scp:sfx/music/lcz/room205/stop

#012
execute if score Zone InZone matches 9 run function scp:sfx/music/lcz/room012/stop

#049sl
execute if score Zone InZone matches 10 run function scp:sfx/music/lcz/room2sl/stop

#939storage
execute if score Zone InZone matches 11 run function scp:sfx/music/lcz/room3storage/stop

#1123 event
execute if score Zone InZone matches 12 run function scp:sfx/music/lcz/room1123/stop

#106 chase
execute if score Zone InZone matches 16 run function scp:sfx/music/scp/chase106/stop

#intro
execute if score Zone InZone matches 30 run function scp:sfx/music/intro/stop