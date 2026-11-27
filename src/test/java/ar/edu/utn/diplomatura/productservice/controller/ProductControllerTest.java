package ar.edu.utn.diplomatura.productservice.controller;

import ar.edu.utn.diplomatura.productservice.dto.ProductRequestDTO;
import ar.edu.utn.diplomatura.productservice.dto.ProductResponseDTO;
import ar.edu.utn.diplomatura.productservice.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private ProductService service;

    @Test
    void createsAProductAndReturnsTheDto() throws Exception {
        when(service.create(new ProductRequestDTO("Tarjeta", 3L)))
                .thenReturn(new ProductResponseDTO(17L, "Tarjeta", 3L));

        mvc.perform(post("/products").contentType("application/json")
                        .content("""
                                {"name":"Tarjeta","customerId":3}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(17));
    }

    @Test
    void returnsAnEmptyList() throws Exception {
        when(service.findByCustomerId(3L)).thenReturn(List.of());

        mvc.perform(get("/products/customer/3"))
                .andExpect(status().isOk()).andExpect(jsonPath("$").isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"{", "{\"name\":\"Tarjeta\"}", "{\"name\":\" \",\"customerId\":3}",
            "{\"name\":\"Tarjeta\",\"customerId\":0}", "{\"name\":\"Tarjeta\",\"customerId\":1.9}"})
    void rejectsInvalidProductBodies(String body) throws Exception {
        mvc.perform(post("/products").contentType("application/json").content(body))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.status").value(400));

        verifyNoInteractions(service);
    }

    @Test
    void rejectsANonPositiveCustomerId() throws Exception {
        mvc.perform(get("/products/customer/0"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.status").value(400));

        verifyNoInteractions(service);
    }
}
