JARS=xmlrpc-client-3.0rc1.jar:xmlrpc-common-3.0rc1.jar:xmlrpc-server-3.0rc1.jar:ws-commons-util-1.0.1.jar:commons-logging-1.0.4.jar

CP=.:$(JARS)

SRC=Exemplo2/*.java Exemplo2/xmlrpc/*.java Exemplo2/cliente/*.java

all: compile

compile:
	javac -cp "$(CP)" $(SRC)

server:
	java -cp "$(CP)" Exemplo2.RodarServidor

client:
	java -cp "$(CP)" Exemplo2.RequisicaoCliente
gui:
	java -cp "$(CP)" Exemplo2.CalculadoraGUI

clean:
	find . -name "*.class" -delete