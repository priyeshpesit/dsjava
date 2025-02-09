class Solution:
    def isValid(self, str: str) -> bool:
        mapping ={"(":")" , "{" :"}" , "[":"]"}
        stack=list()
        
        for char in str:
            if char in mapping.keys():
                stack.append(char)
            else:
                if len(stack)==0 or mapping[stack.pop()]!= char:
                    return False

        return True if len(stack)==0 else False
                
                
        