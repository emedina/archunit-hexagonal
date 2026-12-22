package com.emedina.hexagonal.fixtures.commands;

import com.emedina.architecturekernel.command.Command;
import io.vavr.control.Either;

/**
 * A valid command fixture that follows all the rules:
 * - Implements Command interface
 * - Has a public static validateThenCreate method returning Either<?, ValidCommand>
 * - Does not have a public default constructor
 */
public class ValidCommand implements Command {

    private final String value;

    private ValidCommand(final String value) {
        this.value = value;
    }

    public static Either<String, ValidCommand> validateThenCreate(final String value) {
        if (value == null || value.isBlank()) {
            return Either.left("Value cannot be null or blank");
        }
        return Either.right(new ValidCommand(value));
    }

    public String getValue() {
        return value;
    }

}
