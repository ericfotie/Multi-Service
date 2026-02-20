package Dev.Commande.Service.ServiceImpl;

import Dev.Commande.Mapper.CmdMapper;
import Dev.Commande.Model.CmdModel;
import Dev.Commande.Repository.CommandeRepository;
import Dev.Commande.Service.CmdService;
import Dev.Commande.dto.CmdRequestDto;
import Dev.Commande.dto.CmdRespondDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class CmdServiceImpl implements CmdService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final CommandeRepository commandeRepository;

    private static final String USER_TOPIC = "user-commands";
    private static final String CONFIRM_TOPIC = "commande-confirmation";


    @KafkaListener(topics = USER_TOPIC, groupId = "commande-group")
    public void consumeUserMessage(String message) {
        log.info("Message reçu depuis UserService : {}", message);

        try {

            CmdRequestDto cmdRequestDto = CmdMapper.fromUserMessage(message);


            CmdModel cmd = CmdMapper.toEntity(cmdRequestDto);


            CmdModel savedCmd = commandeRepository.save(cmd);


            CmdRespondDto responseDto = CmdMapper.toDto(savedCmd);
            String confirmationMessage = CmdMapper.toJson(responseDto);


            kafkaTemplate.send(CONFIRM_TOPIC, confirmationMessage);
            log.info("Confirmation envoyée à UserService : {}", confirmationMessage);

        } catch (Exception e) {
            log.error("Erreur lors du traitement de la commande", e);
        }
    }


    @Override
    public CmdRespondDto SaveCmd(CmdRequestDto cmdRequestDto) {
        CmdModel cmd = CmdMapper.toEntity(cmdRequestDto);
        CmdModel saved = commandeRepository.save(cmd);
        return CmdMapper.toDto(saved);
    }
}
