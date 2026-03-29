package aiss.vimeo.transformations;

import aiss.vimeo.model.Video.Video;
import aiss.vimeo.model.VideoMiner.VideoVideo;

public class VideoTransform {

    public static VideoVideo videoTransform(Video video){
        VideoVideo videoTrans = new VideoVideo();

        videoTrans.setId(video.getId());
        videoTrans.setName(video.getName());
        videoTrans.setDescription(video.getDescription());
        videoTrans.setReleaseTime(video.getReleaseTime());

        return videoTrans;

    }

}
