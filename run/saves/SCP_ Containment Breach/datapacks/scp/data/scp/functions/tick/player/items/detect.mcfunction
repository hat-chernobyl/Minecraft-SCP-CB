#non-werarables
execute store result score @p HaveBattery run clear @a scp:battery 0
execute as @p[scores={snavultuse=1..}] at @s run function scp:tick/player/items/use/snavult
execute as @p[scores={snavuse=1..}] at @s run function scp:tick/player/items/use/snav/battery

#execute as @p[scores={medkit=1..}] at @s run function scp:tick/player/items/use/medkit/normal/use
#execute as @p[scores={smallmedkit=1..}] at @s run function scp:tick/player/items/use/medkit/small/use

#scps
#execute as @p[scores={513use=1..}] at @s run function scp:tick/player/items/use/scp513
#execute as @p[scores={1025use=1..}] at @s run function scp:tick/player/items/use/scp1025

#on
execute if predicate scp:gasmask run function scp:tick/player/items/use/gasmask/on

execute if predicate scp:sgasmask run function scp:tick/player/items/use/gasmask/sgasmaskon

execute if predicate scp:gasmask1499 run function scp:tick/player/items/use/gasmask/rgasmaskon

#take off
execute unless predicate scp:gasmask run execute unless predicate scp:sgasmask run function scp:tick/player/items/use/gasmask/off

execute unless predicate scp:sgasmask run execute unless predicate scp:gasmask run function scp:tick/player/items/use/gasmask/sgasmaskoff

execute unless predicate scp:gasmask1499 run function scp:tick/player/items/use/gasmask/rgasmaskoff