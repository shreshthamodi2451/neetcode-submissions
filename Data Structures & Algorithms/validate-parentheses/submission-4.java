class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        if(s.length()%2!=0)
        return false;
        for(int i=0;i<s.length();i++){
            char a = s.charAt(i);
            
            if(a=='{'||a=='['||a=='(')
            st.push(a);
            else{if(st.isEmpty())
                    return false;
                char b = st.peek();
                if(b=='('&&a!=')')
                return false;
                 if(b=='{'&&a!='}')
                return false;
                 if(b=='['&&a!=']')
                return false;
                st.pop();
            }
               
        }
        return st.isEmpty();
    }
}
