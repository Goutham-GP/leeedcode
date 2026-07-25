public class carpool {
    public static boolean carpooling(int [][]trips,int capacity){
        int [] diff=new int[1001];
        for(int[]trip:trips){
            int passenger=trip[0];
            int from=trip[1];
            int to=trip[2];
            diff[from]+=passenger;
            diff[to]-=passenger;

        }
        int currentPassenger=0;
        for(int i=0;i<diff.length;i++){
            currentPassenger+=diff[i];
            if(currentPassenger>capacity){
                return false;
            }
        }
        return true;
    }
    public static void main(String[]args){
        int [][]trips={
            {2,1,5},{3,3,7}
        };
        System.out.println(carpooling (trips,4));
    }
    
} 