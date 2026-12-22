scoreboard players add @s ChickTime 1
execute if entity @e[scores={ChickTime=1100}] run function scp173:scp1025/chick/msg
scoreboard players set @e[name=Bob] ChickTime 0