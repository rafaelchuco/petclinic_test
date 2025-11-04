package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.VetDTO;
import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.exceptions.VetNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
public class VetServiceTest {

	@Autowired
	private VetService vetService;

	@Test
	public void testFindVetById() {
		Integer ID = 1;
		String EXPECTED_LASTNAME = "Carter";

		VetDTO vet = null;
		try {
			vet = this.vetService.findById(ID);
		} catch (VetNotFoundException e) {
			fail(e.getMessage());
		}

		assertEquals(EXPECTED_LASTNAME, vet.getLastName());
	}

	@Test
	public void testFindByLastName() {
		String LASTNAME = "Leary";
		int EXPECTED_SIZE = 1;

		List<VetDTO> vets = this.vetService.findByLastName(LASTNAME);

		assertEquals(EXPECTED_SIZE, vets.size());
	}

	@Test
	public void testCreateVet() {
		VetDTO dto = VetDTO.builder()
				.firstName("Test")
				.lastName("Vet")
				.email("test.vet@petclinic.com")
				.phone("600000000")
				.active(true)
				.build();

		VetDTO created = this.vetService.create(dto);
		log.info("VET CREATED: " + created);

		assertNotNull(created.getId());
		assertEquals("Test", created.getFirstName());
		assertEquals("Vet", created.getLastName());
	}

	@Test
	public void testUpdateVet() {
		VetDTO dto = VetDTO.builder()
				.firstName("ToUpdate")
				.lastName("Original")
				.email("orig@petclinic.com")
				.phone("611111111")
				.active(true)
				.build();

		VetDTO created = this.vetService.create(dto);

		// modify
		created.setFirstName("Updated");
		created.setLastName("UpdatedLast");
		created.setPhone("622222222");

		VetDTO updated = this.vetService.update(created);

		assertEquals("Updated", updated.getFirstName());
		assertEquals("UpdatedLast", updated.getLastName());
		assertEquals("622222222", updated.getPhone());
	}

	@Test
	public void testDeleteVet() {
		VetDTO dto = VetDTO.builder()
				.firstName("ToDelete")
				.lastName("Remove")
				.email("del@petclinic.com")
				.phone("633333333")
				.active(true)
				.build();

		VetDTO created = this.vetService.create(dto);

		try {
			this.vetService.delete(created.getId());
		} catch (VetNotFoundException e) {
			fail(e.getMessage());
		}

		try {
			this.vetService.findById(created.getId());
			fail("Expected VetNotFoundException after delete");
		} catch (VetNotFoundException e) {
			// expected
			assertTrue(true);
		}
	}

}
