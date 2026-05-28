package com.missaoespacial.model;

public class MissaoEspacial {
    public static void main(String[] args) {

        CC controle = new CC();

        // Criando Foguetes
        Foguete falcon  = new Foguete("Falcon Cascavel",   80.0f, 20000.0f);
        Foguete atlas   = new Foguete("Atlas-PR",         120.0f, 15000.0f);
        Foguete saturno = new Foguete("Saturno V SA-506", 100.0f, 25000.0f);

        // Criando Satélites
        Satelite sentinel = new Satelite("Sentinel-1",  850, "LEO");
        Satelite comms    = new Satelite("Conms-BR",   1200, "GEO");
        Satelite explorer = new Satelite("Explorer 1",  450, "Órbita Lunar");

        // Registrando no centro de comando
        controle.adicionarFoguete(falcon);
        controle.adicionarFoguete(atlas);
        controle.adicionarFoguete(saturno);

        controle.adicionarSatelite(sentinel);
        controle.adicionarSatelite(comms);
        controle.adicionarSatelite(explorer);

        // Iniciando missões
        controle.iniciarMissao("Falcon Cascavel",   "Sentinel-1");
        controle.iniciarMissao("Atlas-PR",          "Conms-BR");
        controle.iniciarMissao("Saturno V SA-506",  "Explorer 1");

        // Status
        controle.statusMissao();

        // Relatórios
        controle.relatorios();

        // Abrindo satélites
        controle.missaoAbertura();

        // Enviando mensagem final
        controle.mensagem();
    }
}