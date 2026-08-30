import random

chances=4
random_number=random.randint(1,10)

while chances>=0:
    guess=int(input(f"Guess a Number,You have {chances+1} chances: "))
    
    if random_number == guess:
        print("Horayy, Çorrect guess!")
        break
    else:
        print("Incorrect guess")
        
    chances -= 1
    print()
    
    if chances < 0:
        print("Oups you lose!")