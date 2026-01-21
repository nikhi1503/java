

public class spiralmatrix {
    public static void spiral(int matrix[][]){
        int sc=0;
        int sr=0;
        int er=matrix.length-1;
       int ec=matrix[0].length-1;
        while(sr<=er &&  sc<=ec){
            //top
            int row=er;
            for(int j=sc;j<=ec;j++){
                System.out.print(matrix[row][j]+" " );
            }
            er++;
            //right
            int col=sc;
            for( int i=sr+1;i<=er;i++ ){
                System.out.print(matrix[i][col]+" ");
            }
            sc--;
            //bottom
            row=ec;
            for( int j=ec-1;j>=sc;j--){
                System.out.print(matrix[row][j]+" ");
                }
                ec--;
                //left
                int col1=ec;
                for( int i=er;i>=sr;i--){
                    System.out.print(matrix[i][col1]+" ");
                    }
                    ec--;

        }



    }
    public static void main(String[] args) {
        int[][] mat = {{1,6,11,14,42},{2,7,12,15,25},{3,8,13,16,22},{4,9,17,19,24},{5,10,20,18,13}};
        spiral(mat);
    }
    
}
