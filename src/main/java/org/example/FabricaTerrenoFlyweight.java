package org.example;

import java.util.HashMap;
import java.util.Map;

public class FabricaTerrenoFlyweight {

    private final Map<String, TipoTerrenoFlyweight> cache = new HashMap<>();

    public FabricaTerrenoFlyweight() {
        // Pre-carrega os tipos de terreno disponiveis no jogo
        cache.put("grama",  new TipoTerrenoFlyweight("Grama",  "tex_grama.png",  "verde",  1, true));
        cache.put("agua",   new TipoTerrenoFlyweight("Agua",   "tex_agua.png",   "azul",   3, false));
        cache.put("areia",  new TipoTerrenoFlyweight("Areia",  "tex_areia.png",  "bege",   2, true));
        cache.put("pedra",  new TipoTerrenoFlyweight("Pedra",  "tex_pedra.png",  "cinza",  4, true));
        cache.put("floresta",new TipoTerrenoFlyweight("Floresta","tex_floresta.png","verde-escuro",2,true));
    }

    public TipoTerrenoFlyweight obter(String tipo) {
        TipoTerrenoFlyweight terreno = cache.get(tipo.toLowerCase());
        if (terreno == null)
            throw new IllegalArgumentException("Tipo de terreno desconhecido: " + tipo);
        return terreno;
    }

    public int totalTiposCriados() {
        return cache.size();
    }

    public boolean contemTipo(String tipo) {
        return cache.containsKey(tipo.toLowerCase());
    }
}