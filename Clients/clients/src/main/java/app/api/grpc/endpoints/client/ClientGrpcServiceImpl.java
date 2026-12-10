package app.api.grpc.endpoints.client;


import app.domain.service.impl.client.ClientService;
import app.generated.*;
import app.api.grpc.mapper.ClientGrpcMapper;
import app.api.grpc.support.ContextHelper;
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
    public void getById(IdRequest request, StreamObserver<ClientDataResponse> responseObserver) {
        ClientDataResponse clientDataResponse = clientGrpcMapper.toProto(
                clientService.get(
                        UUID.fromString(request.getUuid())
                )
        );
        responseObserver.onNext(clientDataResponse);
        responseObserver.onCompleted();
    }

    @Override
    public void getByEmail(EmailRequest request, StreamObserver<ClientDataResponse> responseObserver) {
        responseObserver.onNext(
            clientGrpcMapper.toProto(
                clientService.getByEmail(request.getEmail())
            )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void edit(DataRequest request, StreamObserver<ClientDataResponse> responseObserver) {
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
    public void delete(Empty request, StreamObserver<ClientDataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(
            clientGrpcMapper.toProto(
                clientService.delete(uuid)
            )
        );
        responseObserver.onCompleted();
    }
}