package co.istad.productapisimpledemo.dto.file;

public record FileResponse(
        String name,
        String extension,
        String caption,
        Long size,
        String url
) {
}
