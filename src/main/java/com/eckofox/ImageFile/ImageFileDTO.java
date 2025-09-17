package com.eckofox.ImageFile;

import com.eckofox.user.UserDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor(force = true)
@RequiredArgsConstructor
@Getter
@Setter
public class ImageFileDTO {
    private UUID imageId;
    private final String fileName;
    private final byte[] content;
    private final String type;
    private final UUID userID;

    public static ImageFileDTO fromImageFile(ImageFile file) {
        return new ImageFileDTO(
                file.getImageId(),
                file.getFileName(),
                file.getContent(),
                file.getType(),
                file.getUser().getUserId()
        );
    }
}
