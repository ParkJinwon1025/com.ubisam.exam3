package com.ubisam.exam3.api.addressGroups;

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
import static io.u2ware.common.docs.MockMvcRestDocs.print;
import static io.u2ware.common.docs.MockMvcRestDocs.result;

import java.util.Map;

@SpringBootTest
@AutoConfigureMockMvc
public class AddressGroupTest {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private AddressGroupDocs docs;

        @Test
        public void contextLoads() throws Exception {

                // Create
                mockMvc.perform(post("/api/addressGroups").content(docs::newEntity, "group1"))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andDo(result(docs::context, "entity1"));

                mockMvc.perform(post("/api/addressGroups").content(docs::newEntity, "group2"))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andDo(result(docs::context, "entity2"));

                mockMvc.perform(post("/api/addressGroups").content(docs::newEntity, "group3"))
                                .andDo(print())
                                .andExpect(is2xx())
                                .andDo(result(docs::context, "entity3"));

                String url = docs.context("entity1", "$._links.self.href");
                System.out.println("url :" + url);

                // Read
                mockMvc.perform(get(url))
                                .andDo(print())
                                .andExpect(is4xx());

                mockMvc.perform(post(url))
                                .andDo(print())
                                .andExpect(is2xx());

                // Update

                Map<String, Object> entity = docs.context("entity1", "$");
                mockMvc.perform(put(url)
                                .content(docs::updateEntity, entity, "group12345"))
                                .andDo(print())
                                .andExpect(is2xx());

                // Delete
                mockMvc.perform(delete(url))
                                .andDo(print())
                                .andExpect(is2xx());

        }

}
