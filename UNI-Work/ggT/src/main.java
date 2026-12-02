class main{
  public static void main(String[] args) {
    
    int a = 123456;
    int b = 789012;

    int resultIteration = ggT.ggTiteration(a,b);
    int resultRecursion = ggT.ggTrecursion(a,b);

    System.out.println("ggT (iterativon): " + resultIteration);
    System.out.println("ggT (recursion): " + resultRecursion);
  }
}
