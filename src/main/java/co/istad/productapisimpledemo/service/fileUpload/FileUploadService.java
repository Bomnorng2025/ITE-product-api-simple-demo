package co.istad.productapisimpledemo.service.fileUpload;

import co.istad.productapisimpledemo.dto.file.FileResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileUploadService {
    FileResponse upload(MultipartFile file);
    List<FileResponse> uploadMultipleFiles(List<MultipartFile> files);
    FileResponse findByName(MultipartFile file);
    Page<FileResponse> findAll(int pageNumber, int size);
    void deleteByName(String name);
}
