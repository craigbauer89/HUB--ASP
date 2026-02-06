package com.mioestore.truelayer_test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.mioestore.truelayer_test.MQReceiver;


/**
 * Hello world!
 */

@SpringBootApplication
public class App3 {
    public static void main(String[] args) {
        SpringApplication.run(App3.class, args);

        MQReceiver receiver = new MQReceiver(
                "your-namespace.servicebus.windows.net", //sb-ash-cores-eu-1-prod-eu-n-1 - same for QAM, ALMB all cleitns ect.
                "your-queue-name",// 862febfc-00cb-46b2-b490-02acb1a2c23c - unique to ALMB
                //Credentials: Connection Hub  generates all three  in Azure AD:
                "your-tenant-id", // Azure Active Directory (AAD) instance
                "your-client-id", // a1a9fbf1-0ead-4278-9c11-e4cf8660e856 called managed ID in conecntion hub
                "your-client-secret"// sahe this securly with cleint  - Azure generates a client secret
        );

        receiver.receiveAndProcess(); //This pulls messages from the Azure queue  allowing the client to process them
        receiver.close();
        
    }
    
    
   
}


