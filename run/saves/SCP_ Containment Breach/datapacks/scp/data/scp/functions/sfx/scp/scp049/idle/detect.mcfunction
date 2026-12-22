scoreboard players add SFX 049Idle 1
execute if entity @p[distance=..16,tag=!049idle] run function scp:sfx/scp/scp049/idle/run
execute if score SFX 049Idle matches 550.. run tag @p remove 049idle

execute if entity @p[distance=36..] run function scp:sfx/scp/scp049/idle/stop