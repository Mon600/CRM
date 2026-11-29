package app.domain.service.Impl;

import app.datalayer.entity.TicketEntity;
import app.datalayer.repository.TicketRepository;
import app.domain.exceptions.NotFoundException;
import app.domain.model.Ticket;
import app.domain.service.CrudService;
import app.infrastructure.mapper.data.Impl.TicketPersistenceMapper;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class TicketServiceImpl implements CrudService<Ticket> {
    private final TicketRepository ticketRepository;
    private final TicketPersistenceMapper ticketPersistenceMapper;

    @Override
    @Transactional(rollbackOn = Exception.class)
    public UUID add(Ticket ticket) {
        TicketEntity ticketEntity = ticketPersistenceMapper.toEntity(ticket);
        TicketEntity savedEntity = ticketRepository.save(ticketEntity);
        return savedEntity.getId();
    }

    @Override
    public Ticket get(UUID uuid) {
        TicketEntity ticketEntity = ticketRepository.findById(uuid)
                .orElseThrow(() -> new NotFoundException("Ticket not found"));
        return ticketPersistenceMapper.toDomainFromEntity(ticketEntity);
    }

    public List<Ticket> getByClientId(UUID clientId) {
        return ticketRepository.findAllByClientId(clientId).stream()
                .map(ticketPersistenceMapper::toDomainFromEntity)
                .toList();
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public Ticket edit(UUID uuid, Ticket ticket) {
        TicketEntity ticketEntity = ticketRepository.findById(uuid)
                .orElseThrow(() -> new NotFoundException("Ticket not found"));
        ticketEntity.setTitle(ticket.getTitle());
        ticketEntity.setDescription(ticket.getDescription());
        ticketEntity.setStatus(ticket.getStatus().toString());
        TicketEntity savedEntity = ticketRepository.save(ticketEntity);
        return ticketPersistenceMapper.toDomainFromEntity(savedEntity);
    }

    @Override
    public Ticket delete(UUID uuid) {
        TicketEntity ticketEntity = ticketRepository.findById(uuid)
                .orElseThrow(() -> new NotFoundException("Ticket not found"));
        ticketRepository.delete(ticketEntity);
        return ticketPersistenceMapper.toDomainFromEntity(ticketEntity);
    }
}
