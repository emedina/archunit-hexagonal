package com.emedina.hexagonal.fixtures.queries;

import com.emedina.architecturekernel.query.Query;
import io.vavr.control.Either;

/**
 * A valid query fixture that follows all the rules:
 * - Implements Query interface
 * - Has a public static validateThenCreate method returning Either<?, ValidQuery>
 * - Does not have a public default constructor
 */
public class ValidQuery implements Query {

    private final String id;

    private ValidQuery(final String id) {
        this.id = id;
    }

    public static Either<String, ValidQuery> validateThenCreate(final String id) {
        if (id == null || id.isBlank()) {
            return Either.left("ID cannot be null or blank");
        }
        return Either.right(new ValidQuery(id));
    }

    public String getId() {
        return id;
    }

}
