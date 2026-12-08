package hellojpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Member {
    @Id
    private long id;
    private String name;

    // JPA는 생성자 만들 시, 기본 생성자를 추가해야 오류가 없어짐
    // 내부적으로 진행되는게 많음 (reflex... 등등)
    public Member() {};
    public Member(Long id, String name) {
        this.id = id;
        this.name = name;
    }
    public void setId(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
