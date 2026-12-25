class Solution {
    public String reverseVowels(String s) 
    {
        char arr[]=s.toCharArray();
        char temp;
        int l=0;
        int r=arr.length-1;
        while(l<r)
        {
            if(arr[l]=='A'||arr[l]=='E'||arr[l]=='I'||arr[l]=='O'||arr[l]=='U'||arr[l]=='a'||arr[l]=='e'||arr[l]=='i'||arr[l]=='o'||arr[l]=='u')
            {
                while((r>=0)&&(arr[r]!='A'&&arr[r]!='E'&&arr[r]!='I'&&arr[r]!='O'&&arr[r]!='U'&&arr[r]!='a'&&arr[r]!='e'&&arr[r]!='i'&&arr[r]!='o'&&arr[r]!='u'))
                {
                    r--;
                }
                temp=arr[l];
                arr[l]=arr[r];
                arr[r]=temp;
                r--;
            }
            l++;
        }
        return  new String(arr);

    }
}