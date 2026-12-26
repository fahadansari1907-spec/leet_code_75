char* reverseWords(char* s)
{
    int len = strlen(s);
    int l = 0, r = len - 1, st = 0, end = 0;
    char *temp = (char*)malloc((len + 1) * sizeof(char));
    while(r >= 0)
    {
        while(r >= 0 && s[r] == ' ')
            r--;

        if(r < 0)
            break;
        st = r;
        while(r >= 0 && s[r] != ' ')
            r--;
        end = r;
        r++;
        if(l > 0)
            temp[l++] = ' ';

        while(r <= st)
            temp[l++] = s[r++];
        r = end;
    }
    temp[l] = '\0';
    return temp;
}