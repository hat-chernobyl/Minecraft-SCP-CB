execute if entity @s[tag=!immobile] run function scp:scps/scp173/look/mobilize
tag @s remove immobile
execute as @s at @s facing entity @p[tag=!Blink] feet positioned ~ ~1.63 ~ positioned ^ ^ ^0.75 run function scp:scps/scp173/look/detect

function scp:scps/door/173/run