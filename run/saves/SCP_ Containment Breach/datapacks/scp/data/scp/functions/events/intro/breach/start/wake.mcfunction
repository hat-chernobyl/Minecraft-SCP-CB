tag @a add savecooldown
clear @a

scoreboard players set Zone InZone 0
stopsound @a
tag @a remove Blind
tag @a remove seen173
tp @a 0 29 -1 facing -1 28 -1
setblock 74 28 -24 air

playsound scp:general.flicker master @a ~ ~ ~ 1 1 1

scoreboard players set Zone InZone 30

scoreboard players set Intro IntroP 1
scoreboard players set Intro173 IntroP 0
scoreboard players set @e[tag=Escort] IntroP 0
scoreboard players set Intro IntroPTime 0
scoreboard players set Intro CellDeathTime 0

execute unless entity @e[tag=PropD2] run summon scp:dclassw -1 29 -29 {Invulnerable:1, PersistenceRequired:1, NoAI:1, Tags:["PropD2"]}
execute unless entity @e[tag=PropD3] run summon scp:dclass 1. 29 -29 {Invulnerable:1, PersistenceRequired:1, NoAI:1, Tags:["PropD3"]}
tp @e[tag=PropD2] -1 29 -29 facing -1 29 -30
tp @e[tag=PropD3] 1. 29 -29 facing 1. 29 -30

tp @e[tag=prop173] -4 29 -38 facing -5 29 -38

tp @e[tag=PropD1] 29 31 -4 facing 29 31 -1
tp @e[tag=PropGuard1] 29 31 -6 facing 29 31 -1
tp @e[tag=PropGuard2] 29 31 -2 facing 29 31 -1

tp @e[tag=Franklin] 17 25 -6 facing -3 25 -6

kill @e[type=scp:dclasswdead]
kill @e[type=scp:dclassdead]

tp @e[tag=Ulgrin] -7 29 -1 facing -6 29 -1

tp @e[tag=EscortCheck] -6 29 -1

tp @e[tag=Escort2] -6 29 -3 facing -4 29 -1

tag @e[tag=Escort2] add go

tag @e[tag=Ulgrin] remove convo

tag @e[tag=PropD1] remove go

tag @e[tag=Franklin] remove 173

tag @e[tag=PropGuard3] remove alert

setblock -4 28 1 minecraft:air

setblock 7 28 -15 minecraft:redstone_block

setblock 8 28 -24 air

setblock 0 24 -8 minecraft:redstone_block

execute as @e[tag=173ChamberBD] at @s run function scp:events/intro/breach/start/chamber173/resetdoor

tag @e[tag=SCP106] remove 106activated