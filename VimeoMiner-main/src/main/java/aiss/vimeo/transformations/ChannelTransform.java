package aiss.vimeo.transformations;

import aiss.vimeo.model.Channel;
import aiss.vimeo.model.VideoMiner.VideoChannel;

public class ChannelTransform {

    public static VideoChannel channelTransform(Channel channel){
        VideoChannel channelTrans = new VideoChannel();

        channelTrans.setId(channel.getId());
        channelTrans.setName(channel.getName());
        channelTrans.setDescription(channel.getDescription());
        channelTrans.setCreatedTime(channel.getCreatedTime());

        return channelTrans;
    }
}
