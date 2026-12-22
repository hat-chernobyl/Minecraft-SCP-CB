function scp:spiral/death/marked

title @a times 100 100 20
title @a title {"text":"\uE000"}

execute as @a at @s run tp @e[tag=DeathMarker] ~ ~-1 ~ facing ^ ^10 ^

tag @a add tpdeathmarker

schedule function scp:spiral/death/die 101t
schedule function scp:spiral/death/message/plague 201t

playsound scp:player.fall master @a ~ ~ ~ 1 1 1
playsound scp:horror.6 master @a ~ ~ ~ 1 1 1
playsound scp:049.kidnap master @a ~ ~ ~ 1 1 1