function scp:spiral/death/marked

title @a times 100 100 20
title @a title {"text":"\uE000"}

execute as @a at @s run tp @e[tag=DeathMarker] ~ ~-1 ~ facing ^ ^10 ^

tag @a add tpdeathmarker

schedule function scp:spiral/death/die 50t
schedule function scp:spiral/death/message/oldman 150t

playsound scp:player.hurt1 master @a ~ ~ ~ 1 1 1
playsound scp:106.decay master @a ~ ~ ~ 1 1 1