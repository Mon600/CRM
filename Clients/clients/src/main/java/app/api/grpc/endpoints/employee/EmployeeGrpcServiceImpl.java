package app.api.grpc.endpoints.employee;


import app.domain.service.impl.employee.EmployeeService;
import app.generated.*;
import app.api.grpc.mapper.EmployeeGrpcMapper;
import app.api.grpc.support.ContextHelper;
import com.google.protobuf.Empty;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.UUID;

@GrpcService
@AllArgsConstructor
public class EmployeeGrpcServiceImpl extends EmployeeServiceGrpc.EmployeeServiceImplBase {
    private final EmployeeService employeeService;
    private final EmployeeGrpcMapper employeeGrpcMapper;

    @Override
    public void getMe(Empty request, StreamObserver<DataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(
                employeeGrpcMapper.toProto(
                        employeeService.get(uuid)
                )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void getById(IdRequest request, StreamObserver<DataResponse> responseObserver) {
        DataResponse employeeDataResponse = employeeGrpcMapper.toProto(
                employeeService.get(
                        UUID.fromString(request.getUuid())
                )
        );
        responseObserver.onNext(employeeDataResponse);
        responseObserver.onCompleted();
    }

    @Override
    public void getByEmail(EmailRequest request, StreamObserver<DataResponse> responseObserver) {
        responseObserver.onNext(
                employeeGrpcMapper.toProto(
                        employeeService.getByEmail(request.getEmail())
                )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void edit(DataRequest request, StreamObserver<DataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(
                employeeGrpcMapper.toProto(
                        employeeService.edit(
                                uuid,
                                employeeGrpcMapper.toDomain(request)
                        )
                )
        );
        responseObserver.onCompleted();
    }

    @Override
    public void delete(Empty request, StreamObserver<DataResponse> responseObserver) {
        UUID uuid = ContextHelper.getUserIdFromContext();
        responseObserver.onNext(
                employeeGrpcMapper.toProto(
                        employeeService.delete(uuid)
                )
        );
        responseObserver.onCompleted();
    }
}