######################### 
# Course: COMP 2113 FA01, 2026 
# Assignment 4
# Author: Connor Nathoo 
# Student ID: 0313874n 
# email address: 0313874n@acadiau.ca
# Date: 2026/10/21
# I certify that this code is my own. 
# I have not broken any rules concerning Academic Dishonesty. 
#########################

class MinHeap:

    def readFromFile(filename, heap):
        
        try:
            with open(filename, "r") as input_file:
                for line in input_file:
                    numbers = line.split()
                    for number in numbers:
                        heap.append(int(number))
                        
        except FileNotFoundError:
            print("File not found")

    def heapify(heap):
        
        for i in range(len(heap) // 2 - 1, -1, -1):
            MinHeap.pushDown(i, heap)

    def getRoot(heap):
        
        return heap[0]

    def removeRoot(heap):

        root = heap[0]
        last = heap.pop()

        if len(heap) > 0:
            heap[0] = last
            MinHeap.pushDown(0, heap)

        return root

    def pushDown(index, heap):
        
        size = len(heap)

        while True:
            
            small = index
            left = 2 * index + 1
            right = 2 * index + 2

            if (left < size and heap[left] < heap[small]):
                small = left

            if (right < size and heap[right] < heap[small]):
                small = right

            if (small == index):
                break
            
            temp = heap[index]
            heap[index]  = heap[small]
            heap[small] = temp
            
            index = small

    def bubbleUp(heap, index):
        while index > 0:
            parent = (index - 1) // 2

            if heap[index] >= heap[parent]:
                break

            temp = heap[index]
            heap [index] = heap[parent]
            heap [parent] = temp
            
            index = parent

    def newValue(heap, value):
        
        heap.append(value)
        MinHeap.bubbleUp(heap, len(heap) - 1)

    def printHeap(heap):
        
        print(heap)


if __name__ == "__main__":
    heap = []

    MinHeap.readFromFile("numbers.txt", heap)

    
    MinHeap.heapify(heap)

    print("Heap printing test")
    MinHeap.printHeap(heap)
    
    print("Finding root test")
    print(MinHeap.getRoot(heap))

    print("Adding number test")
    MinHeap.newValue(heap, 42)
    MinHeap.printHeap(heap)

    print("Remove root test")
    print(MinHeap.removeRoot(heap))
    MinHeap.printHeap(heap)
