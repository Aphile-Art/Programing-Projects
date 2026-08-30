def MaximumHours(hours_list):
    return max(hours_list)
def MinimunHours(hours_list):
    return min(hours_list)

module=1
count=1
total_hours=0
hours_list= []
modules_lists= []

while module != "0":
    module=str(input(f"{count}. Énter the name of the  module: "))
    
    if module != "0":
        modules_lists.append(module)
        count += 1
print()

for i in modules_lists:
    hours=int(input(f"Énter hours studied {i}: "))
    total_hours += hours
    hours_list.append(hours)
    
    if hours == MaximumHours(hours_list):
        most_studied_module= i
        
    if hours == MinimunHours(hours_list):
        least_studied_module = i
    else:
        pass
print()

print("Total Hours: ", total_hours)
print("Most Sudied Module: ", most_studied_module)
print("Least studied Module: ", least_studied_module)



    

    
    