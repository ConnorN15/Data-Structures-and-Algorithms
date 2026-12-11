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

import random

rangeMax = 0
rangeMin = 0
numberAmount = 0

filename = ""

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


# User inputs to smallest number in the range to generate
rangeMin = input("What is the smallest random number you would like included?: ")

#Check to make sure the input is an integer. If not, sets up a loop until an integer is entered
try:
    int(rangeMin) 
except:
    print("Your answer must be an integer")
    
    # While numberAmount is not an int, keep asking for input until correct
    while ((isinstance(rangeMin , int)) == False):
         
        try:       
            rangeMin = int(input("What is the smallest random number you would like included?: "))
        
        except:
            print("Your answer must be an integer")  

# User input to find the largest number in the range to generate
rangeMax = input("What is the largest random number you would like included?: ")

#Check to make sure the input is an integer. If not, sets up a loop until an integer is entered
try:
    int(rangeMax) 
except:
    print("Your answer must be an integer")
    
    # While numberAmount is not an int, keep asking for input until correct
    while ((isinstance(rangeMax , int)) == False):
         
        try:       
            rangeMax = int(input("What is the largest random number you would like included?: "))
        
        except:
            print("Your answer must be an integer")  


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
        
    randomNumber = random.randint(int(rangeMin), int(rangeMax))
    f.write(str(randomNumber) + "\n");    

f.close()

