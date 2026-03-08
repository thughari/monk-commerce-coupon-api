package com.monk.coupon.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class JsonNodeConverter implements AttributeConverter<JsonNode, String> {
	private static final ObjectMapper mapper = new ObjectMapper();

	@Override
	public String convertToDatabaseColumn(JsonNode jsonNode) {
		return jsonNode == null ? null : jsonNode.toString();
	}

	@Override
	public JsonNode convertToEntityAttribute(String s) {
		try {
			return s == null ? null : mapper.readTree(s);
		} catch (JsonProcessingException e) {
			return null;
		}
	}
}