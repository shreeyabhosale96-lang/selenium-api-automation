package com.work.Practicies.model;

public class World implements Runnable{

	@Override
    public void run() {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        System.out.println("Hello Word");
    }
}
