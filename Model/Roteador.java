/************************************************************************************************
*Autor............: Gustavo Henrique Oliveira Fernandes
*Matricula........: 202410104
*Inicio...........: 29/08/2026
*Ultima alteracao.: 29/08/2026
*Nome.............: Roteador
*Funcao...........: representar um roteador em uma simulacao de rede utilizando threads, 
*                   com controle de envio de pacotes por algoritmo de inundacao
**************************************************************************************************/

package Model;

import java.util.concurrent.Semaphore;
import Controller.ControllerDeMover;

public class Roteador extends Thread {

   private Fila<Pacote> fila; //fila de pacote  
   private Semaphore mutex;// controle de exclusao mutua
   private Semaphore mutexFila;// controle de sincronizacao da fila
   private RoteadoresAdjacentes interfaceSaida;// roteadores adjacentes
   private Posicao localizacao;// posicao no espaco
   private int id_identificao;// identificador do roteador
   private ControllerDeMover ponteiro;// controlador de envio
   
   /********************************************************************************************
   * Metodo: Roteador
   * Funcao: inicializar o roteador com seus atributos basicos
   * Parametros: int id_identificao - identificador do roteador
   * Retorno: nenhum
   ********************************************************************************************/ 
   public Roteador(int id_identificao) {
        this.mutex = new  Semaphore(1);
        this.fila = new Fila();
        this.mutexFila = new Semaphore(0);
        this.id_identificao = id_identificao;
    } 
   
   /********************************************************************************************
   * Metodo: run
   * Funcao: iniciar a execucao da thread do roteador
   * Parametros: nenhum
   * Retorno: nenhum
   ********************************************************************************************/
   @Override
   public void run() {
         System.out.println("Roteador " + id_identificao + " inicializado");
         
         EncaminhamentoPorMenorDistancia();
   }     
   
   private void EncaminhamentoPorMenorDistancia() {
        try {
           encaminhamentoMenorRota();
        } catch(Exception ex) {
            ex.printStackTrace();
        }
   }
   
   private void encaminhamentoMenorRota() throws Exception {
        Pacote pacote = null;
        EstadoDeEventos Evento = EstadoDeEventos.inicio;
        while(true) {
             switch(Evento) {
                 case inicio:
                   Evento = Evento.pacoteChegou;
                 break;  
                 case EnviarPacote:
                   Node<Roteador, Posicao> next_hop = pacote.obterProximoHop();
                   checarId(next_hop);//determina se ja chegou ao destino
                   do {
                      if(next_hop != null && interfaceSaida.getRoteadorAtual() == next_hop.getValor()) {
                            CordenarEnvio enviar =  new CordenarEnvio(ponteiro); 
                            enviar.enviarPacote(this, interfaceSaida.getRoteadorAtual(), pacote);
                            enviar.start(); 
                      }
                   } while(interfaceSaida.next());
                   Evento = EstadoDeEventos.pacoteChegou;
                 break;
                 case pacoteChegou:
                    
                    DownMutex(mutexFila);
                    DownMutex(mutex);
                      pacote =  fila.desenfileirar(); 
                    UpMutex(mutex);
                    Evento = Evento.EnviarPacote;
                 break;
             }
        }
   }
   
   private void checarId(Node<Roteador, Posicao> next_hop) {
         if(next_hop == null) {
              ponteiro.reabilitarButao();
         }
   }
   
 
  /********************************************************************************************
   * Metodo: iniciarEnvio
   * Funcao: iniciar o envio de um pacote com TTL definido
   * Parametros: nenhum
   * Retorno: nenhum
   ********************************************************************************************/
   public void iniciarEnvio(Pacote pacote) {
       enfileirarPacote(pacote);
   }
   
   /********************************************************************************************
   * Metodo: enfileirarPacote
   * Funcao: inserir pacote na fila com controle de concorrencia
   * Parametros: Pacote pacote
   * Retorno: nenhum
   ********************************************************************************************/
   public void enfileirarPacote(Pacote pacote) {    
           try { 
            DownMutex(mutex);
             if(!fila.cheia()) {
                 fila.enfileirar(pacote);
                 UpMutex(mutex);
                 UpMutex(mutexFila);
             } else {
               UpMutex(mutex);
             }
           } catch(Exception ex) {
              ex.printStackTrace();
           }
   }
   
   
   public void sinalizarEventoDeChegada(Pacote pacote) {
           enfileirarPacote(pacote);
   }


   public void definirAdjacencia(RoteadoresAdjacentes interfaceSaida) {
           this.interfaceSaida = interfaceSaida;
   }
  
  /********************************************************************************************
   * Metodo: DownMutex
   * Funcao: adquirir o semaforo
   * Parametros: Semaphore semaphore
   * Retorno: nenhum
   ********************************************************************************************/
  private void DownMutex(Semaphore semaphore) {
         try {
               semaphore.acquire();
         } catch(Exception ex) {
               ex.printStackTrace();
         }
   }
   
   /********************************************************************************************
   * Metodo: UpMutex
   * Funcao: liberar o semaforo
   * Parametros: Semaphore semaphore
   * Retorno: nenhum
   ********************************************************************************************/
   private void UpMutex(Semaphore semaphore) {
       try {
              semaphore.release();
         } catch(Exception ex) {
               ex.printStackTrace();
         }
   }

   public int getId_identificao() {
         return id_identificao;
   }

   public void setPosicao(Posicao xs) {
          this.localizacao = xs;
   }

   public Posicao getPosicao() {
          return localizacao;
   }

   public void setControllerDeMover(ControllerDeMover ponteiro) {
          this.ponteiro = ponteiro;
   } 
}
