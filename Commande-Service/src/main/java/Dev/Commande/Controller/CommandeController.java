package Dev.Commande.Controller;

import Dev.Commande.Service.ServiceImpl.CmdServiceImpl;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "api")
public class CommandeController {
    private final CmdServiceImpl cmdServiceImpl;
    public CommandeController(CmdServiceImpl cmdServiceImpl){
        this.cmdServiceImpl = cmdServiceImpl;
    }
}
