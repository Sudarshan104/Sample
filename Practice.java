import java.util.*;
class Practice{

//     public static int lastocc(int arr[],int key,int i){
//         if(i==arr.length){
//             return -1;
//         }

//         int isFound=lastocc(arr, key, i+1);
//         if(arr[i]==key && isFound==-1){
//             return i;
//     }
//     return isFound;
// }



    // public static void removedup(String str,int i,StringBuilder s,boolean map[]){

    //     if(i==str.length()){
    //         System.out.println(s);
    //         return;
    //     }

    //     char curr=str.charAt(i);

    //     if(map[curr-'a']==true){
    //         removedup(str, i+1, s, map);
    //     }
    //     else{
    //         map[curr-'a']=true;
    //         removedup(str, i+1, s.append(curr), map);
    //     }

    // }

    // public static void allOcc(int arr[],int key,int i){
        

    //     if(i==arr.length){
    //         return;
    //     }
    //     if(arr[i]==key){
    //       System.out.println(i);
    //     }
    //     allOcc(arr, key, i+1);
    // }



    static String digit[]={"zero","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};

    public static void printString(int num){
        if(num==0){
            return;
        }

        int lastNum=num%10;
        printString(num/10);
        System.out.print(digit[lastNum]+" ");
    }



    public static int findLength(String str){
        if(str.length()==0){
            return 0;
        }
        return findLength(str.substring(1))+1;
    }


    public static int countSub(String str,int i,int j,int n){
        if(n==1){
            return 1;

        }
        if(n<=0){
            return 0;
        }

        int res=countSub(str, i+1, j, n-1)+countSub(str, i, j-1, n-1)-countSub(str, i+1, j-1, n-2);


        if(str.charAt(i)==str.charAt(j)){
            res++;
        }
        return res;
    }


    public static void TowerOfhonoi(int n,String src,String helper,String dest){

        if(n==1){
            System.out.println("Move disk 1 from source "+src+" to destination "+dest);
            return;

        }
        TowerOfhonoi(n-1, src,dest,helper);
        System.out.println("Move disk "+n+" from source "+src+" to destination "+dest);
        TowerOfhonoi(n-1, helper,src,dest);
    }


    public static void main(String[] args) {
        // int arr[]={1,3,4,5,6,7,5,0};
        // int ans=lastocc(arr, 5, 0);
        // System.out.println(ans);
        // String str="appanncollege";
        // // removedup(str, 0, new StringBuilder(""), new boolean[26]);
        // int arr[]={3, 2, 4, 5, 6, 2, 7, 2, 2};
        // int key=2;
        

        // allOcc(arr,key, 0);

        // printString(987654);

        // System.out.println(findLength("String"));
        // String str="aba";
        // int n=str.length();

        // System.out.println(countSub(str, 0,n-1, n));

        TowerOfhonoi(3, "A", "B", "C");







    }
}