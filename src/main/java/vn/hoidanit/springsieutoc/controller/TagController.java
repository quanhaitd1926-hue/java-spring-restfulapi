package vn.hoidanit.springsieutoc.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import vn.hoidanit.springsieutoc.helper.ApiResponse;
import vn.hoidanit.springsieutoc.model.Tag;
import vn.hoidanit.springsieutoc.repository.TagRepository;
import vn.hoidanit.springsieutoc.service.TagService;

@RestController
@RequiredArgsConstructor
public class TagController {
	private final TagService tagService;
	private final TagRepository tagRepository;

	@PostMapping("/tags")
	public ResponseEntity<ApiResponse<Tag>> createTag(@RequestBody Tag tag) {

		if (this.tagRepository.existsByName(tag.getName())) {
			return ApiResponse.errorNameExists(tag);
		}
		tag.setName(tag.getName().toLowerCase());
		Tag tagInDB = tagService.createTag(tag);
		return ApiResponse.created(tagInDB);
	}

	@GetMapping("/tags")
	public ResponseEntity<ApiResponse<List<Tag>>> getAllTags() {
		List<Tag> tags = this.tagService.fetchTag();
		return ApiResponse.success(tags);
	}

}
