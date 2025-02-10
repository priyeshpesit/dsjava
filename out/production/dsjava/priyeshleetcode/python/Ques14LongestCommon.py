def longestCommonPrefix(S):
	if "" in S or S == []:
		return ""
	preix = S[0]
	for i in range(1,len(S)):
		while(preix != ""):
			try:
				if str.index(str(S[i]),preix) == 0:
					break
				else:
					preix = preix[:-1]
			except:
				
				preix = preix[:-1]
	return preix
 

def longestCommonPrefixverticalscanning(S):
	if (len(S) == 0):
		return ""
	for i in range(len(S[0])):
		c = S[0][i]
		for j in range(1,len(S)):
			if (i == len(S[j]) or S[j][i] != c):
				return S[0][0:i];             
	return S[0]
 

if __name__ == "__main__":
	# Your code goes here
	s = ['flower', 'flow', 'flight']
	print(longestCommonPrefixverticalscanning(s))


