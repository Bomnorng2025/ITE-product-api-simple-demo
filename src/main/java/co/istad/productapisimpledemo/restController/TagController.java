package co.istad.productapisimpledemo.restController;

import co.istad.productapisimpledemo.dto.TagRequest;
import co.istad.productapisimpledemo.dto.TagResponse;
import co.istad.productapisimpledemo.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/tags")
public class TagController {

    private final TagService tagService;

    @GetMapping
    public Page<TagResponse> getAllTags(Pageable pageable) {
        return tagService.findAllTags(pageable);
    }

    @PostMapping
    public TagResponse createTag(@RequestBody TagRequest request) {
        return tagService.createTag(request);
    }
}
