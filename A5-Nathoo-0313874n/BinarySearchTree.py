class Node:
    
    def __init__(self, value):
        # Left Child
        self.left = None
        # Right Child
        self.right = None
        # Parent
        self.parent = None
        # Data
        self.value = value
        
    def size(self):
        # Gets left side size if the left child exists
        if self.left is None:
            leftSize = 0
        else:
            leftSize = self.left.size()

        # Gets right side size if the right child exists
        if self.right is None:
            rightSize = 0
        else:
            rightSize = self.right.size()
            
        return leftSize + 1 + rightSize
    
    def depth(self, root):
        
        count = 0
        current = self
        # Goes up until the root is found
        while (current != root):
            current = current.parent
            count += 1
        # Returns the total depth
        return count
       
class BST:
    
    def __init__(self):
        # Creates new binary tree
        self.root = None
    
    def insertValue(self,value):
        
        # if the tree is empty, make the inserted value the root
        if (self.root == None):
            self.root = Node(value)
            return True
        
        current = self.root
        
        while (True):
            
            if (value < current.value):
                if (current.left == None):
                    current.left = Node(value)
                    current.left.parent = current
                    return True
                else:
                    current = current.left
            else:
                if (current.right == None):
                    current.right = Node(value)
                    current.right.parent = current
                    return True
                else:
                    current = current.right
    
    
    def size(self):
        # Returns 0 if the tree is empty
        if self.root is None:
            return 0
        # Calculates the size starting from root
        return self.root.size()
    
    def depthTraverse(self, order):
        # Returns empty array if the tree is empty
        if (self.root == None):
            return[]
            
        a = []    
        
        def traverse(node):
            
            # Stops when there is no node
            if (node == None):
                return

            # Preorder
            if order == 1:
                a.append(node.value)

            # Traverses left
            traverse(node.left)

            # Inorder
            if order == 2:
                a.append(node.value)

            # Traverses right
            traverse(node.right)

            # Postorder
            if order == 3:
                a.append(node.value)

        traverse(self.root)

        return a

    def breadthTraverse(self):
        # Returns empty array if ythe tree is empty
        if (self.root == None):
            return[]
            
        array = []
        queue = [self.root]
        
        while (len(queue) > 0):
            # Pops the first value from the queue into current
            current = queue.pop(0)
            # Adds the data from current into the array
            array.append(current.value)
            
            # Adds the left child to the queue if it exists
            if (current.left != None):
                queue.append(current.left)
                
            # Adds the right child to the queue if it exists
            if (current.right != None):
                queue.append(current.right)
            
        return array

            
    
def main():
        
    # User chooses input method
    userinput = int(input("Enter 1 to take input from a file, or 2 to enter manually"))
        
    # Error checking to make sure either 1 or 2 is chosen, loops until one of them is chosen
    while (userinput != 1 and userinput !=2):
        print("Invalid number")
        print("Enter 1 to take input from a file, or 2 to enter manually")
            
    # if user chooses file input
    if (userinput == 1):
            
        # Finding the name of the file to open
        name = input("What is the name of the file you would like to open?")
            
        # Error checking to make sure valid file name is chosen
        while (True):
                
            # Tries to open file, if the file doesn't exist then gives an error
            try:
                f = open(name)
                # Break won't execute unless the file is opened succesfully
                break
                
            except:
                print("File not found, try again")
                name = input("What is the name of the file you would like to open?")
                
           
           
        # Initializing array 
        a = []
        data = f.readline()
        while (data != ""):
                
            a.append(int(data))
            data = f.readline()
        
    # Otherwise default to manual input    
    else:
            
        count = 1
            
        print("Enter values when prompted, enter 'x' to exit")
        
        # Initializing array
        a =[]    
        
        # Loops until x is input (sentinel value)
        while (userinput != "x"):
            # Gets number from the user
            userinput = input("Enter number " + str(count) + ":")
            # Count incremented up by 1
            count += 1
            # Catches sentinel value before error checking
            if (userinput.lower() == "x"):
                break
                
            # Error checking to make sure the user enters an int
            
                
            try:
                # Tries to parse itn from user input
                userinput = int(userinput)
                
            except:
                # Loops until the user enters a valid int, could not do this before bc needed to catch x
                while (userinput != int):
                    print("Please enter a valid integer")
                    userinput = int(input("Enter number " + count + ":"))
                
                
                    
            a.append(userinput)
                
    # new tree
    tree = BST()
    
    # Adds data from array into tree
    for x in range (len(a)):
        tree.insertValue(a[x])
        
        
    # All test cases
    print("Tree size: " + str(tree.size()))
    print("Breadth First: ")
    print(tree.breadthTraverse())
    print("Depth First Preorder: ")
    print(tree.depthTraverse(1))
    print("Depth First Inorder: ")  
    print(tree.depthTraverse(2))  
    print("Depth First Postorder: ")
    print(tree.depthTraverse(3))
                    
                
if __name__ == "__main__":
    main()                
                
                
                
                
                
                
                
                
                
                
            
        
                                
                            
                            
                            