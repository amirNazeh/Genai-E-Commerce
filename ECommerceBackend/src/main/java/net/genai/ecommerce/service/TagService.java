package net.genai.ecommerce.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.genai.ecommerce.Exception.TagDeletionException;
import net.genai.ecommerce.Exception.TagDuplicationException;
import net.genai.ecommerce.Exception.TagNotFoundException;
import net.genai.ecommerce.model.Tag;
import net.genai.ecommerce.repository.ProductRepository;
import net.genai.ecommerce.repository.TagRepository;

@Service
public class TagService {
	@Autowired
	private TagRepository tagRepository;
	@Autowired
	private ProductRepository productRepository;

	public void saveTag(Tag tag) {
		if (tagRepository.existsByName(tag.getName())) {
			throw new TagDuplicationException();
		}
		tag.setCreatedAt(LocalDateTime.now());
		tag.setUpdatedAt(LocalDateTime.now());
		tagRepository.save(tag);
	}

	public List<Tag> getTags() {
		List<Tag> tag = tagRepository.findAll();
		return tag;
	}

	public Optional<Tag> deleteTag(UUID id) {
		Optional<Tag> optionalTag = tagRepository.findById(id);
		if (optionalTag.isEmpty()) {
			return optionalTag;
		}
		boolean isRelatedWithAnotherProduct = productRepository.existsByTags_TagId(id);

		if (isRelatedWithAnotherProduct) {
			throw new TagDeletionException();
		}
		tagRepository.deleteById(id);
		return optionalTag;
	}
	public  Tag editTag(UUID id,Tag updateTag){
		Optional<Tag>  optionalTag = tagRepository.findById(id);
		if (optionalTag.isPresent()) {
            Tag tag = optionalTag.get();
            if (tag.getName() != null) {
                tag.setName(updateTag.getName());
            }
            return tagRepository.save(tag);
        } else {
            throw new TagNotFoundException(id);
        }
	}
}
