package net.genai.ecommerce.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.genai.ecommerce.Exception.ShippingDuplicationException;
import net.genai.ecommerce.model.Shipping;
import net.genai.ecommerce.repository.ShippingRepository;

@Service
public class ShippingService {
	@Autowired
	private ShippingRepository shippingRepository;

	public Shipping saveShipping(Shipping shipping) {
		if (shippingRepository.existsByName(shipping.getName())) {
			throw new ShippingDuplicationException();
		}
		shipping.setCreatedAt(LocalDateTime.now());
		shipping.setUpdatedAt(LocalDateTime.now());
		Shipping newShipping = shippingRepository.save(shipping);
		return newShipping;
	}

	public List<Shipping> getShippings() {
		return shippingRepository.findAll();
	}

	public Optional<Shipping> deleteShipping(UUID id) {
		Optional<Shipping> optionalShipping = shippingRepository.findById(id);
		if (optionalShipping.isEmpty()) {
			return optionalShipping;
		}
		shippingRepository.deleteById(id);
		return optionalShipping;
	}

	public Optional<Shipping> getOneShipping(UUID id) {
		Optional<Shipping> optionalShipping = shippingRepository.findById(id);
		if (optionalShipping.isEmpty()) {
			return optionalShipping;
		}
		return optionalShipping;
	}

	public Optional<Shipping> updateShipping(Shipping updatedShipping) {
		Optional<Shipping> existingShippingOpt = shippingRepository.findById(updatedShipping.getShippingId());
		if (existingShippingOpt.isEmpty()) {
			return existingShippingOpt;
		}
		if (existingShippingOpt.isPresent()) {
			Shipping shipping = existingShippingOpt.get();
			shipping.setName(updatedShipping.getName());
			shipping.setGovernorates(updatedShipping.getGovernorates());
			shipping.setUpdatedAt(LocalDateTime.now());
			shippingRepository.save(shipping);
			return Optional.of(shipping);
		} else {
			throw new IllegalArgumentException("Shipping ID not found.");
		}
	}
}
