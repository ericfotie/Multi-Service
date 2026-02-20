package Dev.Commande.Service;

import Dev.Commande.dto.CmdRequestDto;
import Dev.Commande.dto.CmdRespondDto;

import java.util.List;

public interface CmdService {
    CmdRespondDto SaveCmd(CmdRequestDto cmdRequestDto);

}
