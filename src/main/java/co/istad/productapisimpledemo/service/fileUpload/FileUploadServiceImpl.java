package co.istad.productapisimpledemo.service.fileUpload;

import co.istad.productapisimpledemo.dto.file.FileResponse;
import co.istad.productapisimpledemo.entity.FileUpload;
import co.istad.productapisimpledemo.mapper.FileUploadMapper;
import co.istad.productapisimpledemo.repository.FileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileUploadServiceImpl implements FileUploadService {

    private final FileRepository fileRepository;
    private final FileUploadMapper fileUploadMapper;

    @Value("${file.storage-location}")
    private String fileStorageLocation;

    @Override
    public FileResponse upload(MultipartFile file) {
        return null;
    }

    @Override
    public FileResponse findByName(MultipartFile file) {
        return null;
    }

    @Override
    public Page<FileResponse> findAll(int pageNumber, int size) {
        Sort sortById = Sort.by(Sort.Direction.DESC, "id");
        Pageable pageable = PageRequest.of(pageNumber, size, sortById);

        return fileRepository.findAll(pageable)
                .map(fileUploadMapper::mapToResponse);
    }

    @Override
    public void deleteByName(String name) {

    }

    @Override
    public List<FileResponse> uploadMultipleFiles(List<MultipartFile> files) {
        return List.of();
    }

//    ----------------------------------
    private FileResponse uploadFile(MultipartFile file) {
//        1. rename the file
        String name = UUID.randomUUID().toString();

//        2. get extension of the file

        String ext = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("." ) + 1);
        String filename = name + "." + ext;

//        3. construct path
        Path path = Paths.get(fileStorageLocation + filename);

//        4. (save) copy the file to local machine
        try {
            Files.copy(
                    file.getInputStream(),
                    path
            );
        } catch (IOException e) {
            throw new IllegalArgumentException("-> Error uploading file..!");
        }

//        5. return object
        var fileUpload = new FileUpload();
        fileUpload.setName(name);
        fileUpload.setExtension(ext);
        fileUpload.setCaption("ISTAD media service..");
        fileUpload.setSize(file.getSize());
        fileUpload.setMediaType(file.getContentType());

        fileRepository.save(fileUpload);
        return fileUploadMapper.mapToResponse(fileUpload);
    }
}
