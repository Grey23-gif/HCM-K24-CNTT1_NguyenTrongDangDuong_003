package com.re.hackathon.controller;

import com.re.hackathon.model.Course;
import com.re.hackathon.reposirity.CourseRepository;
import jakarta.servlet.ServletContext;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Controller
@RequestMapping({"/courses", "/"})
public class CourseController {

    @Autowired
    private CourseRepository repository;

    @Autowired
    private ServletContext servletContext;

    @GetMapping
    public String list(
            @RequestParam(value = "keyword", required = false) String keyword, Model model) {

        model.addAttribute(
                "courses",
                repository.search(keyword)
        );

        model.addAttribute("keyword", keyword);

        return "list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("course", new Course());

        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Course course,
                       BindingResult result,
                       @RequestParam("file")MultipartFile file) throws IOException {

        if (!file.isEmpty()) {

            String fileName = file.getOriginalFilename();

            if (fileName == null ||
                    !(fileName.endsWith(".png")
                            || fileName.endsWith(".jpg")
                            || fileName.endsWith(".jpeg"))) {

                result.rejectValue(
                        "image",
                        "error.product",
                        "Chỉ chấp nhận file .png .jpg .jpeg"
                );
            }
        }

        if (result.hasErrors()) {
            return "form";
        }

        if (!file.isEmpty()) {

            String uploadPath = servletContext.getRealPath("/uploads");

            File dir = new File(uploadPath);

            if (!dir.exists()) {
                dir.mkdirs();
            }

            String newFileName =
                    UUID.randomUUID() + "_" + file.getOriginalFilename();

            file.transferTo(new File(dir, newFileName));

            course.setThumbnail(newFileName);
        }

        if (course.getId() == null) {
            repository.save(course);
        } else {
            repository.update(course);
        }

        return "redirect:/courses";
    }

    @GetMapping("/edit/{id}")
    public String update(@PathVariable("id") Long id, Model model) {
        model.addAttribute("course", repository.findById(id));

        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        repository.delete(id);

        return "redirect:/courses";
    }
}
