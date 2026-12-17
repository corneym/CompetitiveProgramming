#include <cstdio>
#include  <cstring>
#include  <algorithm>
 using  namespace  std ; 
 const int maxn = 210 ; 
 char s[maxn][maxn]; 
 int n, t; 
 int d[maxn][maxn], u[maxn][maxn];
  
 int DP ( int i, int j, int x, int dp[][maxn]) { 
    int & k = dp[i][j]; 
    if (k != -1 ) { 
        return k ;
    }
    if (s[i][j] != '-' ) { 
        return k = 0 ;
    }   
    i += x;   
    k = min(min(DP(i, j - 1 , x, dp), DP( i, j, x, dp)), DP(i, j + 1 , x, dp)); 
    return ++k; 
} 

int main () { 
    while (~ scanf ( "%d" , &n) && n) { 
        memset (s, 0 , sizeof s); 
        memset (d, -1 , sizeof d); 
        memset (u, -1 , sizeof u); 
        for ( int i = 1 ; i <= n; ++i) { 
            scanf ( "%s" , s[i] + i);
        } 
        int ans = 0 ; 
        for ( int i = 1 ; i <= n; ++i) { 
            int len = (n - i) * 2 + 1 ; 
            for ( int j = 0 ; j < len; ++j) { 
                if (s[i][i + j] == '-' ) { 
                    if (j & 1 ) {             
                        ans = max(ans, DP(i, i + j, 1 , d));           
                    } else {             
                        ans = max(ans, DP(i, i + j, -1 , u));           
                    }         
                }       
            }     
        } 
        printf ( "Triangle #%d\n" , ++t); 
        printf ( "The largest triangle area is %d.\n\n" , ans * ans);   
    } 
    return 0 ; 
}

 




  
  
  
    

  
    



  


  
  
    
    
    
    
      

    
    
      
      
        
          







    
    

   
