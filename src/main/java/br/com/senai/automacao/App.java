package br.com.senai.automacao;

import org.eclipse.paho.client.mqttv3.*; // Biblioteca MQTT
import org.json.JSONObject;

public class App {

    public static void main(String[] args) throws MqttException {

        // Define o endereço do Broker MQTT
        String broker = "tcp://broker.hivemq.com:1883";

        // ID único do cliente Java (boa prática)
        MqttClient client = new MqttClient(broker, "JavaBackend_Motor");

        // Conecta ao broker
        client.connect();
        System.out.println("Conectado ao Broker MQTT!");

        // Inscreve-se no tópico usado no ESP32
        client.subscribe("senai/vinicius/motor/dados", (topic, msg) -> {

            // Converte a mensagem recebida (byte[]) para String
            String payload = new String(msg.getPayload());

            // Exibe no console conforme exigido na prova
            System.out.println("Dados de Telemetria Coletados com Sucesso: " + payload);
        });
    }
}