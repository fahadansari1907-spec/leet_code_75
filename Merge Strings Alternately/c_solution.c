char * mergeAlternately(char * word1, char * word2)
{
    int s1=strlen(word1);
    int s2=strlen(word2);
    int n=0,m=0,k=0;
    char *merged=(char*)malloc((s1+s2+1)*sizeof(char));
    merged[s1+s2]='\0';
    while(n<s1&&m<s2)
    {
        merged[k++]=word1[n++];
        merged[k++]=word2[m++];
    }
    while(n<s1) merged[k++]=word1[n++];
    while(m<s2) merged[k++]=word2[m++];
    return merged;
}