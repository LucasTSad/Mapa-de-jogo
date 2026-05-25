package org.example;

public class TileDoMapa {

    private final int x;
    private final int y;
    private final TipoTerrenoFlyweight tipo; // estado intrinseco compartilhado

    public TileDoMapa(int x, int y, TipoTerrenoFlyweight tipo) {
        this.x    = x;
        this.y    = y;
        this.tipo = tipo;
    }

    public int getX()                      { return x; }
    public int getY()                      { return y; }
    public TipoTerrenoFlyweight getTipo()  { return tipo; }
    public String getNomeTipo()            { return tipo.getNome(); }
    public String getCorTipo()             { return tipo.getCor(); }
    public int getCustoMovimento()         { return tipo.getCustoMovimento(); }
    public boolean isPassavel()            { return tipo.isPassavel(); }

    @Override
    public String toString() {
        return "Tile(" + x + "," + y + ")[" + tipo.getNome() + "]";
    }
}