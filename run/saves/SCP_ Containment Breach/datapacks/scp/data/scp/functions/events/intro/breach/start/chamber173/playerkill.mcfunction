scoreboard players set Intro IntroP 99

execute as @p at @s run tp @s ~ ~ ~ ~180 ~
playsound scp:statue_attack master @a ~ ~ ~ 1 1 1
schedule function scp:events/intro/breach/start/die 5t