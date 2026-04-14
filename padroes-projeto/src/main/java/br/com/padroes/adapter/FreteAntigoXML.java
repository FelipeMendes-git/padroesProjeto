package br.com.padroes.adapter;

class FreteAntigoXML {
    public double obterCustoXML(String xmlDados) {
        System.out.println("[FreteAntigoXML] Processando XML: " + xmlDados);
        double peso = Double.parseDouble(xmlDados.replaceAll(".*<peso>(.*)</peso>.*", "$1"));
        double distancia = Double.parseDouble(xmlDados.replaceAll(".*<distancia>(.*)</distancia>.*", "$1"));
        return peso * distancia * 0.10;
    }
}
