const int tempPin = A0, led = 8, buzzerPin = 7;
const float limit = 30.0;
void setup() {
  pinMode(buzzerPin, OUTPUT);
  pinMode(led, INPUT);
  Serial.begin(9600);
}
void loop() {
  int reading = analogRead(tempPin);
  float volts = reading * 5.0 / 1024.0;
  float tempC = (volts - 0.5) * 100.0;
  Serial.print(tempC, 1);
  Serial.println(" C");
  if (tempC > limit) {
    digitalWrite(led, HIGH);
    digitalWrite(buzzerPin, HIGH);
    Serial.println("High Temperature Alert!");
    //tone(buzzerPin, 1000);
  } else {
    digitalWrite(led, HIGH);
    digitalWrite(buzzerPin, HIGH);
    //noTone(buzzerPin);
  }
  delay(1000);
}