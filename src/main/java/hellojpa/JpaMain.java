package hellojpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.List;

public class JpaMain {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hello");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        try {

//            Member findMember = em.find(Member.class, 1);
            // 특정ID 찾기
            // System.out.println(findMember.getId());

            // 업데이트 구문
            // findMember.setName("helloJPA");

            // JPQL : 객체지향SQL (DB테이블이 아닌 엔티티 객체기준으로 쿼리 실행)
//            List<Member> result = em.createQuery("select m from Member as m", Member.class)
//                    .getResultList();
//
//            for(Member member : result) {
//                System.out.println("member name = " + member.getName());
//            }

            // 비영속
            Member member = new Member();
            member.setId(101L);
            member.setName("HelloJPA");
            // em.persist(member); <- 영속
            // em.detach(member); <- 준영속
            // em.remove(member); <- 삭제

            Member findMember1 = em.find(Member.class, 101L);
            Member findMember2 = em.find(Member.class, 101L);
            // 영속성 동일성 보장
            System.out.println("result = " + (findMember1 == findMember2));

            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            em.close();
        }

        emf.close();

    }
}
