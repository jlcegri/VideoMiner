package aiss.vimeo.transformations;

import aiss.vimeo.model.User.User;
import aiss.vimeo.model.VideoMiner.VideoUser;

public class UserTransform {
    public static VideoUser userTransform(User user) {
         VideoUser userTrans = new VideoUser();

         userTrans.setId(user.getId());
         userTrans.setName(user.getName());
         userTrans.setUser_link(user.getLink());
         userTrans.setPicture_link(user.getPictures().getLink());

         return userTrans;

    }
}
