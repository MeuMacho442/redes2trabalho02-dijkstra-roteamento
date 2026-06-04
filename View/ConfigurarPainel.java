/************************************************************************************************
*Autor............: Gustavo Henrique Oliveira Fernandes
*Matricula........: 202410104
*Inicio...........: 29/08/2026
*Ultima alteracao.: 29/08/2026
*Nome.............: ConfigurarPainel
*Funcao...........: gerenciar a construcao e interacao dos componentes do painel lateral,
*                   incluindo entradas de dados, selecao de versoes, exibicao de informacoes
*                   e controle de eventos associados a interface grafica
**************************************************************************************************/


package View;

import javafx.scene.layout.Pane;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.application.Platform;
import javafx.scene.text.FontWeight;
import javafx.scene.text.FontPosture;
import Controller.funcaoAltaOrdem; 
import Controller.funcaoAltaOrdemEditar;
import javafx.scene.control.TextFormatter;


public class ConfigurarPainel {
     private Pane painel;
     private ComboBox<String> selecionar;
     private Pane paneTextoReceptor;
     private VBox sequenciaArranjo;
     private Button comecar;
     private TextField textoInput1;
     private TextField textoInput2;
     private TextField textoTTL;
     private Spinner<Integer> spinner;
     private Button EditarRede;
     private JanelaEditarSubrede janelaPopUp;
     private Aviso aviso;
     private int estado = 0;
     
     /********************************************************************************************
     * Metodo: ConfigurarPainel (construtor)
     * Funcao: inicializa os componentes principais do painel e aciona o gerenciamento central
     * Parametros: painel - referencia ao painel base da interface
     * Retorno: nenhum
     ********************************************************************************************/
     public ConfigurarPainel(Pane painel) {
            this.painel = painel;
            this.aviso = new Aviso();
            this.sequenciaArranjo = new VBox(50);
            centralGerenciamento();
            
     } 
     
     /********************************************************************************************
     * Metodo: centralGerenciamento
     * Funcao: coordena a inicializacao estrutural do painel, incluindo layout, botoes,
     *         campos de entrada e elementos informativos
     * Parametros: nenhum
     * Retorno: vazio
     ********************************************************************************************/
     public void centralGerenciamento() {
               rearranjarPainel();
               configurarHBox();
               estruturarButaoEditar();
               estruturarButao();        
               painel.getChildren().add(sequenciaArranjo);
     }//fim do metodo centralGerenciamento
      
     private void estruturarButaoEditar() {
               String cor = "#C0C0C0";
               String cor_fundo = "black";
               String tamanho_fonte = "12";
               String fonte = "ARIAL";
               String radius = "6";
               double largura = 120;
               double altura = 20;
               double larguraPainel = 200; 
               double posicaoX = (larguraPainel-largura)/2;
               double posicaoY =  400;
               String title = "Editar SubRede";
               this.EditarRede = configurarButaoEnvio(cor, cor_fundo, tamanho_fonte, fonte, radius, posicaoX, posicaoY, largura, altura, title);
               painel.getChildren().add(EditarRede);
     } //fim do metodo estruturarButao 
      
     /********************************************************************************************
     * Metodo: estruturarButao
     * Funcao: cria e posiciona o botao principal de execucao ("comecar") no painel
     * Parametros: nenhum
     * Retorno: vazio
     ********************************************************************************************/
     private void estruturarButao() {
               String cor = "#C0C0C0";
               String cor_fundo = "black";
               String tamanho_fonte = "12";
               String fonte = "ARIAL";
               String radius = "6";
               double largura = 120;
               double altura = 20;
               double larguraPainel = 200; 
               double posicaoX = (larguraPainel-largura)/2;
               double posicaoY =  450;
               String title = "comecar";
               this.comecar = configurarButaoEnvio(cor, cor_fundo, tamanho_fonte, fonte, radius, posicaoX, posicaoY, largura, altura, title);
               painel.getChildren().add(comecar);
     } //fim do metodo estruturarButao
  
     
     
     /********************************************************************************************
     * Metodo: editarTexto
     * Funcao: atualiza dinamicamente o valor do contador de pacotes exibido
     * Parametros: contador - quantidade atual de pacotes
     * Retorno: vazio
     ********************************************************************************************/
     public void editarTexto(String mensagem) {
        Platform.runLater(() -> {
            
        });
          
     }//fim do metodo editarTexto
   
     

     /********************************************************************************************
     * Metodo: configurarHBox
     * Funcao: organiza os campos de entrada de emissor e receptor no layout vertical
     * Parametros: nenhum
     * Retorno: vazio
     ********************************************************************************************/
     private void configurarHBox() {
              sequenciaArranjo.setLayoutY(250);	
              sequenciaArranjo.getChildren().addAll(configurarEnvio("Emissor", 0));
              sequenciaArranjo.getChildren().addAll(configurarEnvio("Receptor", 1));
     } //fim do metodo configurarHBox

     /********************************************************************************************
     * Metodo: rearranjarPainel
     * Funcao: define estilo, dimensoes e posicionamento base do painel
     * Parametros: nenhum
     * Retorno: vazio
     ********************************************************************************************/
     private void rearranjarPainel() {
 	      painel.setStyle("-fx-background-color: #f3f3f3;" + "-fx-background-radius: 10;");
              painel.setLayoutY(0);
              painel.setPrefSize(200, 650);  
     } //fim do metodo rearranjarPainel


     /********************************************************************************************
     * Metodo: configurarEnvio
     * Funcao: cria um campo de entrada associado a um rotulo (emissor/receptor/TTL)
     * Parametros: nome - identificador textual do campo
     *             idInput - indice que define qual campo sera atribuido
     * Retorno: Pane contendo os elementos configurados
     ********************************************************************************************/
     private Pane configurarEnvio(String nome, int idInput) {
             Pane paneTexto = new Pane();
             paneTexto.setPrefSize(200, 12);  
             paneTexto.setLayoutY(100);
             TextField textField = setText(); 
             
             configurarTexto(paneTexto, nome);
             paneTexto.getChildren().add(textField); 
             if(idInput == 0) {
                textoInput1 = textField;
             } else if(idInput == 1) {
                textoInput2 = textField;
             } else {
                textoTTL = textField;
             }
             return paneTexto;  	  
     }

    /********************************************************************************************
     * Metodo: setText
     * Funcao: instancia e configura um campo de texto padrao
     * Parametros: nenhum
     * Retorno: objeto TextField configurado
     ********************************************************************************************/
    private TextField setText() { 
           TextField texto = new TextField();
           texto.setPrefSize(50, 12);
           texto.setLayoutY(5);
           texto.setLayoutX(100+20);
           return texto;
    } //fim do metodo setText

    /********************************************************************************************
     * Metodo: configurarTexto
     * Funcao: adiciona um rotulo estilizado a um painel
     * Parametros: pane - container do texto
     *             nome - conteudo textual
     * Retorno: vazio
     ********************************************************************************************/
    private void configurarTexto(Pane pane, String nome) {  
             Label TextoEmissor = new Label(nome);
             TextoEmissor.setTextFill(Color.GREEN);
             TextoEmissor.setFont(Font.font("Arial", FontWeight.BOLD, 16));
             TextoEmissor.setLayoutX(20);
             TextoEmissor.setLayoutY(6);
             pane.getChildren().add(TextoEmissor);  
     } //fim do metodo configurarTexto

     
    /********************************************************************************************
     * Metodo: configurarButaoEnvio
     * Funcao: cria um botao com propriedades visuais customizadas
     * Parametros: propriedades de estilo e dimensoes
     * Retorno: objeto Button configurado
     ********************************************************************************************/
    private Button configurarButaoEnvio(String cor, String cor_fundo, String tamanho_fonte, String fonte, String radius, double x, double y, double largura, double altura, String title) {
          Button butao = new Button(title);
          butao.setLayoutX(x); butao.setLayoutY(y);
          butao.setPrefSize(largura, altura);
          butao.setStyle(
               "-fx-background-color: " + cor + ";" +
               "-fx-text-fill: " +  cor_fundo +  ";" +
               "-fx-font-size: " + tamanho_fonte + ";" +
               "-fx-font-family: " + fonte + ";" +
               "-fx-background-radius: " + radius + ";"  
          );
          return butao;
    }//fim do metodo configurarButaoEnvio


    /********************************************************************************************
    * Metodo: getInput
    * Funcao: retorna o valor digitado nos campos de entrada
    * Parametros: opcao - define qual campo sera retornado
    * Retorno: String contendo o valor inserido
    ********************************************************************************************/
    public String getInput(int opcao) {
         if(opcao == 0) {
             return textoInput1.getText();
         }
         return textoInput2.getText();
    }//fim do metodo getInput
    
    
    public String getInputComboBox() {
         return selecionar.getValue();
    }
    
    public Integer getInputSpinner() {
          if(spinner == null) {
             return 0;
          }
          return spinner.getValue();
    }
    
    
    /********************************************************************************************
     * Metodo: setAcaoButao
     * Funcao: define comportamento do botao principal com base em uma funcao de alta ordem
     * Parametros: funcao - acao a ser executada
     * Retorno: vazio
     ********************************************************************************************/
    public void setAcaoButao(funcaoAltaOrdem funcao) {
         
            comecar.setOnMouseEntered(e -> {
                   costumizar(
                      "lightblue", "black", "12", "Arial", "6", comecar  
                   );
            }); 
            comecar.setOnMouseExited(e -> {
                    costumizar(
                         "#C0C0C0", "black", "12", "ARIAL", "6", comecar
                    );

            });
            comecar.setOnMousePressed(e -> {
                   costumizar(
                         "#C0C0C0", "black", "12", "ARIAL", "6", comecar
                   );
                   
            });
            comecar.setOnMouseReleased(e -> {
                   costumizar(
                         "#C0C0C0", "black", "12", "ARIAL", "6", comecar
                   );
                   
            });
            comecar.setOnAction(e -> {
                  comecar.setDisable(true);
                     
                  new Thread(() -> {
                     funcao.implementarAcao();    
                  }).start();  
             });
             
    } // fim do metodo setAcaoButao

    public void desabilitarButao() {
          EditarRede.setDisable(true);
    }
    
    
    public void setAcaoButaoEditar(funcaoAltaOrdemEditar w) {
         
            EditarRede.setOnMouseEntered(e -> {
                   costumizar(
                      "lightblue", "black", "12", "Arial", "6",  EditarRede  
                   );
            }); 
            EditarRede.setOnMouseExited(e -> {
                    costumizar(
                         "#C0C0C0", "black", "12", "ARIAL", "6",  EditarRede
                    );

            });
            EditarRede.setOnMousePressed(e -> {
                   costumizar(
                         "#C0C0C0", "black", "12", "ARIAL", "6",  EditarRede
                   );
                   
            });
            EditarRede.setOnMouseReleased(e -> {
                   costumizar(
                         "#C0C0C0", "black", "12", "ARIAL", "6",  EditarRede
                   );
            });
            EditarRede.setOnAction(e -> {
                     janelaPopUp = new JanelaEditarSubrede();
                     janelaPopUp.iniciarTela();
                     janelaPopUp.definirEvento(w);
                     janelaPopUp.start();
            });
             
    }

  
    /********************************************************************************************
     * Metodo: reablitarButao
     * Funcao: reativa o botao principal apos execucao
     * Parametros: nenhum
     * Retorno: vazio
     ********************************************************************************************/
    public void reablitarButao() {
             comecar.setDisable(false);
              EditarRede.setDisable(false);
    } //fim do metodo reablitarButao

    /********************************************************************************************
     * Metodo: costumizar
     * Funcao: aplica estilo customizado a um botao
     * Parametros: propriedades visuais e botao alvo
     * Retorno: vazio
     ********************************************************************************************/     
    private void costumizar(String x, String y, String z, String w, String r, Button k) {
             k.setStyle(
                      "-fx-background-color: " + x + ";" +
                      "-fx-text-fill: " +  y +  ";" +
                      "-fx-font-size: " + z + ";" +
                      "-fx-font-family: " + w + ";" +
                      "-fx-background-radius: " + r + ";"  
            );
    }//fim do metodo costumizar
} 
