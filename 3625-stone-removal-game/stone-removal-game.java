class Solution {
    public boolean canAliceWin(int n) {
        if (n < 10)
            return false;
        int toBeRemoved = 10;
        boolean aliceTurn = true;
        while (n >= toBeRemoved) {
            n = n - toBeRemoved;
            toBeRemoved -= 1;
            aliceTurn = !aliceTurn;
        }
        
        return !aliceTurn;

    }
}