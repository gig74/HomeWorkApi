package ru.productstar.api.rmi;

import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.rmi.Remote;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

@Component
public class RmiPreDestroy {
    @Autowired
    private Registry rmiRegistry;

    @Autowired
    private Remote rmiStub;

    @PreDestroy
    public void cleanup() {
        System.out.println("Cleaning up RMI...");
        try {
            if (rmiStub != null) {
                UnicastRemoteObject.unexportObject(rmiStub, true);
                System.out.println("Stub unexported");
            }
        } catch (Exception e) {
            System.err.println("Error unexporting stub: " + e.getMessage());
        }

        try {
            if (rmiRegistry != null) {
                UnicastRemoteObject.unexportObject(rmiRegistry, true);
                System.out.println("Registry unexported");
            }
        } catch (Exception e) {
            System.err.println("Error unexporting registry: " + e.getMessage());
        }
    }
}
