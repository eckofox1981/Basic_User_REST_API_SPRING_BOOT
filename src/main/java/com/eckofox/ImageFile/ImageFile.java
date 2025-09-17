package com.eckofox.ImageFile;

import com.eckofox.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

@Entity(name="image_files")
@NoArgsConstructor
@Getter
@Setter
public class ImageFile {
    @Id
    private UUID imageId;

    @Column
    private String fileName;

    @Lob
    @Column(name = "data")
    @JdbcTypeCode(SqlTypes.VARBINARY)
    private byte[] content;

    @Column
    private String type;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "userId")
    private User user;

    public ImageFile(String fileName, byte[] content, String type, User user) {
        this.imageId = UUID.randomUUID();
        this.fileName = fileName;
        this.content = content;
        this.type = type;
        this.user = user;
    }
}
