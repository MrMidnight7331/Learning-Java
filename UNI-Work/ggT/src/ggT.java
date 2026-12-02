// calculate ggt 
// Beispiel: ggT von 48 und 18
//1. \(48 : 18 = 2 \text{ Rest } \mathbf{12}\)
//2. \(18 : 12 = 1 \text{ Rest } \mathbf{6}\)
//3. 12 : 6 = 2 Rest 0

public class ggT{

  public static int ggTiteration(int a, int b){
    
    int rest = 1;
    int last = 0;
    while (rest != 0){
      
      last = rest;
      int subt = a / b;
      rest = a - (subt * b);
      
      a = b;
      b = rest;

    }
    return last;
  
  }

  public static int ggTrecursion(int a, int b){
    
    if (b == 0){
      return a;

    }

  
    int subt = a / b;
    int rest = a-(subt * b);

    return ggTrecursion(b, rest);

  }




}
