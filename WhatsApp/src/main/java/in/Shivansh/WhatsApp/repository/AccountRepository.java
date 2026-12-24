package in.Shivansh.WhatsApp.repository;

import in.Shivansh.WhatsApp.dto.Person;
import in.Shivansh.WhatsApp.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account,String> {

    List<Account> findTop20ByUsernameStartingWithIgnoreCaseAndUsernameNotOrderByUsernameAsc(
            String prefix, String exclude);


    List<Account> findTop20ByPhoneStartingWithIgnoreCaseAndPhoneNotOrderByPhoneAsc(
            String prefix, String exclude);

    Optional<Account> findByPhone(String phone);
}
