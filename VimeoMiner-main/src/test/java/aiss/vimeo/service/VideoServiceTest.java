package aiss.vimeo.service;

import aiss.vimeo.model.Video.Video;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class VideoServiceTest {

    @Autowired
    VideoService service;

    @Test
    @DisplayName("Get an specific video")
    void getVideo() {
        Video video = service.getVideo("1904757");
        System.out.println(video);
    }
}