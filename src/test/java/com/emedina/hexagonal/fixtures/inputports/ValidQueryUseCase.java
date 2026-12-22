package com.emedina.hexagonal.fixtures.inputports;

import com.emedina.architecturekernel.application.annotation.UseCase;
import com.emedina.architecturekernel.query.core.QueryHandler;

/**
 * A valid input port that extends QueryHandler with a Query type.
 */
@UseCase
public interface ValidQueryUseCase extends QueryHandler<Throwable, String, SampleQuery> {

}
