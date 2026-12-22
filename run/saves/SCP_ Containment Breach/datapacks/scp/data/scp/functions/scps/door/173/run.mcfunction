execute if block ~1 ~ ~1 scp:sdoor[open=false,half=lower] run tag @s add found
execute if block ~-1 ~ ~1 scp:sdoor[open=false,half=lower] run tag @s add found
execute if block ~ ~ ~1 scp:sdoor[open=false,half=lower] run tag @s add found
execute if block ~1 ~ ~-1 scp:sdoor[open=false,half=lower] run tag @s add found
execute if block ~-1 ~ ~-1 scp:sdoor[open=false,half=lower] run tag @s add found
execute if block ~ ~ ~-1 scp:sdoor[open=false,half=lower] run tag @s add found
execute if block ~1 ~ ~ scp:sdoor[open=false,half=lower] run tag @s add found
execute if block ~ ~ ~ scp:sdoor[open=false,half=lower] run tag @s add found
execute if block ~-1 ~ ~ scp:sdoor[open=false,half=lower] run tag @s add found

execute if block ~1 ~ ~1 scp:hdoor[open=false,half=lower] run tag @s add found
execute if block ~-1 ~ ~1 scp:hdoor[open=false,half=lower] run tag @s add found
execute if block ~ ~ ~1 scp:hdoor[open=false,half=lower] run tag @s add found
execute if block ~1 ~ ~-1 scp:hdoor[open=false,half=lower] run tag @s add found
execute if block ~-1 ~ ~-1 scp:hdoor[open=false,half=lower] run tag @s add found
execute if block ~ ~ ~-1 scp:hdoor[open=false,half=lower] run tag @s add found
execute if block ~1 ~ ~ scp:hdoor[open=false,half=lower] run tag @s add found
execute if block ~ ~ ~ scp:hdoor[open=false,half=lower] run tag @s add found
execute if block ~-1 ~ ~ scp:hdoor[open=false,half=lower] run tag @s add found

execute as @e[tag=found] at @s run function scp:scps/door/173/detect/button

tag @s remove found

#execute if entity @e[name=Bob,scores={NTFSee173=0}] run function scp173:scp173/notseenntf