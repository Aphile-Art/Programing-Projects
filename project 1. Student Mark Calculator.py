def Average(total, count):
    average = round((total / count),0)
    return average

def HighestMark(mark_list):
    highest_mark =  max(mark_list)
    return highest_mark
    
subject = 0
count = 0
subject_list = ""
mark_list = ""

while subject != "-1" :
    subject = str(input("Énter the subject(-1 to stop): "))
    
    if subject != "-1":
        subject_list.append(subject)
        count += 1

for i in subject_list:
    mark = int(input(f"Enter your mark for {i}: "))
    mark_list.append(mark)

if count == 0:
    print("No subject entered")
else:
    total = sum(mark_list)
    average = Average(total, count)
    highest_mark = HighestMark(mark_list)

    if average < 50:
        results = "Fail"
    
    else:
        results = "Pass"

    print("Average: ", average) 
    print("Results: ", results)
    print("Highest Mark: ", highest_mark)
                     
    

        

        
    
        
    
