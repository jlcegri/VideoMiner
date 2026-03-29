package aiss.vimeo.service;

import aiss.vimeo.model.Caption.Caption;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CaptionServiceTest {

    @Autowired
    CaptionService captionService;

    @Test
    @DisplayName("Get  caption")
    void getCaption() {
        Caption caption = captionService.getCaption("941775164", "153400665");
        System.out.println(caption);
    }
}