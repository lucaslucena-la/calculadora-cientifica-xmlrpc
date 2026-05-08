package Exemplo2.xmlrpc;

import java.net.URL;
import org.apache.xmlrpc.XmlRpcException;

import org.apache.xmlrpc.client.XmlRpcClient;
import org.apache.xmlrpc.client.XmlRpcClientConfigImpl;

public class ClienteXmlRpc {
	
	private static final String urlServidor = "http://localhost:8185";
	private XmlRpcClient xmlrpc;

    public ClienteXmlRpc() { 
    	try {
    		XmlRpcClientConfigImpl configuraçãoCliente = new XmlRpcClientConfigImpl();//objeto de configuracao do cliente generico
    		configuraçãoCliente.setServerURL(new URL(urlServidor)); //cria a URL e defino para o cliente
    		
    		xmlrpc = new XmlRpcClient(); //cria o cliente
    		xmlrpc.setConfig(configuraçãoCliente);//seta as configurações
    		
    	} catch (Exception exception) {
    		exception.printStackTrace();
    	}
    }

    //metodo que executa o metodo remoto
    public Object executar(String comando, Object[] parametros) { 
    	try {
			Object resposta = xmlrpc.execute(comando, parametros);
			return resposta;
		} catch (XmlRpcException e) {
			e.printStackTrace();
			return null;
		}
    }
    

}

