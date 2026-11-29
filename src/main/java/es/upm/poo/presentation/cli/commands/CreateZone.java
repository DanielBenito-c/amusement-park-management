package es.upm.poo.presentation.cli.commands;

import es.upm.poo.data.model.Zone;
import es.upm.poo.presentation.cli.Command;
import es.upm.poo.presentation.cli.CommandParams;
import es.upm.poo.presentation.view.View;
import es.upm.poo.services.ZoneService;

import java.util.List;

public class CreateZone implements Command {
    private final View view;
    private final ZoneService zoneService;

    public CreateZone(View view, ZoneService zoneService) {
        this.view = view;
        this.zoneService = zoneService;
    }

    @Override
    public String name() {
        return "create-zone";
    }

    @Override
    public List<String> obligatoryParams() {
        return List.of("parkId", "name", "theme");
    }

    @Override
    public List<String> optionalParams() {
        return List.of();
    }

    @Override
    public String helpMessage() {
        return "Se crea una zona en un parque";
    }

    @Override
    public void execute(CommandParams params) {
        Zone createdZone = this.zoneService.addZone(params.getLong(0),
                params.getString(1), params.getString(2));
        this.view.showItem(createdZone);
    }
}
