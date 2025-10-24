package hellojpa;

import jakarta.persistence.*;

import java.util.List;

public class JpaMain {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hello");

        // 요청이 있을때마다 만듦
        EntityManager em = emf.createEntityManager();

        EntityTransaction tx = em.getTransaction();
        tx.begin();

        try{
            // 요청 될때마다 만들 code

            // 비영속상태
            Member member = new Member();
            member.setId(101L);
            member.setName("qewr");

            System.out.println("==== before ====");
            // 영속상태(이때는 db 저장 x 왜? => commit 이후에 나가기 때문)
            em.persist(member);
            // 준영속상태
            em.detach(member);
            System.out.println("==== after ====");



            tx.commit();
        }catch(Exception e) {
            tx.rollback();
        }finally {
            em.close();
        }
        emf.close();

    }
}
