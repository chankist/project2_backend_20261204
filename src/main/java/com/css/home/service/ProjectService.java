package com.css.home.service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.css.home.entity.Project;
import com.css.home.entity.SiteUser;
import com.css.home.repository.ProjectRepository;
import com.css.home.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    // 내 프로젝트 목록 조회 (처음 가입해서 비어있으면 기본 4개 자동 생성)
    public List<Project> getMyProjects(String username) {
        SiteUser user = getUser(username);
        List<Project> list = projectRepository.findByAuthor(user);

        if (list.isEmpty()) {
            createDefault(user, "피트니스", "#E05A47");
            createDefault(user, "식품", "#E5A93C");
            createDefault(user, "약속", "#4B89DC");
            createDefault(user, "공부", "#37B24D");
            list = projectRepository.findByAuthor(user);
        }
        return list;
    }

    // 새 프로젝트 추가
    public Project createProject(Project project, String username) {
        SiteUser user = getUser(username);
        project.setAuthor(user);
        return projectRepository.save(project);
    }

    // 프로젝트 삭제 (본인 검증 포함)
    public void deleteProject(Long id, String username) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "프로젝트가 없습니다."));

        if (!project.getAuthor().getUsername().equals(username)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "삭제 권한이 없습니다.");
        }
        projectRepository.delete(project);
    }

    private void createDefault(SiteUser user, String name, String color) {
        Project p = new Project();
        p.setName(name);
        p.setColor(color);
        p.setAuthor(user);
        projectRepository.save(p);
    }

    private SiteUser getUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다."));
    }
}
