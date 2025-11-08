package br.com.postech.resource;

import br.com.postech.feedback.model.Feedback;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Path("/feedback")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FeedbackResource {

    @POST
    @Transactional
    public Response criarFeedback(Feedback feedback) {
        feedback.persist();
        URI location = URI.create("/feedback/" + feedback.id);

        if (feedback.urgente) {
            try {
                HttpClient client = HttpClient.newHttpClient();

                String json = String.format(
                        "{\"idAluno\": \"%s\", \"idAula\": \"%s\", \"nota\": %d, \"comentario\": \"%s\"}",
                        feedback.idAluno, feedback.idAula, feedback.nota, feedback.comentario
                );

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("https://southamerica-east1-fiap-477223.cloudfunctions.net/notificarUrgente"))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(json))
                        .build();

                client.sendAsync(request, HttpResponse.BodyHandlers.ofString());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return Response.created(location).entity(feedback).build();
    }

    @GET
    public Response listarFeedbacks() {
        return Response.ok(Feedback.listAll()).build();
    }

    @GET
    @Path("/relatorio/media")
    @RolesAllowed("admin")
    public Response getMediaAvaliacoes() {
        java.util.List<Feedback> feedbacks = Feedback.listAll();

        double media = feedbacks.stream()
                .mapToInt(f -> f.nota)
                .average()
                .orElse(0.0);

        return Response.ok(media).build();
    }

    @GET
    @Path("/relatorio/aluno/{idAluno}")
    @RolesAllowed({ "admin", "aluno" })
    public Response getMediaPorAluno(@PathParam("idAluno") String idAluno) {
        java.util.List<Feedback> feedbacksDoAluno = Feedback.list("idAluno", idAluno);

        double media = feedbacksDoAluno.stream()
                .mapToInt(f -> f.nota)
                .average()
                .orElse(0.0);

        return Response.ok(media).build();
    }

    @GET
    @Path("/relatorio/recorrente")
    @RolesAllowed("admin")
    public Response getComentarioRecorrente() {
        java.util.List<Feedback> feedbacks = Feedback.listAll();

        Optional<Map.Entry<String, Long>> comentarioRecorrente = feedbacks.stream()
                .map(f -> f.comentario)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue());

        String resultado = comentarioRecorrente.map(Map.Entry::getKey).orElse("N/A");

        return Response.ok(resultado).build();
    }
}