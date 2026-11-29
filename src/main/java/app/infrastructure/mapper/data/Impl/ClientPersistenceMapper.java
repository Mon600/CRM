package app.infrastructure.mapper.data.Impl;

import app.datalayer.entity.ClientEntity;
import app.datalayer.entity.TicketEntity;
import app.domain.model.Client;
import app.domain.model.Ticket;
import app.infrastructure.mapper.data.BasePersistenceMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;


@Component
public class ClientPersistenceMapper implements BasePersistenceMapper<Client, ClientEntity> {
    TicketPersistenceMapper ticketPersistenceMapper;

    @Override
    public ClientEntity toEntity(Client domain) {
        if (domain == null) {
            return null;
        }
        List<TicketEntity> tickets = domain.getTickets().stream()
                .map(uuid -> {
                    TicketEntity entity = new TicketEntity();
                    entity.setId(uuid);
                    return entity;
                })
                .toList();

        return new ClientEntity(
                domain.getId(),
                domain.getName(),
                domain.getSurname(),
                domain.getEmail(),
                domain.getPhoneNumber(),
                tickets,
                domain.getLastConsult(),
                domain.getCreatedAt(),
                domain.getUpdatedAt()
        );
    }

    @Override
    public Client toDomainFromEntity(ClientEntity entity) {
        if (entity == null) {
            return null;
        }
        List<UUID> tickets = entity.getTickets().stream().map(TicketEntity::getId).toList();
        return new Client(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getPhoneNumber(),
                tickets,
                entity.getLastConsult(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }


}
