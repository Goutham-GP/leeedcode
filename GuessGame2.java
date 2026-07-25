public class GuessGame2{
    static int secret=40;
    public static int guess(int num){
        if(num==secret){
            return 0;
        }
        else if(num>secret){
            return -1;
        }
        else{
            return 1;
        }
    }
    public static void main(String[] args) {
        int n=100;
        int left=1;
        int right =n;
        int money=500;
        while(left<=right){
            int mid=left+(right-left)/2;
            int result=guess(mid);
            if(result==0){
                System.out.println("number found:"+mid);
                int reward=money;
                System.out.println("the reward is:"+reward);
                return;
            }
            else if (result == -1) {
                right = mid - 1;
                int reward=money-50;
            } else {
                left = mid + 1;
                int reward=money-50;
            }
        }
    }
}
