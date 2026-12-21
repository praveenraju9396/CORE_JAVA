package com.staticvsinstance;
// wap to print Indian cricket team info
public class P02 {

    static int countryId;
    static String countryName;

    int playerId;
    String playerName;

    static void main() {
        System.out.println("main method started ");


        System.out.println("**************************");
        P02 dhoni = new P02();
        countryId=1;
        countryName="bharat";
        System.out.println("country id for cricket player:"+ countryId);
        System.out.println("country name  for cricket player:"+ countryName);
        dhoni.playerId=7;
        dhoni.playerName="dhoni";
        System.out.println("the player id is: "+dhoni.playerId);
        System.out.println("the player name is: "+dhoni.playerName);
        System.out.println("************************");


        System.out.println("**************************");
        P02 kohli = new P02();
        countryId=1;
        countryName="bharat";
        System.out.println("country id for cricket player:"+ countryId);
        System.out.println("country name  for cricket player:"+ countryName);
        kohli.playerId=18;
        kohli.playerName="king kohli";
        System.out.println("the player id is: "+kohli.playerId);
        System.out.println("the player name is: "+kohli.playerName);
        System.out.println("************************");

        System.out.println("**************************");
        P02 rohith = new P02();
        countryId=2;
        countryName="india";
        System.out.println("country id for cricket player:"+ countryId);
        System.out.println("country name  for cricket player:"+ countryName);
        rohith.playerId=45;
        rohith.playerName="rohith sharma";
        System.out.println("the player id is: "+rohith.playerId);
        System.out.println("the player name is: "+rohith.playerName);
        System.out.println("************************");

        System.out.println("main method ended");

    }
}


/*
it is possible to change the static data--------------->yes we can change its not final
java executes line by line so country id and countryname are not applicable to dhoni and kohli objects.

 */
