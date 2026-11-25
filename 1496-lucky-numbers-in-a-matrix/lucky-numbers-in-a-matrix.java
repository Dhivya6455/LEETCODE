class Solution {
    public List<Integer> luckyNumbers(int[][] arr) {
        List<Integer> list = new ArrayList<>();

        for(int i=0;i<arr.length;i++) {
            int min = arr[i][0];
            int col = 0;

            for(int j=0;j<arr[0].length;j++) {
                if(arr[i][j]<min) {
                    min=arr[i][j];
                    col=j;
                }
            }

            int max=arr[0][col];

            for(int j=0;j<arr.length;j++) {
                if(arr[j][col]>max) {
                    max=arr[j][col];
                }
            }

            if(min==max) {
                list.add(min);
            }
        }

        return list;
    }
}