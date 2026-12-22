tag @a add keycard

execute if entity @p[nbt={SelectedItem:{id:"scp:keycard1"}}] run function scp:door/keycard/levels/deny
execute if entity @p[nbt={SelectedItem:{id:"scp:keycard2"}}] run function scp:door/keycard/levels/deny
execute if entity @p[nbt={SelectedItem:{id:"scp:keycard3"}}] run function scp:door/keycard/levels/accept
execute if entity @p[nbt={SelectedItem:{id:"scp:keycard4"}}] run function scp:door/keycard/levels/accept
execute if entity @p[nbt={SelectedItem:{id:"scp:keycard5"}}] run function scp:door/keycard/levels/accept

execute if entity @p[tag=keyaccept] run function scp:door/checkpoints/lcz/off/open
execute if entity @p[tag=keydeny] run function scp:door/checkpoints/lcz/off/deny

execute if entity @p[tag=!holdkeycard] run function scp:door/keycard/levels/none