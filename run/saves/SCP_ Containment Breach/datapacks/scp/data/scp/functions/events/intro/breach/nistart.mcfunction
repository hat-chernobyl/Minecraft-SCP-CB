tag @a add savecooldown
clear @a

setblock 74 28 -24 air
scoreboard players set Intro IntroP 99
tag @a remove Blind
playsound scp:173.vent master @a ~ ~ ~ 1 1 1
playsound scp:general.flicker master @a ~ ~ ~ 1 1 1
playsound scp:statue_attack master @a ~ ~ ~ 1 1 1
playsound scp:general.lights master @a ~ ~ ~ 1 1 1
tag @e[tag=IntroOffice] add breach173

tp @a 76 29 -30 facing 73 29 -27
tp @e[tag=SaveHold] 76 129 -30 facing -631 29 677

scoreboard players set Intro173 IntroP 0
scoreboard players set Intro Breach173Time 0
scoreboard players set Intro BreachAlarm -1

tp @e[tag=173PropB] 71 25 -6 facing 79 25 -6
tp @e[tag=UlgrinB] 77 25 -6 facing 79 25 -6
tp @e[tag=FranklinB] 81 25 -6 facing 79 25 -6

kill @e[type=scp:dclasswdead]
kill @e[type=scp:dclassdead]
summon scp:dclasswdead 68.479 29 -36.708 {Invulnerable:1, PersistenceRequired:1, NoAI:1}
summon scp:dclassdead 71. 29 -34.5 {Invulnerable:1, PersistenceRequired:1, NoAI:1}

schedule clear scp:scps/spawn/run
tag @e[tag=SCP106] remove 106activated

setblock 88 24 -8 minecraft:redstone_block

tag @e[tag=IntroOffice] remove introend

schedule function scp:events/intro/breach/dooropen 20t
