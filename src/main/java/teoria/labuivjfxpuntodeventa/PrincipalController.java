package teoria.labuivjfxpuntodeventa;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PrincipalController {
    
    @FXML
    private BorderPane root;

    @FXML
    protected void onAbrirVentanaProductosClick(){

    try{
        //Crea el cargador del archivo FXML que contiene la interfaz
        //de la ventana de productos.
        FXMLLoader loader = new FXMLLoader(getClass().getResource("productos-view.fxml"));
        
        //Carga el archivo FXML en memoria y obtiene el nodo raiz 
        //de la interfaz grafica.
        Parent root = loader.load();
        
        //
        Stage stage = new Stage();
        
        //Crea un nuevo Stage, es decir, una nueva ventana independiente.
        stage.setTitle("Gestion de Productos");
        
        //Crea una nueva escena usando como contenido el nodo raiz cargado
        //desde el archivo FXML y la asigna al Stage
        stage.setScene(new Scene(root));
        
        //Muestra la nueva ventana en pantalla
        stage.show();
    }catch (IOException e){
        //Imprime en consola el detalle del error en caso de que 
        //el archivo FXML no se encuentren o no pueda cargarse
        e.printStackTrace();
    }
  }

  /**
   * Abre una ventana secundaria ligada a la ventana principal.
   * @param event Evento generado al hacer clic en el botón.
   */
    
    @FXML
    private void onAbrirVentanaAcercaDeClick(){
    try {
        // Carga el archivo FXML de la ventana secundaria
        FXMLLoader loader = new FXMLLoader(getClass().getResource("acercade-view.fxml"));
        Parent rootSecundario = loader.load();
        
        // Crea el Stage de la ventana secundaria
        Stage ventanaAcercaDe = new Stage();
        ventanaAcercaDe.setTitle("Acerca De...");
        ventanaAcercaDe.setScene(new Scene(rootSecundario));
        
        // Obtiene la ventana principal actual
        Stage ventanaPrincipal = (Stage) root.getScene().getWindow();
        
        // Liga la ventana secundaria con la principal
        ventanaAcercaDe.initOwner(ventanaPrincipal);
        
        // Define que sea modal respecto a la principal
        ventanaAcercaDe.initModality(Modality.WINDOW_MODAL);
        
        // Muestra la ventana y espera a que se cierre
        ventanaAcercaDe.showAndWait();
     }catch (IOException e){
         e.printStackTrace();
     }
    }
}
