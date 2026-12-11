package app.application.mapper.client;

import app.application.cases.user.results.BaseUserResult;
import app.application.cases.user.results.ClientResult;
import app.application.mapper.base.UserResultMapper;
import app.application.mapper.config.ApplicationMapperConfig;
import app.domain.model.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = ApplicationMapperConfig.class)
public interface ClientResultMapper extends UserResultMapper<Client, ClientResult> {

    @Override
    @Mapping(target = "userResult", source = ".")
    ClientResult toResult(Client domain);

    @Mapping(source = "phoneNumber", target = "phone")
    BaseUserResult toBaseUserResult(Client client);
}