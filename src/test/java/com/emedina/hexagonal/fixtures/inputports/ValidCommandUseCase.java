package com.emedina.hexagonal.fixtures.inputports;

import com.emedina.architecturekernel.application.annotation.UseCase;
import com.emedina.architecturekernel.command.core.CommandHandler;

/**
 * A valid input port that extends CommandHandler with a Command type.
 */
@UseCase
public interface ValidCommandUseCase extends CommandHandler<Throwable, SampleCommand> {

}
