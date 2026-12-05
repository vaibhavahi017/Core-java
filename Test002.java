interface StringOperation {
    void operation(String s);
}

class Test002 {
    public static void main(String[] args) {
        System.out.println("Main Start");

        StringOperation s1 = (String s) -> { System.out.println(s.length()); };
        s1.operation("vaibhav ahir");
		
		StringOperation s2 = (String a)->{System.out.println(a.toUpperCase());};
		s2.operation("Java programming");
		

        System.out.println("Main end");
    }
}