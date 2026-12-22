execute if block ~1 ~ ~1 scp:sdoor[open=false,half=lower] run summon minecraft:marker ~1 ~ ~1 {NoGravity:1,Tags:["173door"]}
execute if block ~-1 ~ ~1 scp:sdoor[open=false,half=lower] run summon minecraft:marker ~-1 ~ ~1 {NoGravity:1,Tags:["173door"]}
execute if block ~ ~ ~1 scp:sdoor[open=false,half=lower] run summon minecraft:marker ~ ~ ~1 {NoGravity:1,Tags:["173door"]}
execute if block ~1 ~ ~-1 scp:sdoor[open=false,half=lower] run summon minecraft:marker ~1 ~ ~-1 {NoGravity:1,Tags:["173door"]}
execute if block ~-1 ~ ~-1 scp:sdoor[open=false,half=lower] run summon minecraft:marker ~-1 ~ ~-1 {NoGravity:1,Tags:["173door"]}
execute if block ~ ~ ~-1 scp:sdoor[open=false,half=lower] run summon minecraft:marker ~ ~ ~-1 {NoGravity:1,Tags:["173door"]}
execute if block ~1 ~ ~ scp:sdoor[open=false,half=lower] run summon minecraft:marker ~1 ~ ~ {NoGravity:1,Tags:["173door"]}
execute if block ~ ~ ~ scp:sdoor[open=false,half=lower] run summon minecraft:marker ~ ~ ~ {NoGravity:1,Tags:["173door"]}
execute if block ~-1 ~ ~ scp:sdoor[open=false,half=lower] run summon minecraft:marker ~-1 ~ ~ {NoGravity:1,Tags:["173door"]}

execute if block ~1 ~ ~1 scp:hdoor[open=false,half=lower] run summon minecraft:marker ~1 ~ ~1 {NoGravity:1,Tags:["173door"]}
execute if block ~-1 ~ ~1 scp:hdoor[open=false,half=lower] run summon minecraft:marker ~-1 ~ ~1 {NoGravity:1,Tags:["173door"]}
execute if block ~ ~ ~1 scp:hdoor[open=false,half=lower] run summon minecraft:marker ~ ~ ~1 {NoGravity:1,Tags:["173door"]}
execute if block ~1 ~ ~-1 scp:hdoor[open=false,half=lower] run summon minecraft:marker ~1 ~ ~-1 {NoGravity:1,Tags:["173door"]}
execute if block ~-1 ~ ~-1 scp:hdoor[open=false,half=lower] run summon minecraft:marker ~-1 ~ ~-1 {NoGravity:1,Tags:["173door"]}
execute if block ~ ~ ~-1 scp:hdoor[open=false,half=lower] run summon minecraft:marker ~ ~ ~-1 {NoGravity:1,Tags:["173door"]}
execute if block ~1 ~ ~ scp:hdoor[open=false,half=lower] run summon minecraft:marker ~1 ~ ~ {NoGravity:1,Tags:["173door"]}
execute if block ~ ~ ~ scp:hdoor[open=false,half=lower] run summon minecraft:marker ~ ~ ~ {NoGravity:1,Tags:["173door"]}
execute if block ~-1 ~ ~ scp:hdoor[open=false,half=lower] run summon minecraft:marker ~-1 ~ ~ {NoGravity:1,Tags:["173door"]}

execute as @e[tag=173door] at @s run function scp:scps/door/173/detect/door

kill @e[tag=173door]
