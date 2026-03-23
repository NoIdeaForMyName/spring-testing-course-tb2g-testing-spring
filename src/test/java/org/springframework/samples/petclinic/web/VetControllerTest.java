package org.springframework.samples.petclinic.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.model.Vet;
import org.springframework.samples.petclinic.model.Vets;
import org.springframework.samples.petclinic.service.ClinicService;
import static org.mockito.BDDMockito.given;
import static org.assertj.core.api.Assertions.assertThat;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
class VetControllerTest {

    @Mock
    ClinicService clinicService;

    @InjectMocks
    VetController vetController;

    List<Vet> vets;

    @BeforeEach
    void setUp() {
        vets = new ArrayList<>();
        vets.add(new Vet());

        given(clinicService.findVets()).willReturn(vets);
    }

    @Test
    void showVetList() {
        // given
        Map<String, Object> model = new HashMap<>();

        // when
        String result = vetController.showVetList(model);

        // then
        then(clinicService).should().findVets();
        assertThat(result).isEqualTo("vets/vetList");
        assertThat(((Vets) model.get("vets")).getVetList()).isEqualTo(vets);
    }

    @Test
    void showResourcesVetList() {
        // given none
        // when
        Vets result = vetController.showResourcesVetList();

        // then
        then(clinicService).should().findVets();
        assertThat(result.getVetList()).isEqualTo(vets);
    }

}
