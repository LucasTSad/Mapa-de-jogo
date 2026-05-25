package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MapaFlyweightTest {

    private FabricaTerrenoFlyweight fabrica;
    private MapaJogo mapa;

    @BeforeEach
    void configurar() {
        fabrica = new FabricaTerrenoFlyweight();
        mapa    = new MapaJogo(5, 5);
    }

    @Test
    void fabricaCria5TiposDeTerrenoPreCarregados() {
        assertEquals(5, fabrica.totalTiposCriados());
    }

    @Test
    void fabricaRetornaMesmaInstanciaParaGrama() {
        TipoTerrenoFlyweight t1 = fabrica.obter("grama");
        TipoTerrenoFlyweight t2 = fabrica.obter("grama");
        assertSame(t1, t2);
    }

    @Test
    void fabricaRetornaMesmaInstanciaParaAgua() {
        assertSame(fabrica.obter("agua"), fabrica.obter("agua"));
    }

    @Test
    void fabricaRetornaMesmaInstanciaParaPedra() {
        assertSame(fabrica.obter("pedra"), fabrica.obter("pedra"));
    }

    @Test
    void fabricaRetornaInstanciasDiferentesParaTiposDiferentes() {
        assertNotSame(fabrica.obter("grama"), fabrica.obter("agua"));
    }

    @Test
    void fabricaTipoDesconhecidoLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> fabrica.obter("vulcao"));
    }

    @Test
    void gramaTerCustoMovimento1() {
        assertEquals(1, fabrica.obter("grama").getCustoMovimento());
    }

    @Test
    void aguaTerCustoMovimento3() {
        assertEquals(3, fabrica.obter("agua").getCustoMovimento());
    }

    @Test
    void aguaNaoEPassavel() {
        assertFalse(fabrica.obter("agua").isPassavel());
    }

    @Test
    void gramaEPassavel() {
        assertTrue(fabrica.obter("grama").isPassavel());
    }

    @Test
    void pedraEPassavel() {
        assertTrue(fabrica.obter("pedra").isPassavel());
    }

    @Test
    void gramaTemCorVerde() {
        assertEquals("verde", fabrica.obter("grama").getCor());
    }

    @Test
    void mapaIniciaCom25Tiles() {
        assertEquals(25, mapa.totalTiles());
    }

    @Test
    void mapaTodosOsTilesIniciamComoGrama() {
        assertEquals(25, mapa.getTilesPorTipo("Grama").size());
    }

    @Test
    void mapaDefinirTileMudaTipoCorretamente() {
        mapa.definirTile(2, 3, "agua");
        assertEquals("Agua", mapa.getTile(2, 3).getNomeTipo());
    }

    @Test
    void mapaDefinirTileMudaCustoMovimento() {
        mapa.definirTile(1, 1, "pedra");
        assertEquals(4, mapa.getTile(1, 1).getCustoMovimento());
    }

    @Test
    void mapaDefinirTileNaoPassavelRetornaFalse() {
        mapa.definirTile(0, 0, "agua");
        assertFalse(mapa.getTile(0, 0).isPassavel());
    }

    @Test
    void mapaTilePosicaoExtrinsecaCorreta() {
        TileDoMapa tile = mapa.getTile(3, 4);
        assertEquals(3, tile.getX());
        assertEquals(4, tile.getY());
    }

    @Test
    void mapaTilesFlyweightCompartilhados() {
        mapa.definirTile(0, 0, "areia");
        mapa.definirTile(1, 1, "areia");
        mapa.definirTile(2, 2, "areia");
        // Os 3 tiles de areia compartilham o mesmo flyweight
        assertSame(
                mapa.getTile(0, 0).getTipo(),
                mapa.getTile(1, 1).getTipo()
        );
        assertSame(
                mapa.getTile(1, 1).getTipo(),
                mapa.getTile(2, 2).getTipo()
        );
    }

    @Test
    void mapaCoordenadaForaDoLimiteLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> mapa.getTile(10, 10));
    }

    @Test
    void mapaCoordenadaNegativaLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> mapa.definirTile(-1, 0, "grama"));
    }

    @Test
    void mapaGetTilesPorTipoFiltroCorreto() {
        mapa.definirTile(0, 0, "agua");
        mapa.definirTile(1, 0, "agua");
        mapa.definirTile(2, 0, "agua");
        assertEquals(3, mapa.getTilesPorTipo("Agua").size());
    }

    @Test
    void totalTiposFlyweightNaoCresceCom100TilesMesmoTipo() {
        MapaJogo mapaGrande = new MapaJogo(10, 10);
        // 100 tiles de grama — ainda apenas 5 flyweights criados
        assertEquals(5, mapaGrande.totalTiposFlyweightCriados());
    }
}