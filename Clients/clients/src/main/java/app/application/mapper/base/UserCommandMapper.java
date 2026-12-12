package app.application.mapper.base;

import app.application.cases.user.commands.EditCommand;
import app.application.cases.auth.commands.RegisterCommand;
import app.domain.model.base.BaseUserModel;

public interface UserCommandMapper<T extends BaseUserModel> {
    T fromRegister(RegisterCommand command);
    T fromEdit(EditCommand command);
}