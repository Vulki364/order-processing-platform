package com.example.orderservice.grpc;

import com.example.inventoryservice.grpc.InventoryProto;
import com.example.inventoryservice.grpc.InventoryServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.stereotype.Component;

@Component
public class InventoryGrpcClient {

    public boolean reserveProduct(String productId, int quantity) {
        // временно просто возвращаем true
        return true;
    }
}
