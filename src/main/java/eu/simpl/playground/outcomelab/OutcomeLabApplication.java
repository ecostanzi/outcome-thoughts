package eu.simpl.playground.outcomelab;

import eu.simpl.playground.outcomelab.ExampleService.UpdateKo;
import eu.simpl.playground.outcomelab.ExampleService.UpdateKo.IdentityAttributeNotFound;
import eu.simpl.playground.outcomelab.ExampleService.UpdateOk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public class OutcomeLabApplication {

    public static void main(String[] args) {
        Outcome<UpdateOk, UpdateKo> update = new ExampleService().update();
        if (update.isSuccess()) {
            System.out.println("Successfully updated");
            return;
        }

        switch (update.getError()) {
            case UpdateKo.IdentityAttributeCodeAlreadyExists identityAttributeCodeAlreadyExists -> {
                System.out.println("nooo 2");
            }
            case IdentityAttributeNotFound identityAttributeNotFound -> {
                System.out.println("nooo 1");
            }
        }


    }

}
