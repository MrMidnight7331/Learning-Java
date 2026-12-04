class SquareFun{
  private double a, b, c;

  public SquareFun(double a, double b, double c){
    this.a = a; 
    this.b = b;
    this.c = c;
  }
  
  public double findExtremum(double l, double r){
    double epsilon = 1e-9;

    double m = (l + r) / 2;
    
    double dm = 2 * a * m + b;

    if (r - l <= epsilon || dm == 0) {
      return m;
    }
  
    else if ((a > 0 && dm > 0) || (a < 0 && dm < 0)) {
      return findExtremum(l, m);
  
    }
    else {
      return findExtremum(m, l);

    }

  }

}
