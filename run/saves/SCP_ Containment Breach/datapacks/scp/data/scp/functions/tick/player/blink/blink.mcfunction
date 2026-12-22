scoreboard players set @a blink 0

scoreboard players set @p Blink 8
title @p times 4 6 5
title @p title {"text":"\uE000"}
tag @p add Blink
schedule function scp:tick/player/blink/off 10t