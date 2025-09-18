package eu.simpl.playground.outcomelab;

import eu.europa.ec.simpl.securityattributesprovider.services.ErrorOutput;
import eu.simpl.playground.outcomelab.ExampleService.UpdateKo.IdentityAttributeNotFound;
import java.util.UUID;

public class ExampleService {
    class UpdateOk {

    }
    sealed interface UpdateKo extends ErrorOutput {

        record IdentityAttributeNotFound(UUID id) implements UpdateKo {}
        record IdentityAttributeCodeAlreadyExists(UUID id) implements UpdateKo {}
    }
    public Outcome<UpdateOk, UpdateKo> update() {

        var pippo = false;

        if (!pippo) {
            return Outcome.failure(new IdentityAttributeNotFound(UUID.randomUUID()));
        }

        return Outcome.success(new UpdateOk());
    }




}
