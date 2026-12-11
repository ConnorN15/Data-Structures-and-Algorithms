######################### 
# Course: COMP 2113 FA01, 2026 
# Assignment 2
# Author: Connor Nathoo 
# Student ID: 0313874n 
# email address: 0313874n@acadiau.ca
# Date: 2026/09/28
# I certify that this code is my own. 
# I have not broken any rules concerning Academic Dishonesty. 
#########################

import numpy as np

class PriorityQueue:

    
    def __init__(self):
        
        # Creates empty numpy array of size 5, 
        self.queue = np.empty(5, dtype=object)

        # Total number of items in the queue
        self.size = 0

    # Resizes the numpy array by doubling it
    def resize(self):
        # Doubles the size of the bacing numpy array
        tempQueue = np.empty(self.size * 2 + 1, dtype = object)

        # Copies the entries from the first array into the new array
        for x in range(self.size):
            tempQueue[x] = self.queue[x]
        
        # Sets queue equal to the temp queue
        self.queue = tempQueue

        # Tells user when the array size is increased
        print("Backing array size doubled")

    # Adds item
    def add(self, item, priority):
        
        # Doubles size if backing array is full
        if self.size >= len(self.queue):
            self.resize()
        
        # Finds where the new item needs to go
        position = 0
        while ((position < self.size) and (self.queue[position][1] <= priority)):
            position += 1

        # Shifts the items to the right to make room
        for i in range(self.size, position, -1):
            self.queue[i] = self.queue[i - 1]

        # Stores the item and its priority level
        self.queue[position] = (item, priority)

        # Adds 1 to the size to compensate for the new item
        self.size += 1

    # Removes item
    def remove(self, item):
        
        # Searches for the item
        position = -1
        for i in range(self.size):
            if self.queue[i][0] == item:
                position = i
                break

        # If the item isn;t found, return none
        if position == -1:
            return None

        # Shifts everything after the item to the left
        for i in range(position, self.size - 1):
            self.queue[i] = self.queue[i + 1]

        # Clear the unused position
        self.queue[self.size - 1] = None
        
        # Takes 1 away from the size to compensate for the new item
        self.size -= 1

        # Returns item position
        return i
    def push(self, item):
        
        # Push onto the end
        self.add(item, 0)
    def pop(self):
        
        # If the queue is empty, return none
        if self.size == 0:
            return None

        # Gets the last item
        item = self.queue[self.size - 1][0]

        # Remove it from the queue
        self.queue[self.size - 1] = None
        self.size -= 1

        return item

# Initializing new priority queue
q = PriorityQueue()

# Adding items to queue, in the form (item, priority)
# Also testing Add
q.add("Priority 5 item", 5)
print("Added Priority 5 item")
q.add("Priority 1 item", 1)
print("Added Priority 1 item")
q.add("Priority 4 item", 4)
print("Added Priority 4 item")
q.add("Priority 10 item (Lowest)", 10)
print("Added Priority 10 item")
q.add("Priority 3 item", 3)
print("Added Priority 3 item")
q.add("Priority 8 item", 8)
print("Added Priority 8 item")
q.add("Priority 2 item", 2)
print("Added Priority 2 item")
q.add("Priority 6 item", 6)
print("Added Priority 6 item")
q.add("Priority 7 item", 7)
print("Added Priority 7 item")
q.add("Priority 0 item (Highest)", 0)
print("Added Priority 0 item")
q.add("Priority 9 item", 9)
print("Added Priority 9 item")

# Printing out queue
# Also testing pop and correct order
print()
print("Pop Test")
while q.size > 0:
    print(q.pop())
    
print()
    
# Adding more items for next test
q.add("Priority 5 item", 5)
print("Added Priority 5 item")
q.add("Priority 1 item", 1)
print("Added Priority 1 item")
q.add("Priority 4 item", 4)
print("Added Priority 4 item")
q.add("Priority 10 item (Lowest)", 10)
print("Added Priority 10 item")
q.add("Priority 3 item", 3)
print("Added Priority 3 item")
q.add("Priority 8 item", 8)
print("Added Priority 8 item")
q.add("Priority 2 item", 2)
print("Added Priority 2 item")
q.add("Priority 6 item", 6)
print("Added Priority 6 item")
q.add("Priority 7 item", 7)
print("Added Priority 7 item")
q.add("Priority 0 item (Highest)", 0)
print("Added Priority 0 item")
q.add("Priority 9 item", 9)
print("Added Priority 9 item")

# Testing remove
q.remove("Priority 1 item")
q.remove("Priority 4 item")
q.remove("Priority 8 item")

print()
print("Remove Test")
while q.size > 0:
    print(q.pop())









