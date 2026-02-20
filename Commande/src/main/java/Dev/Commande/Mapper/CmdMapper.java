package Dev.Commande.Mapper;

import Dev.Commande.Model.CmdModel;
import Dev.Commande.dto.CmdRequestDto;
import Dev.Commande.dto.CmdRespondDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CmdMapper {
    private static final ObjectMapper objectMapper = new ObjectMapper();


    public static CmdRequestDto fromUserMessage(String json) {
        try {
            return objectMapper.readValue(json, CmdRequestDto.class);
        } catch (Exception e) {
            throw new RuntimeException("Erreur conversion JSON → CmdRequestDto", e);
        }
    }

    public static CmdModel toEntity(CmdRequestDto dto) {
        CmdModel cmd = new CmdModel();
        cmd.setUserId(dto.userId());
        cmd.setNom(dto.nom());
        cmd.setEmail(dto.email());
        cmd.setAdresse(dto.adresse());
        cmd.setProduit(dto.produit());
        cmd.setQuantite(dto.quantite());
        cmd.setStatut("CREATED");
        return cmd;
    }


    public static CmdRespondDto toDto(CmdModel model) {
        return new CmdRespondDto(
                model.getUserId(),
                model.getNom(),
                model.getEmail(),
                model.getAdresse(),
                model.getProduit(),
                model.getQuantite()

        );
    }


    public static String toJson(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Erreur conversion objet → JSON", e);
        }
    }


    public static CmdRespondDto fromJson(String json) {
        try {
            return objectMapper.readValue(json, CmdRespondDto.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Erreur conversion JSON → CmdResponseDto", e);
        }
    }
}
