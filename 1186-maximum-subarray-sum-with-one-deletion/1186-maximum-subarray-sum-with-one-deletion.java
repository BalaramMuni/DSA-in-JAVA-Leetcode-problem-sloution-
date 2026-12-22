class Solution {
    public int maximumSum(int[] arr) {
        int result = arr[0];
        //hum har ek idx me check karenge ki hamara previous no delete better hai ya prev one del+currele ye better hai
        //no del = normally hoga 
        //one del me 2 choise hai 

        //1.   jo pehlese no del hai usko waise hi rehne do (means curr element yahan skip ho gaya)
        //2.  nai toh prev one del jo hai usme current ele add kardo (yahan pe already ek del ho chuka or nai karna hai soo ek hi opion bacha hai add karna )

        int nodelete = arr[0];
        int onedelete = Integer.MIN_VALUE / 2; //invalid initially kuch bhi delete nau hua toh value invalid hai and 
                                                // devide kyun kiya -> becuz integermin value pe agar ek or ek minus value add hogaya toh 
                                                //over flow ho sakta hai isliye devide by 2 kiya  

        for (int i = 1; i < arr.length; i++) {

            int prevnodelete = Math.max(nodelete + arr[i], arr[i]);
            int prevonedelete = Math.max(nodelete, onedelete + arr[i]);

            //update both nodelete and one delete
            nodelete = prevnodelete;
            onedelete = prevonedelete;

            result = Math.max(result, Math.max(nodelete, onedelete));
        }
        return result;
    }
}