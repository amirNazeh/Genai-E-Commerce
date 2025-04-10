package net.genai.ecommerce.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.genai.ecommerce.dto.TagDto;
import net.genai.ecommerce.model.Tag;
import net.genai.ecommerce.response.ErrorResponse;
import net.genai.ecommerce.response.OkResponse;
import net.genai.ecommerce.service.TagService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/ecommerce")
@CrossOrigin(origins = { "http://localhost:4200/", "http://localhost:4300/" , "http://dashboard.genai-test.site",
"http://genai-test.site"})
public class TagController {
    @Autowired
    private TagService tagService;

    @PostMapping("/addtag")
    public ResponseEntity<?> addTag(@RequestBody Tag tag) {
        tagService.saveTag(tag);
        return ResponseEntity.ok(tag);
    }

    @GetMapping("/gettags")
    public ResponseEntity<?> getTags() {
        List<TagDto> tagDtos = new ArrayList<>();
        List<Tag> tags = tagService.getTags();
        for (Tag tag : tags) {
            TagDto tagDto = new TagDto();
            tagDto.setTagId(tag.getTagId());
            tagDto.setName(tag.getName());
            tagDtos.add(tagDto);
        }
        return ResponseEntity.ok(tagDtos);
    }

    @PostMapping("/delete/tag")
    public ResponseEntity<?> deleteTag(@RequestBody Tag tag) {
        Optional<Tag> deleteTag = tagService.deleteTag(tag.getTagId());
        if (deleteTag.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Tag with ID " + tag.getTagId() + " not found."));
        }
        return ResponseEntity.ok(new OkResponse("the Tag is deleted"));

    }

    @PatchMapping("/editTag/{tagId}")
    public ResponseEntity<?> editTag(@PathVariable UUID tagId, @RequestBody Tag updateTag){
     Tag tag = tagService.editTag(tagId, updateTag);
        if (tag!= null) {
            return ResponseEntity.ok(tag);
        } else {
            return ResponseEntity.status(404).body("Tag not found");
        }
    }
}
