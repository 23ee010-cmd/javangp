package Deque;

import singlylinked.CircularDeque;

public class DqueD {
	public static void main(String[] args) {

	  CircularDeque cq=new CircularDeque();

		cq.add("divya");

		cq.add("guna");

		cq.add("aruna");

	     cq.add("kavi sri");

	     cq.add("hari");

		cq.addFirst("sowmiya");

		cq.addFirst("sugumaran");

		cq.add("RK");

		String data=cq.poll();

		System.out.println((data==null)?"Underflow":data);

		data=cq.pollLast();

		System.out.println((data==null)?"Underflow":data);	

	}}




