package app.domain.model;

import app.domain.model.base.BaseUserModel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;


@Getter
@Setter
@SuperBuilder
public class Client extends BaseUserModel {
    private LocalDateTime lastConsult;
}
