package string;

import java.util.*;

public class WeightedUniformString {
	

   
	  static Set<Integer> set = new HashSet<>();

		public static void main(String[] args) {

			Scanner in = new Scanner(System.in);
			String s = in.next();
			findUniformString(s);

			int n = in.nextInt();
			for (int a0 = 0; a0 < n; a0++) {
				int x = in.nextInt();

				
			
				

				System.out.println(set.contains(x) ? "Yes" : "No");

			}
		}

		private static void findUniformString(String s) {
	        
	        char arr [] = s.toCharArray();
	        char ck = arr[0];
	        
	        int freq =1 ;
	        
	          for(int i =1; i<arr.length ; i++){
	              
	              if(arr[i] == ck){
	                  freq++;
	              } else {
	                  
	                  putinSet(ck , freq);  
	                  ck = arr[i];
	                  freq=1;
	                  
	              }
	          }
	          
	          putinSet(arr[arr.length-1] , freq);

		}
	    
	    
	    public static void putinSet(char c , int freq){
	        
	          
	          for(int i =1; i<= freq ; i++){
				    int val = i *( (int)c -96); 
	                 set.add(val);
				 }
	        
	    }
	
	
	
	
	
	
	
	
	/* private int[] maxFrequency;
	    *//** The set of weights for all uniform substrings in the string. **//*
	    private Set<Integer> uniformWeights;
	    
	    public WeightedUniformString (char[] s) {
	        // Initialize frequency array
	        this.maxFrequency = new int[26];
	        
	        // Get beginning of first uniform substring.
	        char distinctChar = s[0];
	        int index = getIndex(distinctChar);
	        int distinctFrequency = 1;
	        
	        for (int i = 1; i < s.length; i++) {
	            // Increment frequency for character comprising current uniform substring:
	            if (s[i] == distinctChar) {
	                distinctFrequency++;
	            }
	            else { // This is the start of a new uniform substring
	                // Check/set possible new maxFrequency for char
	                setMaxFrequency(index, distinctFrequency);
	                
	                // Reset frequency for new uniform string's character
	                distinctFrequency = 1;
	                distinctChar = s[i];
	                index = getIndex(distinctChar);
	            }
	        }
	        
	        // Check/set possible new maxFrequency for last uniform substring in s
	        setMaxFrequency(index, distinctFrequency);
	        
	        // Calculate the set of all possible weights of any uniform substring:
	        this.uniformWeights = new HashSet<Integer>();
	        for (int i = 0; i < maxFrequency.length; i++) {
	            while (maxFrequency[i] > 0) {
	                uniformWeights.add((i + 1) * maxFrequency[i]);
	                maxFrequency[i]--;
	            }
	        }
	    }
	    
	    *//**
	    *    @param c A character that we are tracking the frequency of.
	    *    @return An integer denoting the character's ASCII offset (i.e., ASCII value - 97). 
	    **//*
	    public int getIndex(char c) {
//	        System.err.println("getIndex(char: " + c + ")");
	        return (int) c - 97;
	    }
	    
	    *//**
	    *    Updates an index in maxFrequency if new frequency is maximal. 
	    *
	    *    @param index The index in maxFrequency to check.
	    *    @param frequency The number of distinct characters in the uniform substring.
	    **//*
	    public void setMaxFrequency(int index, int frequency) {
//	        System.err.println("setMaxFrequency(index: " + index + ", frequency: " + frequency + ")");

	        // If the character's previously recorded frequency is less than the current frequency
	        if (maxFrequency[index] < frequency) {
	            // Set new maxFrequency for character tracked at index
	            maxFrequency[index] = frequency;
	        }
	    }
	    
	    *//**
	    *    Checks to see if x is a valid weight of a uniform substring of s.
	    *
	    *    @param x The weight to check
	    *    @return boolean denoting if weight is valid (true) or invalid (false)   
	    **//*
	    public boolean isValidWeight(int x) {
	        return uniformWeights.contains(x);
	    }

	    public static void main(String[] args) {
	        Scanner in = new Scanner(System.in);
	        String s = in.next();
	        WeightedUniformString solution = new WeightedUniformString(s.toCharArray());
	        
	        int n = in.nextInt();
	        for(int a0 = 0; a0 < n; a0++){
	            int x = in.nextInt();
	            System.out.println((solution.isValidWeight(x)) ? "Yes" : "No");
	        }
	    }
		*/
		
		

	}


