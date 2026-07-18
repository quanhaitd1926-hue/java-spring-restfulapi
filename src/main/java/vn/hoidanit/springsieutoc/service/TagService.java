package vn.hoidanit.springsieutoc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vn.hoidanit.springsieutoc.model.Tag;
import vn.hoidanit.springsieutoc.repository.TagRepository;

@Service
@RequiredArgsConstructor
public class TagService {
	private final TagRepository tagRepository;

	public Tag createTag(Tag tag) {
		return this.tagRepository.save(tag);
	}

	public List<Tag> fetchTag() {
		List<Tag> tagList = this.tagRepository.findAll();
		return tagList;
	}
}
