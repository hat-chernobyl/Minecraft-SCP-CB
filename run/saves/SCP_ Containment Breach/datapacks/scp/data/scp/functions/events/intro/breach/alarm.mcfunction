execute positioned as @e[tag=IntroOffice,tag=!introend] run execute if entity @p[dx=16,dz=20,dy=10] run scoreboard players set Intro173 IntroP 100

scoreboard players add Intro BreachAlarm 1

execute if score Intro BreachAlarm matches 0 run function scp:events/intro/breach/ambience/alarm/1

execute if score Intro BreachAlarm matches 124 run function scp:events/intro/breach/ambience/alarm/2

execute if score Intro BreachAlarm matches 231 run function scp:events/intro/breach/ambience/alarm/3

execute if score Intro BreachAlarm matches 380 run function scp:events/intro/breach/ambience/alarm/4

execute if score Intro BreachAlarm matches 570 run function scp:events/intro/breach/ambience/alarm/5

execute if score Intro BreachAlarm matches 693 run function scp:events/intro/breach/ambience/alarm/6

execute if score Intro BreachAlarm matches 849 run function scp:events/intro/breach/ambience/alarm/7

execute if score Intro BreachAlarm matches 979 run function scp:events/intro/breach/ambience/alarm/8

execute if score Intro BreachAlarm matches 1068 run function scp:events/intro/breach/ambience/alarm/9

execute if score Intro BreachAlarm matches 1139 run function scp:events/intro/breach/ambience/alarm/10

execute if score Intro BreachAlarm matches 1278 run function scp:events/intro/breach/ambience/alarm/11