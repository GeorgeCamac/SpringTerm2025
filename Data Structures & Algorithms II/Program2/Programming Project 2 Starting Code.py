import math

class Graph:
    
    """Creates an empty adjacency list called aList. This function uses a dictionary. You will be able to access the
        list per vertex by using v.
        V - A list of Vertices
        E - A list of Edges. This list needs to be a list of tuples.
        directed - Controls whehther the graph is a digraph or not"""
    def __init__(self, V, E, directed):
        self.aList = []
        self.topologicalList = [] ## a seperate list for the topological order of nodes (I initialize it here because it is used in multiple methods)
        self.transposeList = [] ## an empty transpose list to hold the transpose graph (initialized here because node values are added during adding the edges)
        
        for v in range(len(V)):
            self.aList.append([])
            self.transposeList.append([]) #initilizing the list
            
        for e in E:
            self.addEdge(e[0], e[1], directed)
            
        
        

    """Creates an edge. If directed is true, only one direction will be added. If not, both directions will be added
        v1 - The first vertex that makes up the edge
        v2 - The second vertex that makes up the edge
        directed - Controls whehther the graph is a digraph or not"""
    def addEdge(self, v1, v2, directed):
        if not directed: 
            self.aList[v1].append(v2)
            self.aList[v2].append(v1)
        else:
            self.aList[v1].append(v2)
            self.transposeList[v2].append(v1) ## adding the transpose value to the transpose list

    """Prints the Adjacency List."""
    def printGraph(self):
        count = 0
        for v in self.aList:
            print(count, ": ", v)
            count =  count + 1

            
    """Returns the degree of specified vertex.
        v - The vertex you want to get the degree of
        Return:
            len(self.aList[v]) - The number of edges coming out of the vertex."""
    def degree(self, v):
        return len(self.aList[v])
    
    


    def DFS(self, s):
        self.colorList = [] ## a list that will hold the color in the respective location of the node
        self.parentList =  [] ## holds the parents for the index of the node
        self.discoveryTime = [] ## holds the discovery time for the index of the node
        self.finishTime = [] ## holds the finish time for the index of the node
        ##loops through the length of the aList to apply their values
        for u in range(len(self.aList)):
            self.colorList.append("white")  ## sets all nodes to white
            self.parentList.append(None)    ##sets the node to empty
            self.discoveryTime.append(None)     ##sets the node to empty
            self.finishTime.append(None)        ##sets the node to empty
        self.time = 0 ##  start the time
        ##loops through  the color list
        for u in range(len(self.colorList)):   
            if self.colorList[u] == "white": ## checks if it has been visited
                self.DFSVisit(u) ##runs DFSvisit 

        ##Implement DFS from the psuedocode given in the slides (s is the source you want to start with. You will need this for SCC)

    def DFSVisit(self, u):
        
        self.time += 1   ## Add time
        self.discoveryTime[u] = self.time   ## set that index's (node's) discovery time
        self.colorList[u] = "grey"      ## set the index's color to grey showing it has been visited
        for v in self.aList[u]:     
            if self.colorList[v] == "white":    ## checks if the neighbor has be visited
                self.parentList[v] = u          ## sets the parent for that neighbor
                self.DFSVisit(v)                ## recursively enter into the neighbor
        self.colorList[u] = "black"             ## finishes black
        self.time += 1                      ##add time
        self.finishTime[u] = self.time      ## set finish time
        self.topologicalList.insert(0,u)    ## add to the topological list

    
        ##Implement DFS Visit from the psuedocode given in the slides

    def TopologicalSort(self):
        self.DFS(0)         ## runs dfs if it hasnt already to get values 
        print(self.topologicalList) ## prints the sort
    

    def Transpose(self):
        self.DFS(0)     ## runs dfs if it hasnt already gotten values
        count = 0       ## sets counts to 0 for printing
        for v in self.transposeList:    
            print(count, ": ", v)   ## prints the transpose adj list
            count =  count + 1

    def SCC(self):
        self.DFS(0)     ## run dfs to get finish time
        sccList = []    ## create a list for the strongly connected components
        self.transposeColorList = []    ## create a list for the color values
        for u in range(len(self.aList)):
            self.transposeColorList.append("white")     ## set the list to white 
        

        def dfsTranspose(u, index):
            self.transposeColorList[u] = "grey"  ## set the index's color to grey showing it has been visited
            index.append(u)             ##add value to current value 
            for v in self.transposeList[u]:
                if self.transposeColorList[v] == "white":
                    dfsTranspose(v, index)          ## recursively enter into the neighbor
            self.transposeColorList[u] = "black" ## finished
        
        for u in self.topologicalList:  # Step 3: in decreasing finish time
            if self.transposeColorList[u] == "white":
                index = []
                dfsTranspose(u, index)      ## grab the component
                sccList.append(index)       ##save the component

        print("\nStrongly Connected Components:")
        for i, component in enumerate(sccList):
            print(f"Component {i + 1}: {component}")

        
if __name__ == "__main__":
    # example values
    V = [0, 1, 2, 3, 4, 5, 6, 7]
    E = [(0,1),(1,2),(2,0),(3,1),(3,2),(4,3),(4,5),(5,4),(6,5),(6,7),(7,6)]
    
    # Create a directed graph
    g = Graph(V, E, directed=True)
    
    #  print the adjacency list
    print("Adjacency List:")
    g.printGraph()
    print()
    
    # Run DFS
    print("Running DFS:")
    g.DFS(0)  # You can pass any 's', but your DFS currently explores all unvisited nodes
    
    
    # Print results
    print("\nVertex : Discovery Time / Finish Time / Parent")
    for i in range(len(V)):
        print(f"{i} : d = {g.discoveryTime[i]}, f = {g.finishTime[i]}, parent = {g.parentList[i]}")
        
    g.TopologicalSort()
    g.Transpose()
    g.SCC()
