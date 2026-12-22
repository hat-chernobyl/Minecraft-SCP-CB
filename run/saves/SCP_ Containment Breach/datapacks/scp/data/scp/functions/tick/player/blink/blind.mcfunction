scoreboard players set Blink BlinkTime 0
scoreboard players set @s Blink 8
title @s times 0 3 1
title @s title {"text":"\uE000"}
tag @s add Blink
schedule function scp:tick/player/blink/off 10t replace