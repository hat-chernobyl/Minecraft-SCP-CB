tag @a add savecooldown
place template scp:menu/main 5 -59 3

clear @a

tag @a remove dead
title @a times 0 1 3
title @a title {"text":"\uE000"}

stopsound @a
playsound scp:horror.load master @a ~ ~ ~ 1 1 1

tp @a 8 -59 8 facing 8 -59 5

schedule clear scp:scps/spawn/run
tag @e[tag=SCP106] remove 106activated

scoreboard players set Zone InZone 0