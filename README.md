# Crack the Header Code: GZIP Compression and HTTP Filters with Quarkus

-> Blog : https://www.the-main-thread.com/p/quarkus-http-gzip-compression-filters?utm_source=publication-search

## Info

Learn how to inspect, manipulate, and optimize HTTP traffic in your Java REST APIs using Quarkus and custom filters.
HTTP headers are the quiet diplomats of every web exchange. They tell the client what’s coming, describe the server’s mood,
and even ask the browser to behave a certain way. In Quarkus, headers aren’t just metadata, they’re tools you can inspect,
inject, and manipulate to make your APIs smarter and faster.

### Http Headers

+ HTTP headers are key-value pairs of strings sent with every HTTP request and response. They provide metadata about the message, such as:
    + `Content-Type` - The media type of the resource (e.g., application/json, text/html)
    + `Content-Length` -The size of the response body in bytes
    + `Cache-Control` - Directives for caching mechanisms in both clients and proxies.
    + `Authorization` - Credentials for authenticating the client with the server
    + `Accept-Encoding` - Informs the server which content encoding (compression algorithm) the client can understand

## Links
+ https://quarkus.io/guides/rest?utm_source=substack&utm_medium=email#accessing-context-objects


## Compression

The body of an HTTP response is not compressed by default. You can enable the HTTP compression support by adding a property to the application.properties file 
like shown below or you can annotate your methode with @io.quarkus.vertx.http.Compressed.

````properties
quarkus.http.enable-compression=true
quarkus.http.compress-media-types=application/json
````
### Manual Compression

+ While the configuration property is convenient, there are times when you need more control over the compression logic. For instance, you might want to:
  + Compress different content types with varying logic
  + Implement a different compression algorithm
  + Add custom logging or metrics around your compressed responses
