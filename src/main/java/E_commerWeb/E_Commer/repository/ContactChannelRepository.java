package E_commerWeb.E_Commer.repository;


import E_commerWeb.E_Commer.model.ContactChannel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactChannelRepository extends JpaRepository<ContactChannel, Long> {
}