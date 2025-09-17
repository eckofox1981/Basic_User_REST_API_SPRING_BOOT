package com.eckofox.ImageFile;

import com.eckofox.user.User;
import com.eckofox.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.IllegalFormatFlagsException;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class ImageFileService {

    @Autowired
    private final ImageFileRepository imageFileRepository;
    @Autowired
    private final UserRepository userRepository;


    /**
     * checks if file type is OK or throws exception
     * checks if User has Image, if true the image is removed to ensure clean update of file
     * if user has no image it is just saved
     * @param file to saved or updaed
     * @param user for image relationship
     * @return
     * @throws NoSuchElementException
     */

    public ImageFileDTO uploadImageFile(ImageFileDTO file, User user) throws  NoSuchElementException, IllegalFormatFlagsException {
        if (file.getType()== null || !file.getType().toLowerCase().startsWith("image/")) {
            throw new IllegalFormatFlagsException("You can only upload an image (jpeg, png etc.)");
        }


        //refetching user to ensure proper User object as opposed to potential transient Hibernate object
        User apiUser = userRepository.findById(user.getUserId()).orElseThrow(() -> new NoSuchElementException("User not found."));

        if (userHasImage(user)) {
            apiUser.setUserImage(null);
            userRepository.save(apiUser);
            imageFileRepository.delete(user.getUserImage());
        }

        System.out.println(user.getUserId());
        var userImage = new ImageFile(
                file.getFileName(),
                file.getContent(),
                file.getType(),
                apiUser
        );

        imageFileRepository.save(userImage);
        apiUser.setUserImage(userImage);
        userRepository.save(apiUser);
        return ImageFileDTO.fromImageFile(userImage);
    }

    public ImageFileDTO downloadImage(User user) {
        return ImageFileDTO.fromImageFile(user.getUserImage());
    }

    private boolean userHasImage(User user) {
        return user.getUserImage() != null;
    }
}
