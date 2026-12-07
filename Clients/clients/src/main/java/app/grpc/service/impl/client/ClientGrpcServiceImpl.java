package app.grpc.service.impl.client;


import app.domain.service.impl.ClientService;
import app.generated.*;
import app.infrastructure.mapper.grpc.ClientGrpcMapper;
import app.util.ContextHelper;
import com.google.protobuf.Empty;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.UUID;

@GrpcService
@AllArgsConstructor
public class ClientGrpcServiceImpl extends ClientServiceGrpc.ClientServiceImplBase {
    private final ClientService clientService;
    private final ClientGrpcMapper clientGrpcMapper;


    @Override
    public void getMe(Empty request, StreamObserver<ClientDataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(
            clientGrpcMapper.toProto(
                clientService.get(uuid)
            )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void getByEmail(EmailMessage request, StreamObserver<ClientDataResponse> responseObserver) {
        responseObserver.onNext(
            clientGrpcMapper.toProto(
                clientService.getByEmail(request.getEmail())
            )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void editClient(DataMessage request, StreamObserver<ClientDataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(
            clientGrpcMapper.toProto(
                clientService.edit(
                    uuid,
                    clientGrpcMapper.toDomain(request)
                )
            )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void deleteClient(Empty request, StreamObserver<ClientDataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(
            clientGrpcMapper.toProto(
                clientService.delete(uuid)
            )
        );
        responseObserver.onCompleted();
    }
}
