tag @s remove open
tag @s add closed

fill ~-2 ~ ~ ~-2 ~2 ~ scp:bdoor_sl[facing=south]
fill ~2 ~ ~ ~2 ~2 ~ scp:bdoor_sr[facing=south]

setblock ~-1 ~2 ~ scp:bdoor_tl[facing=south]
setblock ~ ~2 ~ scp:bdoor_tm[facing=south]
setblock ~1 ~2 ~ scp:bdoor_tr[facing=south]

setblock ~-1 ~1 ~ scp:bdoor_ml[facing=south]
setblock ~ ~1 ~ scp:bdoor_mm[facing=south]
setblock ~1 ~1 ~ scp:bdoor_mr[facing=south]

setblock ~-1 ~ ~ scp:bdoor_bl[facing=south]
setblock ~ ~ ~ scp:bdoor_bm[facing=south]
setblock ~1 ~ ~ scp:bdoor_br[facing=south]