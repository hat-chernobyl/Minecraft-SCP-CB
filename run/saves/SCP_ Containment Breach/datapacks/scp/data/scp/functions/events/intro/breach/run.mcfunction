execute if score Intro IntroP matches 1..98 run function scp:events/intro/breach/start/run

execute if score Intro IntroP matches 99.. run function scp:events/intro/breach/alarm

execute if score Intro173 IntroP matches 100 run function scp:events/intro/breach/173/run