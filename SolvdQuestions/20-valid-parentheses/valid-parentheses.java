class Solution {
    public boolean isValid(String s) {
        
        Deque<Character> dq = new ArrayDeque<>();

        for (char ch: s.toCharArray()) {

            switch(ch) {
                case '(', '{', '[' -> dq.push(ch);
                
                case ')' -> {
                    if (dq.isEmpty() || dq.pop() != '(')
                        return false;
                } 

                case '}' -> {
                    if (dq.isEmpty() || dq.pop() != '{')
                        return false;
                } 

                case ']' -> {
                    if (dq.isEmpty() || dq.pop() != '[')
                        return false;
                } 
                    
            }

        }

        return dq.isEmpty();

    }
}