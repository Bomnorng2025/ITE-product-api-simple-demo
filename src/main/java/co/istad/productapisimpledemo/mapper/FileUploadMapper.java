package co.istad.productapisimpledemo.mapper;


import co.istad.productapisimpledemo.dto.file.FileResponse;
import co.istad.productapisimpledemo.entity.FileUpload;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Value;

@Mapper(componentModel = "spring")
public abstract class FileUploadMapper {
    @Value("${file.base-url}")
    protected String baseUrl;

    @Mapping(target = "url", expression = "java(generateUrl(fileUpload))")
    public abstract FileResponse mapToResponse(FileUpload fileUpload);

    protected String generateUrl(FileUpload fileUpload) {
        return baseUrl + fileUpload.getName() + "." + fileUpload.getExtension();
    }
}
