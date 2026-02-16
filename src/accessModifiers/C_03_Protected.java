package accessModifiers;
class B{
	int x = 10;
	public void b1() {
		System.out.println("This is Print Method");}
		protected int z = 200;
		protected void ProtectedMethod() {
			System.out.println("This is Protected Method");
		}
	
}
public class C_03_Protected extends B{
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		B obj = new B();
//		int output = obj.z;
//		System.out.println("value of z is :" + output);
//		obj.b1();
//		obj.ProtectedMethod();
		C_03_Protected obj = new C_03_Protected();
		int output = obj.z;
		System.out.println("Value of z is :"+output);
		obj.ProtectedMethod();
	}

}
