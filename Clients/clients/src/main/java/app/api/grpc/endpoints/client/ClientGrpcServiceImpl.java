package app.api.grpc.endpoints.client;


import app.api.grpc.mapper.ClientGrpcMapper;
import app.api.grpc.support.ContextHelper;
import app.application.cases.user.base.UserCases;
import app.application.cases.user.results.ClientResult;
import app.domain.model.Client;
import app.generated.*;
import com.google.protobuf.Empty;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.UUID;

@GrpcService
@AllArgsConstructor
public class ClientGrpcServiceImpl extends ClientServiceGrpc.ClientServiceImplBase {
    private final UserCases<Client, ClientResult> userCases;
    private final ClientGrpcMapper mapper;


    @Override
    public void getMe(Empty request, StreamObserver<ClientDataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(
            mapper.toProto(
                userCases.getUserByID(uuid)
            )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void getById(IdRequest request, StreamObserver<ClientDataResponse> responseObserver) {
        responseObserver.onNext(
                mapper.toProto(
                        userCases.getUserByID(
                                UUID.fromString(request.getUuid())
                        )
                )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void getByEmail(EmailRequest request, StreamObserver<ClientDataResponse> responseObserver) {
        responseObserver.onNext(
            mapper.toProto(
                userCases.getUserByEmail(request.getEmail())
            )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void edit(DataRequest request, StreamObserver<ClientDataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(
                mapper.toProto(
                        userCases.editUser(
                                mapper.toEditCommand(uuid,request)
                        )
                )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void delete(Empty request, StreamObserver<ClientDataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(mapper.toProto(userCases.deleteUser(uuid)));
        responseObserver.onCompleted();
    }
}