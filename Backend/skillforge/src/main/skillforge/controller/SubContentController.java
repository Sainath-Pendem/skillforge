package com.example.skillforge.Controller;

import com.example.skillforge.Model.SubContent;
import com.example.skillforge.Services.SubContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subcontent")
@CrossOrigin(origins = "*")
public class SubContentController {

    @Autowired
    private SubContentService subContentService;

    @PostMapping
    public SubContent addSubContent(@RequestBody SubContent subContent) {
        return subContentService.addSubContent(subContent);
    }

    @GetMapping("/course/{courseId}")
    public List<SubContent> getByCourse(@PathVariable Long courseId) {
        return subContentService.getByCourse(courseId);
    }
}
