package org.example;

import java.util.ArrayList;
import java.util.List;

public class MapaJogo {

    private final int largura;
    private final int altura;
    private final TileDoMapa[][] tiles;
    private final FabricaTerrenoFlyweight fabrica;

    public MapaJogo(int largura, int altura) {
        this.largura = largura;
        this.altura  = altura;
        this.tiles   = new TileDoMapa[altura][largura];
        this.fabrica = new FabricaTerrenoFlyweight();

        // Preenche o mapa inteiro com grama por padrao
        for (int y = 0; y < altura; y++)
            for (int x = 0; x < largura; x++)
                tiles[y][x] = new TileDoMapa(x, y, fabrica.obter("grama"));
    }

    public void definirTile(int x, int y, String tipoTerreno) {
        validarCoordenadas(x, y);
        tiles[y][x] = new TileDoMapa(x, y, fabrica.obter(tipoTerreno));
    }

    public TileDoMapa getTile(int x, int y) {
        validarCoordenadas(x, y);
        return tiles[y][x];
    }

    public List<TileDoMapa> getTilesPorTipo(String tipo) {
        List<TileDoMapa> resultado = new ArrayList<>();
        for (int y = 0; y < altura; y++)
            for (int x = 0; x < largura; x++)
                if (tiles[y][x].getNomeTipo().equalsIgnoreCase(tipo))
                    resultado.add(tiles[y][x]);
        return resultado;
    }

    public int totalTiles() {
        return largura * altura;
    }

    public int totalTiposFlyweightCriados() {
        return fabrica.totalTiposCriados();
    }

    private void validarCoordenadas(int x, int y) {
        if (x < 0 || x >= largura || y < 0 || y >= altura)
            throw new IllegalArgumentException(
                    "Coordenadas fora do mapa: (" + x + "," + y + ")");
    }
}