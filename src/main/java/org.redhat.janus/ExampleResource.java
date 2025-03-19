package org.redhat.janus;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.HEAD;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;


@Path("/shadow")
public class ExampleResource {

    @POST
    @Produces(MediaType.TEXT_PLAIN)
    public String door(String data) {
        System.out.println(data);
        return "";
    }

    @HEAD
    @Produces(MediaType.TEXT_PLAIN)
    public String test() {
        System.out.println("test called");
        return "This is it!";
    }
}
