static int gcd(int a, int b) {
    while (b) { int t = a % b; a = b; b = t; }
    return a;
}
char* gcdOfStrings(char* str1, char* str2) {
    int s1 = strlen(str1), s2 = strlen(str2);
    for (int i = 0; i < s1 + s2; i++) {
        char c1 = i < s1 ? str1[i] : str2[i - s1];
        char c2 = i < s2 ? str2[i] : str1[i - s2];
        if (c1 != c2) {                 
            char* res = malloc(1);
            res[0] = '\0';
            return res;
        }
    }
    int g = gcd(s1, s2);
    char* res = malloc(g + 1);
    memcpy(res, str1, g);
    res[g] = '\0';
    return res;
}