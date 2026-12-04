class main{
  public static void main(String[] args) {
    
   System.out.println(sqrt(0,4,4));

  }


  public static float sqrt(float uG, float oG, float x) {
    float m, epsilon = 1e-3f;
    m = (uG + oG) / 2;

    if (oG - uG <= epsilon) return m;
    else if (m * m > x) return sqrt(uG, m, x);
    else return sqrt(m, oG, x);
  }

}
