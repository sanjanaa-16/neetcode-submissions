class Solution: 
    def isPalindrome(self, s: str) -> bool:
        str1=""
        for c in s:
            if c.isalnum():
                str1+=c

        str1 = str1.lower()
        size1=len(str1)

        for i in range(size1):
            if str1[i]!=str1[size1-1-i]:
                return False
        return True