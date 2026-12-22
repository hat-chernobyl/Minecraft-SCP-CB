execute if score Difficulty Difficulty matches 1 run execute store result score 173Door 173DoorOpen run random value 1..50
execute if score Difficulty Difficulty matches 2 run execute store result score 173Door 173DoorOpen run random value 1..35
execute if score Difficulty Difficulty matches 3 run execute store result score 173Door 173DoorOpen run random value 1..20
execute if score 173Door 173DoorOpen matches 3 run function scp:scps/door/173/detect/type
scoreboard players set 173Door 173DoorOpen 2
tag @s add door