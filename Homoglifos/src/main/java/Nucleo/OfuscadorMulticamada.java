package Nucleo;

import Excecoes.OfuscadorException;

public class OfuscadorMulticamada {
    private final MotorLinguistico motorLinguistico;
    private final MotorHomoglifo motorHomoglifo;

    public OfuscadorMulticamada(MotorLinguistico motorLinguistico, MotorHomoglifo motorHomoglifo) {

        if (motorLinguistico == null && motorHomoglifo == null) {
            throw new IllegalArgumentException("Pipeline invalido: O OfuscadorMulticamada exige ao menos uma camada de processamento ativa.");
        }
        this.motorLinguistico = motorLinguistico;
        this.motorHomoglifo = motorHomoglifo;
    }
    public String ofuscar(String promptOriginal) throws OfuscadorException {
        if (promptOriginal == null || promptOriginal.isBlank()) {
            return "";
        }
        String pepilineResult = promptOriginal;

        try {
            if (motorLinguistico != null) {
                pepilineResult = motorLinguistico.reescrever(pepilineResult);
            }
            if (pepilineResult == null || pepilineResult.isBlank()) {
                return "";
            }
            if (motorHomoglifo != null) {
                pepilineResult = motorHomoglifo.ofuscar(pepilineResult);
            }
            return pepilineResult;
        }catch (Exception e){
            throw new OfuscadorException("Falha catastrofica durante o fluxo de execucao na pipeline multicamada.", e);
        }
    }

}
