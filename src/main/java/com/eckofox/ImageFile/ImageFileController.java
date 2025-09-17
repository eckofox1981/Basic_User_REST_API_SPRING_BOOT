package com.eckofox.ImageFile;

import com.eckofox.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.IllegalFormatFlagsException;
import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping
public class ImageFileController {
    @Autowired
    private final ImageFileService imageFileService;


    /**
     * takes the sent multipart, creates an ImageFile through service and responds with content.
     * @param file
     * @param user for allocation to user
     * @return file content (i.e a picture)
     */
    @PostMapping(path = "upload-user-image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadImage (@RequestPart("file") MultipartFile file, @AuthenticationPrincipal User user) {
        try {
            var imageDto = new ImageFileDTO(file.getName(), file.getBytes(), file.getContentType(), user.getUserId());
            var imageFile = imageFileService.uploadImageFile(imageDto, user);
            byte[] image = imageFile.getContent();
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(imageFile.getType()))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + imageFile.getFileName())
                    .body(image);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        } catch (IllegalFormatFlagsException e) {
            return ResponseEntity.status(403).body("File type forbidden: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/download-avatar")
    public ResponseEntity<?> downloadImage (@AuthenticationPrincipal User user) {
        try {
            var imageFile = imageFileService.downloadImage(user);
            byte[] image = imageFile.getContent();
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(imageFile.getType()))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + imageFile.getFileName())
                    .body(image);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
