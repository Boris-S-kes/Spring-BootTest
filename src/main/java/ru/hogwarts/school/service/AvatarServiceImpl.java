package ru.hogwarts.school.service;


import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.hogwarts.school.model.Avatar;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.AvatarRepository;
import ru.hogwarts.school.repository.StudentRepository;
import javax.transaction.Transactional;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static java.nio.file.StandardOpenOption.CREATE_NEW;


@Service
@Transactional
public class AvatarServiceImpl implements AvatarService {


    private final StudentRepository studentRepository;
    private final AvatarRepository avatarRepository;
    private static final Logger logger = LoggerFactory.getLogger(AvatarServiceImpl.class);



    @Value("${avatars.dir.path}")
    private String avatarsDir;

    public AvatarServiceImpl(AvatarRepository avatarRepository,StudentRepository studentRepository) {
        this.avatarRepository = avatarRepository;
        this.studentRepository = studentRepository;
    }


    public Avatar findAvatar(long studentId) {
        logger.info("Was invoked method for find avatar by student id = {}", studentId);
        logger.error("There is not avatar for student with id = {}",studentId);
        return avatarRepository.findByStudentId(studentId).orElseThrow();
    }
@Override
    public void uploadAvatar(Long studentId, MultipartFile file) throws IOException {
        logger.info("Was invoked method upload for avatar: {}",studentId);
        logger.error("There is not student with id = {} + id",studentId);
        Student student = studentRepository.getById(studentId);

        Path filePath = Path.of(avatarsDir, studentId + "." + getExtension(file.getOriginalFilename()));
        Files.createDirectories(filePath.getParent());
        Files.deleteIfExists(filePath);

        try (InputStream is = file.getInputStream();
             OutputStream os = Files.newOutputStream(filePath, CREATE_NEW);
             BufferedInputStream bis = new BufferedInputStream(is, 1024);
             BufferedOutputStream bos = new BufferedOutputStream(os, 1024);
        ) {
            bis.transferTo(bos);
        }

        Avatar avatar = avatarRepository.findByStudentId(studentId).orElseGet(Avatar::new);
        avatar.setStudent(student);
        avatar.setFilePath(filePath.toString());
        avatar.setFileSize(file.getSize());
        avatar.setMediaType(file.getContentType());
        avatar.setData(file.getBytes());

        avatarRepository.save(avatar);
    }

    @Override
    public Avatar findAvatar(Long studentId) {
        logger.info("Was invoked method for find avatar: {}",studentId);
        return null;
    }

    private String getExtension(String fileName) {
        logger.info("Was invoked method for get extension file name:{}",fileName);
        return fileName.substring(fileName.lastIndexOf(".") + 1);
    }
    @Override
    public List<Avatar> getAllAvatars(int page , int size) {
        logger.info("Was invoked method for get all avatars (page{},size{})",page,size);
        PageRequest pageRequest = PageRequest.of(page -1,size);
        return avatarRepository.findAll(pageRequest).getContent();

}
 }
