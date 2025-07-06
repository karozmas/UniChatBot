package com.atmm.unichatbot;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class SendOPT {
    FirebaseFirestore db = FirebaseFirestore.getInstance();
    OPTgeneraterGet opt = new OPTgeneraterGet();
    String OPT ;
    String email ;
    String time ;

     SendOPT( String email) {
         this.OPT = opt.getOPT();
         this.email = email;
         this.time = opt.getOPTtime();

    Map<String, Object> data = new HashMap<>();
    data.put("OPT", OPT);
    data.put("time", time);

    db.collection("one_time_password ")
            .document(email)
            .set(data)
            .addOnSuccessListener(aVoid -> System.out.println("DocumentSnapshot successfully written!"))
            .addOnFailureListener(e -> System.out.println("Error writing document"));

}

}
