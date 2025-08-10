package StackwithArray;

public class StackDriver {
	public static void main(String[] args) {
		StackArray st=new StackArray();
		System.out.println(st.capacity);
		st.push("Aditya");
		st.push("banu");
		st.push("Catherene");
		st.push("danshu");
		st.push("Elan");
		System.out.println((st.peek()==null)?"underflow":st.peek());
		String res=st.pop();
		System.out.println((res==null)?"underflow":res);
		res=st.pop();
		System.out.println((res==null)?"underflow":res);
		res=st.pop();
		System.out.println((res==null)?"underflow":res);
		res=st.pop();
		System.out.println((res==null)?"underflow":res);
		res=st.pop();
		System.out.println((res==null)?"underflow":res);
		res=st.pop();
		System.out.println((res==null)?"underflow":res);
		}

}
