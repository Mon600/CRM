package app.application.mapper.base;

import app.domain.model.base.BaseUserModel;
import org.mapstruct.Mapping;

public interface UserResultMapper <T extends BaseUserModel, R extends Record> {
    @Mapping(target = "phone", source = "phoneNumber")
    R toResult(T domain);
}