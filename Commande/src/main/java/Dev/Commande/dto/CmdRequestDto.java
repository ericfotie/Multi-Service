package Dev.Commande.dto;

public record CmdRequestDto(
        Long userId,

        String nom,
         String email,
        String adresse,
        String produit,
         Integer quantite
) {
}
