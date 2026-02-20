package Dev.Commande.Repository;

import Dev.Commande.Model.CmdModel;
import Dev.Commande.dto.CmdRequestDto;
import Dev.Commande.dto.CmdRespondDto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandeRepository extends JpaRepository<CmdModel ,Long> {
}
