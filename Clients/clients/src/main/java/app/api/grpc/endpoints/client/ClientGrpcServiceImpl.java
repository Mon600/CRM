package app.api.grpc.endpoints.client;


import app.api.grpc.endpoints.base.UserGrpcService;
import app.api.grpc.mapper.base.BaseUserGrpcMapper;
import app.application.cases.user.base.UserCases;
import app.application.cases.user.results.ClientResult;
import app.domain.model.Client;
import app.generated.*;
import com.google.protobuf.Empty;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class ClientGrpcServiceImpl extends ClientServiceGrpc.ClientServiceImplBase {
    private final UserGrpcService<Client, ClientResult, ClientDataResponse> userGrpcService;

    public ClientGrpcServiceImpl(
            UserCases<Client, ClientResult> userCases,
            BaseUserGrpcMapper<ClientResult, ClientDataResponse> mapper) {
        this.userGrpcService = new UserGrpcService<>(userCases, mapper);
    }

    @Override
    public void getMe(Empty request, StreamObserver<ClientDataResponse> responseObserver) {
        userGrpcService.getMe(request, responseObserver);
    }

    @Override
    public void getById(IdRequest request, StreamObserver<ClientDataResponse> responseObserver) {
        userGrpcService.getById(request, responseObserver);
    }

    @Override
    public void getByEmail(EmailRequest request, StreamObserver<ClientDataResponse> responseObserver) {
        userGrpcService.getByEmail(request, responseObserver);
    }

    @Override
    public void edit(DataRequest request, StreamObserver<ClientDataResponse> responseObserver) {
        userGrpcService.edit(request, responseObserver);
    }

    @Override
    public void delete(Empty request, StreamObserver<ClientDataResponse> responseObserver) {
        userGrpcService.delete(request, responseObserver);
    }
}