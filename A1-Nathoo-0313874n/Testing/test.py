# Test Document
userInputTest = False
fileTest = False
insertionTest = False
selectionTest = False
fileTest2 = False
userInputTest2 = False
fileTest3 = False

# Testing for all Integer based user inputs from NumberGenerator
while(userInputTest == True):
    userInput1 = False
    
    # User input to find the amount of numbers to generate
    numberAmount = (input("How many numbers would you like generated?: "))

    #Check to make sure the input is an integer. If not, sets up a loop until an integer is entered
    try:
        int(numberAmount) 
    except:
        print("Your answer must be an integer")
    
        # While numberAmount is not an int, keep asking for input until and int is entered
        while ((isinstance(numberAmount , int)) == False):
         
            try:       
                numberAmount = int(input("How many numbers would you like printed?: "))
        
            except:
                print("Your answer must be an integer")  

#Testing file opening and writing for NumberGenerator
while(fileTest == True):
    fileTest = False
    
    import random
    # Gets user input for the name of the file, error checking not necessary
    filename = input("What would you like to call the file where your numbers will be stored?: ")

    try:
        # Creates txt file. If file exists an error occurs
        f = open(filename, "x")
            
    except:
        # Overwrites txt file if it already exists
        f = open(filename, "w")
    
        #Loops based on the amount on numbers the user wants generated
        for x in range(int(numberAmount)):
        
            randomNumber = random.randint(int(0), int(100))
            f.write(str(randomNumber) + "\n");    

        f.close()
    
while(insertionTest == True):
    insertionTest = False

    a = [5, 8, 7, 3, 1, 9, 2, 4, 10, 6]

    # goes from 1 to the length of the array
    for x in range(1, len(a)):
        # from x to zero decrementing by 1
        for y in range(x, 0, -1):
            
            # if out of order, swap
            if (a[y] < a[y-1]):
                
                
                temp = a[y]
                a[y] = a[y-1]
                a[y-1] = temp
        
            else:
                break;
    
while(selectionTest == True):
    selectionTest = False
    
    a = [5, 8, 7, 3, 1, 9, 2, 4, 10, 6]
    
    for x in range(len(a)):
        # Current min
        minIndex = x
        
        for y in range(x+1, len(a)):
            
            
            # If number is small than current min, it becomes the new current min
            if a[y] < a[minIndex]:
                minIndex = y
        
        # Swaps the current index with the smallest number, which means that it is now in the correct place     
        temp = a[x]
        a[x] = a[minIndex]
        a[minIndex] = temp 

while(fileTest2 == True):
    fileTest2 = False
    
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

    
while(userInputTest2 == True):
    userInputTest2 = False

    sort = str(input("Enter 1 for selection sort, and 2 for insertion sort"))
    # Error checking to make sure the user enters either 1 or 2
    while ((sort != "1") and (sort != "2")):
        print("You must enter 1 or 2")
        sort = str(input("Enter 1 for selection sort, and 2 for insertion sort")) 


while(fileTest3 == True):
    fileTest3 = False
    
    newFileName = str(input("What is the name of the file you would like to create/overwrite with the sorted numbers?"))

    try:
        # Creates txt file. If file exists an error occurs, so will go to catch case
        f = open(newFileName, "x")
             
    except:
        # Overwrites txt file if it already exists
        f = open(newFileName, "w")
    
        