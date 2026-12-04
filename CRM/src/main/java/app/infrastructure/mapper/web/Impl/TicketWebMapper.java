package app.infrastructure.mapper.web.Impl;

import app.domain.model.Client;
import app.domain.model.ProblemType;
import app.domain.model.Ticket;
import app.infrastructure.mapper.web.BaseWebMapper;
import app.web.dto.request.TicketEditRequest;
import app.web.dto.request.TicketRequest;
import app.web.dto.response.TicketResponse;
import org.springframework.stereotype.Component;

@Component
public class TicketWebMapper implements BaseWebMapper<Ticket, TicketRequest, TicketResponse> {

    @Override
    public Ticket toDomainFromDto(TicketRequest requestDto) {
        if (requestDto == null) {
            return null;
        }
        return new Ticket(requestDto.title(), requestDto.description(), requestDto.clientId());
    }

    public Ticket toDomainFromDto(TicketEditRequest requestDto) {
        if (requestDto == null) {
            return null;
        }
        return new Ticket(requestDto.title(), requestDto.description(), ProblemType.valueOf(requestDto.problemType()));
    }

    @Override
    public TicketResponse toDto(Ticket domain) {
        if (domain == null) {
            return null;
        }
        if (domain.getClientId() == null) {
            return null;
        }
        return new TicketResponse(
                domain.getId(),
                domain.getTitle(),
                domain.getDescription(),
                domain.getStatus().toString(),
                domain.getClientId(),
                domain.getCreatedAt(),
                domain.getUpdatedAt()
        );
    }
}
