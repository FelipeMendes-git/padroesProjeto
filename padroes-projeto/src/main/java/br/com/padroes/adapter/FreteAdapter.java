package br.com.padroes.adapter;

class FreteAdapter implements CalculadorFrete {
    private final FreteAntigoXML freteAntigo = new FreteAntigoXML();

    @Override
    public double calcular(double peso, double distancia) {
        String xml = "<frete><peso>" + peso + "</peso><distancia>" + distancia + "</distancia></frete>";
        return freteAntigo.obterCustoXML(xml);
    }
}
