char* reverseVowels(char* s) 
{
    int l=0,r=strlen(s)-1;
    char temp;
    while(l<r)
    {
        if(s[l]=='A'||s[l]=='E'||s[l]=='I'||s[l]=='O'||s[l]=='U'||s[l]=='a'||s[l]=='e'||s[l]=='i'||s[l]=='o'||s[l]=='u')
        {
            while((s[r]!='A'&&s[r]!='E'&&s[r]!='I'&&s[r]!='O'&&s[r]!='U'&&s[r]!='a'&&s[r]!='e'&&s[r]!='i'&&s[r]!='o'&&s[r]!='u')&& r>=0) r--;
            temp=s[l];
            s[l]=s[r];
            s[r]=temp;
            r--;
        }
        l++;
    } 
    return s;   
}