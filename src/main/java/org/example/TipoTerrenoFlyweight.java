package org.example;

public class TipoTerrenoFlyweight {

    private final String nome;
    private final String textura;
    private final String cor;
    private final int custoDemovimento;
    private final boolean passavel;

    public TipoTerrenoFlyweight(String nome, String textura,
                                String cor, int custoMovimento, boolean passavel) {
        this.nome             = nome;
        this.textura          = textura;
        this.cor              = cor;
        this.custoDemovimento = custoMovimento;
        this.passavel         = passavel;
    }

    public String getNome()        { return nome; }
    public String getTextura()     { return textura; }
    public String getCor()         { return cor; }
    public int getCustoMovimento() { return custoDemovimento; }
    public boolean isPassavel()    { return passavel; }

    @Override
    public String toString() {
        return "Terreno[" + nome + "|" + cor + "|custo=" + custoDemovimento + "]";
    }
}