package aiss.vimeo.service;

import aiss.vimeo.model.Channel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class ChannelServiceTest {

    @Autowired
    ChannelService service;

    @Test
    @DisplayName("Get an specific channel")
    void getChannel() {
        Channel channel = service.getChannel("1904757");
        System.out.println(channel);
    }
}