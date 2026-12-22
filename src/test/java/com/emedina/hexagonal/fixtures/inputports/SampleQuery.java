package com.emedina.hexagonal.fixtures.inputports;

import com.emedina.architecturekernel.query.Query;

/**
 * A sample query for testing input port generic type validation.
 */
public record SampleQuery(String id) implements Query {

}
