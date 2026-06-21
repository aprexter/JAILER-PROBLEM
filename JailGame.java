package JAIL;
//a circular jail of 100  each shell have an criminal , there a guard who got drinked one night and starts opening the multiple of i th
// shell on ith , if that guard make 100 round how many  shell  remain opened after it
public class JailGame {

    public  static int diif() {
        byte a[]= new byte[101];
        int cou = 2;
//        for (int i = 1; i <= 100; i++) {
//            int root = (int)Math.sqrt(i);
//
//            if(root * root == i) {
//                a[i]=1;
//
//            }
//        }
        for(int i=1;i*i<=100;i++){
            a[i*i]=1;
        }

        int count=0;
        for(int k=1; k<=100;k++){
            if(a[k]==1){
                count++;
            }
        }
        return  count;
    }

    public static void main(String[] args) {
        byte a[]=new byte[100];
        for(int i=1;i<=100;i++){
            for(int j=i-1;j<100;j=j+i){
                if(a[j]==0){
                    a[j]=1;
                } else {
                    a[j]=0;
                }
            }
        }
        int count=diif();
//        for(int k=0; k<100;k++){
//            if(a[k]==1){
//                count++;
//            }
//        }

        System.out.println("This no. of crimal are free "+count);
    }
}
