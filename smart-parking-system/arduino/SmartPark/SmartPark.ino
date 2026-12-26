#include <SPI.h>
#include <Ethernet.h>

const int photoResistorOne = A0;
const int photoResistorTwo = A1;
const int photoResistorThree = A2;

const int digitalPinOne = 7;
const int digitalPinTwo = 6;
const int digitalPinThree = 5;

const int lightLevel = 500;

byte mac[] = { 0xDE, 0xAD, 0xBE, 0xEF, 0xFE, 0xED };  // Random MAC
IPAddress ip(192, 168, 1, 177);        // Arduino IP
IPAddress server(192, 168, 1, 10);   // PC's IP

EthernetClient client;

void setup() {
  pinMode(photoResistorOne, INPUT);
  pinMode(photoResistorTwo, INPUT);
  pinMode(photoResistorThree, INPUT);

  pinMode(digitalPinOne, OUTPUT);
  pinMode(digitalPinTwo, OUTPUT);
  pinMode(digitalPinThree, OUTPUT);

  digitalWrite(digitalPinOne, LOW);
  digitalWrite(digitalPinTwo, LOW);
  digitalWrite(digitalPinThree, LOW);

  Ethernet.begin(mac, ip);
  delay(1000); // Intilaize ethernet

  if(client.connect(server, 5000)) { // send message
    client.println("Arduino Connected");
  }
}

void loop() {
  int lightValueOne = analogRead(photoResistorOne);
  int lightValueTwo = analogRead(photoResistorTwo);
  int lightValueThree = analogRead(photoResistorThree);
  client.println(" ");
  client.println("---------------------------");

  if(lightValueOne < lightLevel) {
    digitalWrite(digitalPinOne, HIGH);
    client.println("Parking One: Occupied");
  }
  else {
    digitalWrite(digitalPinOne, LOW);
    client.println("Parking One: Free");
  }

  if(lightValueTwo < lightLevel) {
    digitalWrite(digitalPinTwo, HIGH);
    client.println("Parking Two: Occupied");
  }
  else {
    digitalWrite(digitalPinTwo, LOW);
    client.println("Parking Two: Free");
  }

  if(lightValueThree < lightLevel) {
    digitalWrite(digitalPinThree, HIGH);
    client.println("Parking Three: Occupied");
  }
  else {
    digitalWrite(digitalPinThree, LOW);
    client.println("Parking Three: Free");
  }

  client.println("---------------------------");
  
  delay(1000);
}
