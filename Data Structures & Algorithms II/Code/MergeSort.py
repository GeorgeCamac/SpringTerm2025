import math
def sortMerge(A,p,r):
    if p < r:
        q =(p+r)//2
        sortMerge(A,p,q)
        sortMerge(A,q+1,r)
        Merge(A,p,q,r)

def Merge(A,p,q,r):
    n1 = q - p + 1
    n2 = r - q
    L = [0] * (n1 + 1)
    R = [0] * (n2 + 1)
    for i in range(n1):
        L[i] = A[p + i]
    for j in range(n2):
        R[j] = A[q + 1 + j]
    L[n1] = math.inf
    R[n2] = math.inf
    i = 0
    j = 0
    for k in range(p,r+1):
        if L[i] <= R[j]:
            A[k] = L[i]
            i = i + 1
        else:
            A[k] = R[j]
            j=j+1

arr = [64, 25, 12, 22, 11, 15, 27, 14]
print("Original array:", arr)
sortMerge(arr, 0, len(arr) - 1)
print("Sorted array:", arr)