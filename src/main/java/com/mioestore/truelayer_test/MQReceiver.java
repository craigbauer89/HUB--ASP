package com.mioestore.truelayer_test;

import com.azure.messaging.servicebus.*;
import com.azure.identity.ClientSecretCredential;
import com.azure.identity.ClientSecretCredentialBuilder;

public class MQReceiver {

    private final ServiceBusReceiverClient receiverClient;

    public MQReceiver(String fullyQualifiedNamespace, String queueName,
                                           String tenantId, String clientId, String clientSecret) {
        ClientSecretCredential credential = new ClientSecretCredentialBuilder()
                .tenantId(tenantId)// if internal can get this from String tenantId = System.getenv("AZURE_TENANT_ID");
                .clientId(clientId)
                .clientSecret(clientSecret)
                .build();

        ServiceBusClientBuilder builder = new ServiceBusClientBuilder()
                .credential(fullyQualifiedNamespace, credential);

        this.receiverClient = builder.receiver()
                .queueName(queueName)
                .buildClient();
    }
    
 //.NET example bekow (Java + Spring + Maven)  is saem as  (C# + .NET)
    
    //Authentication
    //var credentials = new ClientSecretCredential(tenantId, clientId, clientSecret); 
    
    //ServiceBus connection
    //var fullyQualifiedNamespace = $"{serviceBusNamespace}.servicebus.windows.net"; 
    //var serviceBusClient = new ServiceBusClient(fullyQualifiedNamespace, credentials); 
   
    //Get message 
    //var receiver = serviceBusClient.CreateReceiver(queueName); 
    //var message = await receiver.ReceiveMessageAsync();

    public void receiveAndProcess() {
        receiverClient.receiveMessages(10).forEach(message -> {
            System.out.println("Received XML:\n" + message.getBody().toString());
            // process XML as needed
            receiverClient.complete(message); // mark message as processed
        });
    }

    public void close() {
        receiverClient.close();
    }
}
