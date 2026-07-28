// There are N stones, numbered 0,1,2,...,N-1. For each i (0<i<N), the height of Stone i is hi.
//  There is a frog who is initially on Stone 0.
//  He will repeat the following action some number of times to reach Stone N-1:

// If the frog is currently on Stone i, jump to Stone i+1 or Stone i+2.

// Here, a cost of hi-hj is incurred, where j is the stone to land on.

// Find the minimum possible total cost incurred before the frog reaches Stone N.

// Input n= 4

// arr[]-10 30 40 20 Output=30




public class frog {
    public int best(int h[] ,int n,int idx){
        if(idx == n-1){ // if one step then n-1 next
            return 0;
        }
        int opt1 = best(h, n, idx+1)+Math.abs(h[idx]-h[idx+1]); // direct jump to next stone and// also add previous idx and its value if some fuction is called add idx value
        if(idx == n-2){ // if two step left then 
            return opt1;
        }
        int opt2 =best(h, n, idx+2)+Math.abs(h[idx]-h[idx+2]); // direct jump to next-next stone and// also add previous idx and its value if some fuction is called add idx value

        return Math.min(opt1,opt2); // which is minimum choose that and then add to answer

    }
    public static void main(String[] args) {
        int[] h = {10,40,30,20};
        int n= h.length;
        frog f = new frog();
       System.out.println(f.best(h, n, 0));
        
    }   
    
}
