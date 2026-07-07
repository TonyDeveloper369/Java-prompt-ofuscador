package Nucleo;

import Excecoes.TokenizacaoException;
import Excecoes.UnicodeException;

public interface MotorHomoglifo {

    String ofuscar(String texto) throws TokenizacaoException, UnicodeException;

}
