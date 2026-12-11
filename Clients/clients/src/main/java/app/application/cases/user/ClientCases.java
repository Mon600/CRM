package app.application.cases.user;

import app.application.cases.user.base.UserCases;
import app.application.cases.user.results.ClientResult;
import app.application.mapper.client.ClientCommandMapper;
import app.application.mapper.client.ClientResultMapper;
import app.domain.model.Client;
import app.domain.service.base.UserService;
import org.springframework.stereotype.Service;

@Service("ClientCases")
public class ClientCases extends UserCases<Client, ClientResult> {
    public ClientCases(
            UserService<Client> service,
            ClientResultMapper resultMapper,
            ClientCommandMapper commandMapper
    ) {
        super(service, resultMapper, commandMapper);
    }
}