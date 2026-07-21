class Solution {
    public boolean judgeCircle(String moves) {
        int cntU = 0, cntD = 0, cntL = 0, cntR = 0;

        for(int i = 0; i < moves.length(); i++){
            if(moves.charAt(i) == 'U')
                cntU++;
            else if(moves.charAt(i) == 'D')
                cntD++;
            else if (moves.charAt(i) == 'L')
                cntL++;
            else
                cntR++;
        }

        if(cntU == cntD && cntL == cntR)
            return true;
        else
            return false;
    }
}