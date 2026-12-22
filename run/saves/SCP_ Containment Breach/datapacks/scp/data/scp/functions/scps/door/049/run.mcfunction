#kill....
execute as @e[tag=049door] at @s run execute if block ~ ~ ~ scp:sdoor[open=false] run kill @s
execute as @e[tag=049door] at @s run execute if block ~ ~ ~ scp:hdoor[open=false] run kill @s

#sdoor
execute if block ~1 ~ ~1 scp:sdoor[open=false,half=lower] run summon minecraft:marker ~1 ~ ~1 {NoGravity:1,Tags:["049door"]}
execute if block ~-1 ~ ~1 scp:sdoor[open=false,half=lower] run summon minecraft:marker ~-1 ~ ~1 {NoGravity:1,Tags:["049door"]}
execute if block ~ ~ ~1 scp:sdoor[open=false,half=lower] run summon minecraft:marker ~ ~ ~1 {NoGravity:1,Tags:["049door"]}
execute if block ~1 ~ ~-1 scp:sdoor[open=false,half=lower] run summon minecraft:marker ~1 ~ ~-1 {NoGravity:1,Tags:["049door"]}
execute if block ~-1 ~ ~-1 scp:sdoor[open=false,half=lower] run summon minecraft:marker ~-1 ~ ~-1 {NoGravity:1,Tags:["049door"]}
execute if block ~ ~ ~-1 scp:sdoor[open=false,half=lower] run summon minecraft:marker ~ ~ ~-1 {NoGravity:1,Tags:["049door"]}
execute if block ~1 ~ ~ scp:sdoor[open=false,half=lower] run summon minecraft:marker ~1 ~ ~ {NoGravity:1,Tags:["049door"]}
execute if block ~-1 ~ ~ scp:sdoor[open=false,half=lower] run summon minecraft:marker ~-1 ~ ~ {NoGravity:1,Tags:["049door"]}
execute if block ~ ~ ~ scp:sdoor[open=false,half=lower] run summon minecraft:marker ~ ~ ~ {NoGravity:1,Tags:["049door"]}

#hdoor

execute if block ~1 ~ ~1 scp:hdoor[open=false,half=lower] run summon minecraft:marker ~1 ~ ~1 {NoGravity:1,Tags:["049door"]}
execute if block ~-1 ~ ~1 scp:hdoor[open=false,half=lower] run summon minecraft:marker ~-1 ~ ~1 {NoGravity:1,Tags:["049door"]}
execute if block ~ ~ ~1 scp:hdoor[open=false,half=lower] run summon minecraft:marker ~ ~ ~1 {NoGravity:1,Tags:["049door"]}
execute if block ~1 ~ ~-1 scp:hdoor[open=false,half=lower] run summon minecraft:marker ~1 ~ ~-1 {NoGravity:1,Tags:["049door"]}
execute if block ~-1 ~ ~-1 scp:hdoor[open=false,half=lower] run summon minecraft:marker ~-1 ~ ~-1 {NoGravity:1,Tags:["049door"]}
execute if block ~ ~ ~-1 scp:hdoor[open=false,half=lower] run summon minecraft:marker ~ ~ ~-1 {NoGravity:1,Tags:["049door"]}
execute if block ~1 ~ ~ scp:hdoor[open=false,half=lower] run summon minecraft:marker ~1 ~ ~ {NoGravity:1,Tags:["049door"]}
execute if block ~-1 ~ ~ scp:hdoor[open=false,half=lower] run summon minecraft:marker ~-1 ~ ~ {NoGravity:1,Tags:["049door"]}
execute if block ~ ~ ~ scp:hdoor[open=false,half=lower] run summon minecraft:marker ~ ~ ~ {NoGravity:1,Tags:["049door"]}

#detect door
execute as @e[tag=049door] at @s run function scp:scps/door/049/detect/as