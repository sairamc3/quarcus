package org.acme;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GreetingResourceService {
    
    public String getMessage(){
        return "Hello from Service of Quarkus!";
    }
}
