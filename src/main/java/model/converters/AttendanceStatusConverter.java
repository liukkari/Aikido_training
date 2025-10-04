package model.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import model.enums.AttendanceStatus;

@Converter(autoApply = false)
public class AttendanceStatusConverter implements AttributeConverter<AttendanceStatus, String> {
    @Override
    public String convertToDatabaseColumn(AttendanceStatus attribute) {
        return attribute == null ? null : attribute.name();
    }

    @Override
    public AttendanceStatus convertToEntityAttribute(String dbData) {
        return dbData == null ? null : AttendanceStatus.valueOf(dbData);
    }
}
