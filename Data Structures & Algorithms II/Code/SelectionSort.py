
def SortSelection(A, n):

    for i in range(n-1):
        smallest = i
        for j in range(i+1,n):
            if A[j] < A[smallest]:
                smallest =j
        temp = A[i]
        A[i] = A[smallest]
        A[smallest] = temp
    return A


arr = [64, 25, 12, 22, 11]
n = len(arr)
sorted_arr = SortSelection(arr, n)
print(sorted_arr)


            