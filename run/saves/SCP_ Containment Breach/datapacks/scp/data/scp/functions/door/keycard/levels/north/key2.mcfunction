tag @a add keycard

execute if entity @p[nbt={SelectedItem:{id:"scp:keycard1"}}] run function scp:door/keycard/levels/deny
execute if entity @p[nbt={SelectedItem:{id:"scp:keycard2"}}] run function scp:door/keycard/levels/accept
execute if entity @p[nbt={SelectedItem:{id:"scp:keycard3"}}] run function scp:door/keycard/levels/accept
execute if entity @p[nbt={SelectedItem:{id:"scp:keycard4"}}] run function scp:door/keycard/levels/accept
execute if entity @p[nbt={SelectedItem:{id:"scp:keycard5"}}] run function scp:door/keycard/levels/accept

execute if entity @p[tag=keyaccept] run execute positioned ~ ~-1 ~ run function scp:door/keycard/accept/north
execute if entity @p[tag=keydeny] run function scp:door/keycard/deny/1

execute if entity @p[tag=!holdkeycard] run function scp:door/keycard/levels/none

schedule function scp:door/keycard/levels/removetag 35t replace