package com.css.home.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;  // 프로젝트 이름 (예: 피트니스)
    private String color; // 해시태그 색상 코드 (예: #E05A47)

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    @JsonIgnore // JSON 직렬화 시 무한 순환 참조 방지
    private SiteUser author;
}
