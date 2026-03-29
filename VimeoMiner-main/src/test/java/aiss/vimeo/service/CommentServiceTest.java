package aiss.vimeo.service;

import aiss.vimeo.model.Comment.Comment;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CommentServiceTest {

    @Autowired
    CommentService service;

    @Test
    @DisplayName("Get an specific channel")
    void getComment() {
        Comment comment = service.getComment("715547149", "19905839");
        System.out.println(comment);
    }
}