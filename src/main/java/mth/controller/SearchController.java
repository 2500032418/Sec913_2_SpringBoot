package mth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mth.services.SearchService;

@RestController
@RequestMapping("/api/search")
public class SearchController {

	@Autowired
	SearchService searchService;

	@GetMapping
	public Object contextualSearch(@RequestParam String q) {
		return searchService.contextualSearch(q);
	}
}
