package app.infrastructure.mapper.data.Impl;

import app.datalayer.entity.ClientEntity;
import app.datalayer.entity.TicketEntity;
import app.domain.model.Ticket;
import app.domain.model.TicketStatus;
import app.infrastructure.mapper.data.BasePersistenceMapper;
import org.springframework.stereotype.Component;

@Component
public class TicketPersistenceMapper implements BasePersistenceMapper<Ticket, TicketEntity> {

    @Override
    public TicketEntity toEntity(Ticket domain) {
        if (domain == null) {
            return null;
        }
        if (domain.getClientId() == null) {
            return null;
        }
        ClientEntity clientEntity = new ClientEntity();
        clientEntity.setId(domain.getClientId());
        return new TicketEntity(
                domain.getId(),
                domain.getTitle(),
                domain.getDescription(),
                domain.getStatus().toString(),
                clientEntity,
                domain.getCreatedAt(),
                domain.getUpdatedAt()
        );
    }

    @Override
    public Ticket toDomainFromEntity(TicketEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Ticket(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getClient().getId(),
                TicketStatus.valueOf(entity.getStatus()),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
