kill @e[type=marker,tag=inv_store]
summon marker -7 -60 23 {Tags:["inv_store","inv_new"]}
data modify entity @e[tag=inv_new,limit=1] data.Inventory set from entity @p Inventory