package com.javaintro;




class GarbageCollection {

	
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");
	}

    public static void main(String[] args) {

        // 1. Nullifying reference
    	GarbageCollection obj1 = new GarbageCollection();
        obj1 = null;

        // 2. Reassigning reference
        GarbageCollection obj2 = new GarbageCollection();
        obj2 = new GarbageCollection();
        

        // 3. Anonymous object
        new GarbageCollection();


        // 4. Reference goes out of scope
        createObject();



        System.gc(); // Request GC
    }

    static void createObject() {
    	GarbageCollection obj = new GarbageCollection();
    }
}
