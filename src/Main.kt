//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    var moyenne : Float=0f
    var record : Int =2000
       println("Veuillez saisir le ping cible :")
       var ping = readln().toInt();
       var pinactuel : Int
        for (i in 1..5) {
            println("Veuillez entrer votre ping actuel :")
            pinactuel = readln().toInt();
            if(pinactuel<record ){
                record = pinactuel
            }
            moyenne = pinactuel+moyenne
        }
         moyenne = moyenne/5
         println("La moyenne des pings saisir est =$moyenne")
         println("Le ping le plus trouver est =$record")
         if(moyenne<=ping){
             println("Connexion Stable")
         }else{
             println("Connexion instable")
         }
    }
