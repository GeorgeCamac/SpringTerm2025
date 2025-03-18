import timeit


class Node:
    # Class Constructer for Node
    def __init__(self, data):  
        self.data = data
        self.next = None
        self.prev = None

class LinkedList:
    # Class Constructor for LinkedList
    def __init__(self):
        self.head = None    

    # Inserts a new node in front of a specific point y in the list 
    def insertList(self, x, y): 
        x.next = y.next                     # Sets x's next to y's next
        x.prev = y                          # Sets x's previous to y
        if y.next != None:                  # Checks to see if there is another node after y
            y.next.prev = x                 # Sets the next Node's previous to x 
        y.next = x                          # Sets y's next to x

    # Searches the list for k
    def searchList(self, k):
        x = self.head                       # Sets x to the inputted self
        while x != None and x.data != k:    # Checks to see if x contains the data k
            x = x.next                      # Loops through x
        return x                            # returns the node with data k
    
    # Adds a node with k data at the head
    def prependList(self, k):
        x = Node(k)                         # Create a Node with k data
        x.next = self.head                  # Sets x's next to the current head
        x.prev = None                       # Sets x's previous to nothing making it the head
        if self.head != None:               # if self isnt the head
            self.head.prev = x              # find the head and set the previous to x
        self.head = x                       # set the head of the List

    # Deletes a specific input
    def listDelete(self, x):
        if x.prev != None:                  # If x's previous is nothing
            x.prev.next = x.next            # Set the previous's next to x's next
        else:                               # else if x is the head
            self.head = x.next              # Set the list head to x's next
        if x.next != None:                  # Set x's next to nothing
            x.next.prev = x.prev            # Set x's next's previous to nothing

def runLists():
    #creating a list
    testList = LinkedList()
    for i in range(20, 0, -1):
        testList.prependList(i)
    # Using lambda to call functions
    
    search_time = timeit.timeit(lambda: testList.searchList(15), number=1000000)
    prepend_time = timeit.timeit(lambda: testList.prependList(21), number=1000000)
    new_node = Node(22) # for insert
    insert_time = timeit.timeit(lambda: testList.insertList(new_node, testList.head), number=1000000)
    delete_time = timeit.timeit(lambda: testList.listDelete(testList.head), number=1000000)

    # Prints the results out
    print("Search Time:", search_time)
    print("Prepend Time:", prepend_time)
    print("Insert Time:", insert_time)
    print("Delete Time:", delete_time)

# Run the function
runLists()
