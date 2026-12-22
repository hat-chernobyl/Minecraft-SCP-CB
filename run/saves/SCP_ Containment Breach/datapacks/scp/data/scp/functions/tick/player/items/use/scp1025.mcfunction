scoreboard players set @s 1025use 0
execute store result score @s 1025Reading run random value 1..6

execute if score @s 1025Reading matches 1 run function scp:scps/scp1025/appendicitis
execute if score @s 1025Reading matches 2 run function scp:scps/scp1025/asthma
execute if score @s 1025Reading matches 3 run function scp:scps/scp1025/cardiacarrest
execute if score @s 1025Reading matches 4 run function scp:scps/scp1025/chickenpox
execute if score @s 1025Reading matches 5 run function scp:scps/scp1025/commoncold
execute if score @s 1025Reading matches 6 run function scp:scps/scp1025/lungcancer