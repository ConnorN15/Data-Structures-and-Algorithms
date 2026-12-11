######################### 
# Course: COMP 2113 FA01, 2026 
# Assignment 1
# Author: Connor Nathoo 
# Student ID: 0313874n 
# email address: 0313874n@acadiau.ca
# Date: 2026/09/21
# I certify that this code is my own. 
# I have not broken any rules concerning Academic Dishonesty. 
#########################

def insertionSort(a):
    
    comparisons = 0
    moves = 0
    
    # goes from 1 to the length of the array
    for x in range(1, len(a)):
        # from x to zero decrementing by 1
        for y in range(x, 0, -1):
            
            # if out of order, swap
            comparisons +=1
            if (a[y] < a[y-1]):
                moves +=1
                
                temp = a[y]
                a[y] = a[y-1]
                a[y-1] = temp
        
            else:
                break;
            
    print(str(comparisons) + " comparisons")
    print(str(moves) + " moves")
    
    return a

def selectionSort(a):
    
    comparisons = 0
    moves = 0
    
    for x in range(len(a)):
        # Current min
        minIndex = x
        
        for y in range(x+1, len(a)):
            
            
            # If number is small than current min, it becomes the new current min
            comparisons += 1
            if a[y] < a[minIndex]:
                minIndex = y
        
        # Swaps the current index with the smallest number, which means that it is now in the correct place
        
        # Only counts a move if x!=minIndex, since that means the number was already at the correct index and is not actually being moved
        #if (x == minIndex):
         #   moves +=1
        
        moves +=1
        temp = a[x]
        a[x] = a[minIndex]
        a[minIndex] = temp    
        
    print(str(comparisons) + " comparisons")
    print(str(moves) + " moves")
    
    return a

#########################

# Initialization
ogFileName = ""
newFileName = ""
sort = 0
array = []

ogFileName = input("What is the name of the file you would like to open? (ex: numbers.txt)")

try:
    f = open(ogFileName)
    
# If there is an error opening the file, it does not exist, so the user has to be asked again
except:
    print("That file does not exist, ensure you have the correct spelling and that you include the file extension")
    
    # Loops until opening the file doesn't cause an error, which means that the file exists
    check = False
    while (check == False):
        check = True
        try:
            ogFileName = input("What is the name of the file you would like to open?")
            f = open(ogFileName)
            
        except:
            check = False

line = int(f.readline())
while (line != ""):
    
    print(line)
    array.append(int(line))
    #Replaces newline characters with an empty space
    line = (f.readline()).replace("\n", "")

sort = str(input("Enter 1 for selection sort, and 2 for insertion sort"))
# Error checking to make sure the user enters either 1 or 2
while ((sort != "1") and (sort != "2")):
    print("You must enter 1 or 2")
    sort = str(input("Enter 1 for selection sort, and 2 for insertion sort")) 
    
if (sort == "1"):
    array = selectionSort(array)

else:
    array = insertionSort(array)

newFileName = str(input("What is the name of the file you would like to create/overwrite with the sorted numbers?"))

try:
    # Creates txt file. If file exists an error occurs, so will go to catch case
    f = open(newFileName, "x")
             
except:
    # Overwrites txt file if it already exists
    f = open(newFileName, "w")
    
#Loops based on the amount on numbers the user wants generated
for x in range(len(array)):
    # Writes to txt file, with a space between each number
    f.write(str(array[x]) + " ")   

f.close()
