package app.web.controller;


import app.domain.service.Impl.TicketServiceImpl;
import app.infrastructure.mapper.web.Impl.TicketWebMapper;
import app.web.dto.request.TicketEditRequest;
import app.web.dto.request.TicketRequest;
import app.web.dto.response.BaseResponse;
import app.web.dto.response.TicketResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tickets")
@AllArgsConstructor
public class TicketController {
    private final TicketServiceImpl ticketService;
    private final TicketWebMapper ticketWebMapper;

    //=====POST=====

    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<BaseResponse> add(@RequestBody @Valid TicketRequest request) {
        UUID createdId = ticketService.add(ticketWebMapper.toDomainFromDto(request));

        URI location = MvcUriComponentsBuilder
                .fromMethodName(TicketController.class, "get", createdId)
                .build()
                .toUri();

        return ResponseEntity
                .created(location)
                .body(
                        new BaseResponse(
                                HttpStatus.CREATED.value(),
                                "Тикет успешно созан",
                                LocalDateTime.now()
                        )
                );
    }

    //=====GET=====

    @GetMapping("/{uuid}")
    @ResponseStatus(HttpStatus.OK)
    public TicketResponse get(@PathVariable String uuid) {
        return ticketWebMapper.toDto(ticketService.get(UUID.fromString(uuid)));
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<TicketResponse> getByUserId(@RequestParam String clientId) {
        return ticketService.getByClientId(UUID.fromString(clientId)).stream()
                .map(ticketWebMapper::toDto)
                .toList();
    }

    //=====PATCH=====

    @PatchMapping("/edit/{uuid}")
    @ResponseStatus(HttpStatus.OK)
    public TicketResponse edit(@PathVariable String uuid, @RequestBody TicketEditRequest request) {
        return ticketWebMapper.toDto(
                ticketService.edit(
                        UUID.fromString(uuid),
                        ticketWebMapper.toDomainFromDto(request)
                )
        );
    }

    //=====DELETE=====

    @DeleteMapping("/delete/{uuid}")
    @ResponseStatus(HttpStatus.OK)
    public TicketResponse delete(@PathVariable String uuid) {
        return ticketWebMapper.toDto(ticketService.delete(UUID.fromString(uuid)));
    }
}
