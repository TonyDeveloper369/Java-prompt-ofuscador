package Nucleo;

import Excecoes.DicionarioException;

public interface MotorLinguistico {

    String reescrever(String texto) throws DicionarioException;
}
