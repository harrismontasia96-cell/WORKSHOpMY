package com.ModelPit;

public class FirebaseConfig {
    private static FirebaseFirestore db = FirebaseFirestore.getInstance();
    private static FirebaseAuth auth = FirebaseAuth.getInstance();

    public static FirebaseFirestore getDb() { return db; }
    public static FirebaseAuth getAuth() { return auth; }
}

