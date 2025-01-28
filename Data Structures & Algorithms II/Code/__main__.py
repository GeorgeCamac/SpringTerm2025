def ifelse(x,y=5):
    if x < y:
        print("x < y")
    elif x==y:
        print("x = y")
    else:
        print("x > y")

def nothing(x):
    pass


if __name__ == "__main__":
    ifelse(1,3)
    ifelse(2,2)
    ifelse(3,1)

    nothing(5)
    
    
