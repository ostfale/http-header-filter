package de.ostfale.qk;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;
import java.io.IOException;

/**
 *   The GzipResponseFilter:
 *   - @Provider: This annotation tells Quarkus that this class is a JAX-RS provider and should be registered automatically
 *   - ContainerResponseFilter: This interface defines the filter method, which is executed for every response
 *   - filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext)
 *      - We first check the Accept-Encoding header from the client's request to see if it supports GZIP
 *      - We also check if the response isn't already encoded
 *      - If GZIP is supported and the response has a body (hasEntity()), we add the Content-Encoding: gzip header
 *      - The core of the logic is wrapping the original response's OutputStream with a GZIPOutputStream.
 *        This will compress the data on the fly as it's being written to the client
 */

@Provider
public class GzipResponseFilter implements ContainerResponseFilter {

    @Override
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) throws IOException {
        String acceptEncoding = requestContext.getHeaderString("Accept-Encoding");
        if (acceptEncoding != null && acceptEncoding.contains("gzip")) {
            if (responseContext.getHeaders().containsKey("Content-Encoding")) return;
            if (responseContext.hasEntity()) {
                responseContext.getHeaders().putSingle("Content-Encoding", "gzip");
                responseContext.setEntityStream(new GZIPOutputStreamWrapper(responseContext.getEntityStream()));
            }
        }
    }
}
