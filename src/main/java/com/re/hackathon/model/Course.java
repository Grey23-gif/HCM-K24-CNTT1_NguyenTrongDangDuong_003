package com.re.hackathon.model;

import jakarta.validation.constraints.*;

public class Course {
    private Long id;

    @NotBlank(message = "Tên khóa học không được để trống")
    @Size(min = 5, max = 100, message = "Độ dài phải trên 5 dưới 100")
    private String courseName;

    @NotBlank
    private String instructor;

    @NotNull(message = "Không được để trống")
    @Min(value = 0, message = "Thời lượng không được âm") @Max(value = 500, message = "Thời lượng không được quá 500 giờ")
    private Integer duration;

    private String thumbnail;

    public Course() {
    }

    public Course(Long id, String courseName, String instructor, Integer duration, String thumbnail) {
        this.id = id;
        this.courseName = courseName;
        this.instructor = instructor;
        this.duration = duration;
        this.thumbnail = thumbnail;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }
}
