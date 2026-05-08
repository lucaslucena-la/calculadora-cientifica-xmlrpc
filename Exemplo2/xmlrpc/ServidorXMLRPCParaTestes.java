package Exemplo2.xmlrpc;

import org.apache.xmlrpc.server.PropertyHandlerMapping;
import org.apache.xmlrpc.server.XmlRpcServer;
import org.apache.xmlrpc.webserver.WebServer;

public class ServidorXMLRPCParaTestes {

    private static ServidorXMLRPCParaTestes euMesmo = null;

    private ServidorXMLRPCParaTestes() {
        try {
         
            WebServer server = new WebServer(8185);//Cria um servidor na porta
            XmlRpcServer servidor = server.getXmlRpcServer(); //Pega o servidor XmlRpc
            PropertyHandlerMapping phm = new PropertyHandlerMapping();
            phm.addHandler("Calc", Calculadora.class);//adiciona o novo handler (manipulador) ao phm
            servidor.setHandlerMapping(phm);//define o handler do servidor
            server.start();//inicia o servidor

            System.out.println("Servidor Online");
        } catch (Exception exception) {
            System.err.println("JavaServer: " + exception);
        }
    }

    //cria uma instância do servidor, apenas 1
    public static ServidorXMLRPCParaTestes obterInstância() {
        if (euMesmo == null) {
            euMesmo = new ServidorXMLRPCParaTestes();
        }
        return euMesmo;
    }

}
