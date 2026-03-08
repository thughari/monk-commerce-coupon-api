package com.monk.coupon.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.databind.JsonNode;
import com.monk.coupon.util.JsonNodeConverter;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Coupon {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String type;

	@Convert(converter = JsonNodeConverter.class)
	@Column(columnDefinition = "TEXT")
	private JsonNode details;

	private LocalDateTime expirationDate;
}