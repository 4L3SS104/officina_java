package officina.database.web;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import officina.database.persistence.entity.Repair;
import officina.database.service.RepairService;

import java.util.List;

@Path("/repairs")
public class RepairResource {

    private final RepairService repairService;

    public RepairResource(RepairService repairService) {
        this.repairService = repairService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response showPresent() {
        List<Repair> repairs = repairService.findPresent();
        return Response.ok(repairs).build();
    }
}
