package com.soa.labwork.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.InputStream;

@Path("/")
public class SwaggerUiResource {

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response getSwaggerUi() {
        
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("swagger-ui.html");
        
        if (inputStream == null) {
            
            String html = generateSwaggerUiHtml();
            return Response.ok(html)
                    .type(MediaType.TEXT_HTML)
                    .build();
        }
        
        try {
            StringBuilder sb = new StringBuilder();
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                sb.append(new String(buffer, 0, bytesRead));
            }
            inputStream.close();
            return Response.ok(sb.toString())
                    .type(MediaType.TEXT_HTML)
                    .build();
        } catch (Exception e) {
            
            String html = generateSwaggerUiHtml();
            return Response.ok(html)
                    .type(MediaType.TEXT_HTML)
                    .build();
        }
    }

    private String generateSwaggerUiHtml() {
        return "<!DOCTYPE html>\n" +
                "<html lang=\"ru\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <title>LabWork Management API - Swagger UI</title>\n" +
                "    <link rel=\"stylesheet\" type=\"text/css\" href=\"https://unpkg.com/swagger-ui-dist@5.9.0/swagger-ui.css\" />\n" +
                "    <style>\n" +
                "        html { box-sizing: border-box; overflow: -moz-scrollbars-vertical; overflow-y: scroll; }\n" +
                "        *, *:before, *:after { box-sizing: inherit; }\n" +
                "        body { margin: 0; background: #fafafa; }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div id=\"swagger-ui\"></div>\n" +
                "    <script src=\"https://unpkg.com/swagger-ui-dist@5.9.0/swagger-ui-bundle.js\"></script>\n" +
                "    <script src=\"https://unpkg.com/swagger-ui-dist@5.9.0/swagger-ui-standalone-preset.js\"></script>\n" +
                "    <script>\n" +
                "        window.onload = function() {\n" +
                "            const ui = SwaggerUIBundle({\n" +
                "                url: \"/api/openapi.yaml\",\n" +
                "                dom_id: '#swagger-ui',\n" +
                "                deepLinking: true,\n" +
                "                presets: [\n" +
                "                    SwaggerUIBundle.presets.apis,\n" +
                "                    SwaggerUIStandalonePreset\n" +
                "                ],\n" +
                "                plugins: [\n" +
                "                    SwaggerUIBundle.plugins.DownloadUrl\n" +
                "                ],\n" +
                "                layout: \"StandaloneLayout\",\n" +
                "                validatorUrl: null\n" +
                "            });\n" +
                "        };\n" +
                "    </script>\n" +
                "</body>\n" +
                "</html>";
    }
}
