package eu.simpl.playground.outcomelab;

import eu.europa.ec.simpl.securityattributesprovider.services.ErrorOutput;import java.util.NoSuchElementException;

interface Outcome<S, E extends ErrorOutput> {
    boolean isSuccess();
    S get();
    boolean isError();
    E getError();

    static <S, E extends ErrorOutput> Outcome<S,E> success(S success) {
        return new SuccessOutcome<>(success);
    }

    static <R, E extends ErrorOutput> Outcome<R,E> failure(E failure) {
        return new ErrorOutcome<>(failure);
    }

    final class SuccessOutcome<S, E extends ErrorOutput> implements Outcome<S, E> {
        private final S successOutcome;

        private SuccessOutcome(S successOutcome) {
            this.successOutcome = successOutcome;
        }

        public S get() {
            return successOutcome;
        }


        @Override
        public boolean isSuccess() {
            return true;
        }

        @Override
        public boolean isError() {
            return false;
        }

        @Override
        public E getError() {
            throw new NoSuchElementException("error() on success");
        }
    }

    final class ErrorOutcome<S, E extends ErrorOutput> implements Outcome<S, E> {
        private final E errorOutcome;

        private ErrorOutcome(E successOutcome) {
            this.errorOutcome = successOutcome;
        }

        public S get() {
            throw new NoSuchElementException("no success on error");
        }

        @Override
        public boolean isSuccess() {
            return false;
        }

        @Override
        public boolean isError() {
            return true;
        }

        @Override
        public E getError() {
            throw new NoSuchElementException("error() on success");
        }
    }
}
