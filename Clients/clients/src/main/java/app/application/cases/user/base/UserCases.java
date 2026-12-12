package app.application.cases.user.base;

import app.application.cases.user.commands.EditCommand;
import app.application.mapper.base.UserCommandMapper;
import app.application.mapper.base.UserResultMapper;
import app.domain.model.base.BaseUserModel;
import app.domain.service.base.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 *
 * @param <T> - User domain type
 * @param <R> - Result type
 */

@RequiredArgsConstructor
public class UserCases <T extends BaseUserModel, R extends Record>{
    private final UserService<T> userService;
    private final UserResultMapper<T, R> userResultMapper;
    private final UserCommandMapper<T> userCommandMapper;


    @Transactional(rollbackFor = Exception.class, readOnly = true)
    public R getUserByID(UUID id) {
        return userResultMapper.toResult(
                userService.get(id)
        );
    }

    @Transactional(rollbackFor = Exception.class, readOnly = true)
    public R getUserByEmail(String email) {
        return userResultMapper.toResult(
                userService.getByEmail(email)
        );
    }

    @Transactional(rollbackFor = Exception.class)
    public R editUser(EditCommand command) {
        return userResultMapper.toResult(
                userService.edit(
                        command.id(),
                        userCommandMapper.fromEdit(command)
                )
        );
    }

    @Transactional(rollbackFor = Exception.class)
    public R deleteUser(UUID id) {
        return userResultMapper.toResult(
                userService.delete(id)
        );
    }
}