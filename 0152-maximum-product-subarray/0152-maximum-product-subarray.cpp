class Solution {
public:
    int maxProduct(vector<int>& nums) {
        long long m = INT_MIN;
        
        for(int i = 0 ; i < nums.size() ; i++ ){
            long long prod = nums[i];
            for(int j = i+1 ; j <nums.size() ; j++){
                if(prod>m){
                m=prod;
            }
                prod *= nums[j];
                 
            }
            if(prod>m){
                m=prod;
            }
           
        }
        return m;
    }
};
