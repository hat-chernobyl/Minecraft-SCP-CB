schedule clear scp:scps/spawn/run
scoreboard players set Room GenerateTime 0
#clearing the map to prepare for the generation
function scp:generate/runtime/clear/kill

#spawning in markers to track what rooms can spawn i guess
summon minecraft:marker 97 9 156 {Tags:["Base","RowMarker"]}
summon minecraft:marker 97 9 156 {Tags:["LCZRow2","RowMarker","Temp"]}
summon minecraft:marker 115 9 156 {Tags:["LCZRow3","RowMarker","Temp"]}
summon minecraft:marker 133 9 156 {Tags:["LCZRow4","RowMarker","Temp"]}
summon minecraft:marker 151 9 156 {Tags:["LCZRow5","RowMarker","Temp"]}
summon minecraft:marker 97 9 -168 {Tags:["LCZRow2Left","RowMarker","Temp"]}
summon minecraft:marker 115 9 -168 {Tags:["LCZRow3Left","RowMarker","Temp"]}
summon minecraft:marker 133 9 -168 {Tags:["LCZRow4Left","RowMarker","Temp"]}
summon minecraft:marker 151 9 -168 {Tags:["LCZRow5Left","RowMarker","Temp"]}

summon minecraft:marker 169 9 156 {Tags:["LCZCheckpoint","RowMarker","Temp"]}

#it detects the "Active" tag multiple times to prevent creating a mess of folders
# ^ this is simply for my own sanity. performance impact isn't real
#the tag is to prevent rooms from generating over each other

#beginning with lcz

#determining the first room to branch out of
execute store result score Room GenerateRoom run random value 1..2

tag @e[tag=Base] add Active
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 1 run function scp:generate/order/lcz/a/10/3hw
execute if entity @e[tag=Active] run execute if score Room GenerateRoom matches 2 run function scp:generate/order/lcz/a/10/4hw

#check for anything warrenting a reset
execute as @e[tag=LCZRow2] at @s run function scp:generate/rowchecks/lcz/2/3waysup