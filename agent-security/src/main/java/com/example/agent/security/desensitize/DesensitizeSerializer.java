package com.example.agent.security.desensitize;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.IOException;

/**
 * 脱敏序列化器
 */
@AllArgsConstructor
@NoArgsConstructor
public class DesensitizeSerializer extends JsonSerializer<String> implements ContextualSerializer {

    private DesensitizeType type;

    @Override
    public void serialize(String value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        if (value == null) {
            gen.writeNull();
            return;
        }

        String desensitized = switch (type) {
            case PHONE -> Desensitizer.phone(value);
            case ID_CARD -> Desensitizer.idCard(value);
            case NAME -> Desensitizer.name(value);
            case BANK_CARD -> Desensitizer.bankCard(value);
            case EMAIL -> Desensitizer.email(value);
            case ADDRESS -> Desensitizer.address(value);
            default -> value;
        };

        gen.writeString(desensitized);
    }

    @Override
    public JsonSerializer<?> createContextual(SerializerProvider prov, BeanProperty property) {
        Desensitize annotation = property.getAnnotation(Desensitize.class);
        if (annotation != null) {
            return new DesensitizeSerializer(annotation.value());
        }
        return this;
    }
}
