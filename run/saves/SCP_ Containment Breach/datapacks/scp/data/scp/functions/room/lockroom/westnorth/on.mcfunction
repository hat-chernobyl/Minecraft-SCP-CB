execute if score @s LockTime matches 1 run function scp:room/lockroom/westnorth/open

execute if score @s LockTime matches 81 run playsound scp:general.locker master @a ~ ~ ~ 1 1 1

execute if score @s LockTime matches 141.. run function scp:room/lockroom/westnorth/close

scoreboard players add @s LockTime 1