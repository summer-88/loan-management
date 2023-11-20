package com.lipalater.loan.api.version;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.io.Serial;
import java.io.Serializable;

/**
 * Api-Version configure
 */
@Data
@ConfigurationProperties(prefix = "api.version")
public class ApiVersionProperties implements Serializable {

    @Serial
    private static final long serialVersionUID = -768099913679630714L;

    /**
     * Ways to implement multiple versions
     */
    private Type type = Type.URI;

    /**
     * URI address prefix, for example: /api
     */
    private String uriPrefix;

    /**
     * Location of the URI
     */
    private UriLocation uriLocation = UriLocation.BEGIN;

    /**
     * Version Request Header Name
     */
    private String header = "X-API-VERSION";

    /**
     * Version Request Parameter Name
     */
    private String param = "api_version";

    public enum Type {
        /**
         * URI path
         */
        URI,
        /**
         * request header
         */
        HEADER,
        /**
         * request parameter
         */
        PARAM;
    }

    public enum UriLocation {
        BEGIN, END
    }
}
