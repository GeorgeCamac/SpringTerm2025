import math

class Graph:
    
    """Creates an empty adjacency list called aList. This function uses a dictionary. You will be able to access the
        list per vertex by using v.
        V - A list of Vertices
        E - A list of Edges. This list needs to be a list of tuples.
        directed - Controls whehther the graph is a digraph or not"""
    def __init__(self, V, E, directed):
        self.aList = []
        self.colorList = []
        self.topologicalList = []
        self.transposeList = []
        
        for v in range(len(V)):
            self.aList.append([])
            self.transposeList.append([])
            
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
            self.transposeList[v2].append(v1)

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
        self.colorList = []
        self.parentList =  []
        self.discoveryTime = []
        self.finishTime = []

        for u in range(len(self.aList)):
            self.colorList.append("white")
            self.parentList.append(None)
            self.discoveryTime.append(None)
            self.finishTime.append(None)
        self.time = 0
        for u in range(len(self.colorList)):
            if self.colorList[u] == "white":
                self.DFSVisit(u)

        ##Implement DFS from the psuedocode given in the slides (s is the source you want to start with. You will need this for SCC)

    def DFSVisit(self, u):
        
        self.time = self.time + 1
        self.discoveryTime[u] = self.time
        self.colorList[u] = "grey"
        for v in self.aList[u]:
            if self.colorList[v] == "white":
                self.parentList[v] = u
                self.DFSVisit(v)
        self.colorList[u] = "black" 
        self.time += 1
        self.finishTime[u] = self.time
        self.topologicalList.insert(0,u)

    
        ##Implement DFS Visit from the psuedocode given in the slides

    def TopologicalSort(self):
        self.DFS(0)
        print(self.topologicalList)
        ##Implement Topological Sort from the psuedocode given in the slides

    def Transpose(self):
        self.DFS(0)
        count = 0
        for v in self.transposeList:
            print(count, ": ", v)
            count =  count + 1

    def SCC(self):
        self.DFS(0)
        for u in range(len(self.aList)):
            self.transposeColorList.append("white")
        sccList = []
        def dfsTranspose(u, index):
            self.transposeColorList[u] = "grey"
            index.append(u)
            for v in self.transposeList[u]:
                if self.transposeColorList[v] == "white":
                    dfsTranspose(v, index)
            self.transposeColorList[u] = "black"
        
        for u in self.topologicalList:  # Step 3: in decreasing finish time
            if self.transposeColorList[u] == "white":
                index = []
                dfsTranspose(u, index)
                sccList.append(index)

        print("\nStrongly Connected Components:")
        for i, index in enumerate(sccList):
            print(f"Component {i + 1}: {index}")

        
if __name__ == "__main__":
    # Example vertices and edges
    V = [0, 1, 2, 3, 4]
    E = [(0, 1), (0, 2), (1, 3), (3, 4)]
    
    # Create a directed graph
    g = Graph(V, E, directed=True)
    
    # Optional: Print the adjacency list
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
