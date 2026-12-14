class Solution {//rotate 90 = transpose + reverse
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        for(int i=0;i<n;i++){//transpose(swapping only upper triangle to avoid double swap)
            for(int j=i+1;j<n;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        for(int i=0;i<n;i++){//reverse each row
            int left=0,right=n-1;
            while(left<right){
                int temp=matrix[i][left];
                matrix[i][left]=matrix[i][right];
                matrix[i][right]=temp;
                left++;
                right--;
            }
        }
    }
}