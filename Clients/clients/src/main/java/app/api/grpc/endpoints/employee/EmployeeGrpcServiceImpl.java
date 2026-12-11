package app.api.grpc.endpoints.employee;


import app.api.grpc.mapper.EmployeeGrpcMapper;
import app.api.grpc.support.ContextHelper;
import app.application.cases.user.base.UserCases;
import app.application.cases.user.results.BaseUserResult;
import app.domain.model.Employee;
import app.generated.*;
import com.google.protobuf.Empty;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.UUID;

@GrpcService
@AllArgsConstructor
public class EmployeeGrpcServiceImpl extends EmployeeServiceGrpc.EmployeeServiceImplBase {
    private final UserCases<Employee, BaseUserResult> userCases;
    private final EmployeeGrpcMapper mapper;

    @Override
    public void getMe(Empty request, StreamObserver<DataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(
                mapper.toProto(
                        userCases.getUserByID(uuid)
                )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void getById(IdRequest request, StreamObserver<DataResponse> responseObserver) {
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
    public void getByEmail(EmailRequest request, StreamObserver<DataResponse> responseObserver) {
        responseObserver.onNext(
                mapper.toProto(
                        userCases.getUserByEmail(request.getEmail())
                )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void edit(DataRequest request, StreamObserver<DataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(
                mapper.toProto(
                        userCases.editUser(
                                mapper.toEditCommand(uuid, request)
                        )
                )

        );
        responseObserver.onCompleted();
    }

    @Override
    public void delete(Empty request, StreamObserver<DataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(
                mapper.toProto(
                        userCases.deleteUser(uuid)
                )
        );
        responseObserver.onCompleted();
    }
}