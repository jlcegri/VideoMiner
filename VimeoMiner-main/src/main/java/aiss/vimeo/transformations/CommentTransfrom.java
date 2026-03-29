package aiss.vimeo.transformations;

import aiss.vimeo.model.Comment.Comment;
import aiss.vimeo.model.VideoMiner.VideoComment;

public class CommentTransfrom {

    public static VideoComment commentTransform(Comment comment){

        VideoComment commentTrans = new VideoComment();

        commentTrans.setId(comment.getId());
        commentTrans.setAuthor(UserTransform.userTransform(comment.getUser()));
        commentTrans.setText(comment.getText());
        commentTrans.setCreatedOn(comment.getCreatedOn());


        return commentTrans;

    }
}
