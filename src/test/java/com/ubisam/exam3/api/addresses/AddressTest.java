package com.ubisam.exam3.api.addresses;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static io.u2ware.common.docs.MockMvcRestDocs.post;
import static io.u2ware.common.docs.MockMvcRestDocs.get;
import static io.u2ware.common.docs.MockMvcRestDocs.put;
import static io.u2ware.common.docs.MockMvcRestDocs.delete;

import static io.u2ware.common.docs.MockMvcRestDocs.is2xx;
import static io.u2ware.common.docs.MockMvcRestDocs.is4xx;
import static io.u2ware.common.docs.MockMvcRestDocs.isJson;
import static io.u2ware.common.docs.MockMvcRestDocs.print;
import static io.u2ware.common.docs.MockMvcRestDocs.result;

import java.util.Map;

@SpringBootTest
@AutoConfigureMockMvc
public class AddressTest {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private AddressDocs docs;

        @Test
        public void contextLoads() throws Exception {

                // Create

                mockMvc.perform(post("/api/addresses").content(docs::newEntity, "address1"))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andDo(result(docs::context, "entity1"));

                mockMvc.perform(post("/api/addresses").content(docs::newEntity, "address2"))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andDo(result(docs::context, "entity2"));

                mockMvc.perform(post("/api/addresses").content(docs::newEntity, "address3"))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andDo(result(docs::context, "entity3"));

                // Read

                String url = docs.context("entity1", "$._links.self.href");
                System.out.println("url :" + url);

                mockMvc.perform(get(url))
                                .andDo(print())
                                .andExpect(is2xx());

                mockMvc.perform(post(url))
                                .andDo(print())
                                .andExpect(is4xx());

                // Update
                Map<String, Object> entity = docs.context("entity1", "$");
                mockMvc.perform(put(url).content(docs::updateEntity, entity, "address1234"))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andExpect(isJson("$.name", "address1234"));

                // Delete

                mockMvc.perform(delete(url))
                                .andDo(print())
                                .andExpect(is2xx());

                // Delete 후 체크

                mockMvc.perform(get(url))
                                .andDo(print())
                                .andExpect(is4xx());

        }

}
