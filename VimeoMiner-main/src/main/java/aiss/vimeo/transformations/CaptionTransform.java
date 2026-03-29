package aiss.vimeo.transformations;

import aiss.vimeo.model.Caption.Caption;
import aiss.vimeo.model.Comment.Comment;
import aiss.vimeo.model.VideoMiner.VideoCaption;
import aiss.vimeo.model.VideoMiner.VideoComment;

public class CaptionTransform {

    public static VideoCaption captionTransform(Caption caption){
        VideoCaption captionTrans = new VideoCaption();

        caption.setId(caption.getId());
        caption.setName(caption.getName());
        caption.setLanguage(caption.getLanguage());

        return captionTrans;
    }
}
