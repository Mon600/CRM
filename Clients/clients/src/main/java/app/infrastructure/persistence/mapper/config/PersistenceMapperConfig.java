package app.infrastructure.persistence.mapper.config;

import app.infrastructure.persistence.mapper.CommonTypeMapper;

import org.mapstruct.MapperConfig;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.ReportingPolicy;

@MapperConfig(
        componentModel = "spring",
        uses = CommonTypeMapper.class,
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
        unmappedTargetPolicy = ReportingPolicy.WARN
)
public interface PersistenceMapperConfig {
}