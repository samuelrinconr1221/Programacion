//Marcos Rodriguez; Samuel Rincon
float angulo = 0;
float radio = 100;
String[] texto = {"A","B","C","D"};
void setup (){
 size (800,600 );
 rectMode(CENTER);
 textAlign(CENTER, CENTER);
 textSize(16);
}
void draw(){
  background (255);
  fill (0,0,255);
  ellipse(width/2, height/2, 100, 100);
  
  //girar
  translate(width/2, height/2);
  float distancia = 150;
  float movimiento = 0.03;
  int tamaño = 90 ;
  fill ( 255, 150, 0);
  noStroke();
  for ( int i = 0 ;i < 4; i ++){
   float a = angulo + HALF_PI * i;
   float x   = cos(a) * distancia;
   float y = sin(a) * distancia;
   pushMatrix();
   translate (x,y);
  // rotate(a * 2);
   fill(255,200,100);
   rect(0,0, tamaño, tamaño,10);
   fill (0);
   text(texto[i],0,0);
   popMatrix();
}  angulo += movimiento;
}