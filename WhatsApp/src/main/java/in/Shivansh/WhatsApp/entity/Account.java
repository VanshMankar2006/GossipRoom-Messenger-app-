package in.Shivansh.WhatsApp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DialectOverride;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@AllArgsConstructor
public class Account {
    @Id
    @Column(nullable = false, length = 32,unique = true)
    private String username;

    @Column(nullable = false, length = 10,unique = true)
    private String phone;

    @Column(nullable = false,length = 50)
    public String displayName;

    @Column(nullable = false,length = 100)
    public String passwordHash;

    protected Account(){

    }

}
