package com.johnvk.shared.life;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LifeApplication {

	public static void main(String[] args) {

        PesudoFriend BMK = new PesudoFriend("BMK", true);
        
        PesudoFriend JM  = new PesudoFriend("JM", false);

        try {
            // BMK sends birthday wish after a decade
            BMK.sendMessage("Hi ra, Wish you a Happy anniversary...hope everything ok on your end.", JM);

            if (BMK.cannotKickButtButCanKickYouOutOfMyLife()) {
                JM.sendMessage(
                    "\"BMK, even the compiler warns me you're deprecated… " +
                    "You ghosted for a decade, kept smoking, and now want a patch-up? " +
                    "Tell me, should I upgrade to RealFriend 2.0 or uninstall this dependency?\"",
                    BMK
                );
            } else {
                JM.sendMessage(
                    "\"Looks like the deprecation notice can finally be lifted!" +
                    "This friendship library might still have some life left. \"",
                    BMK
                );
            }

        } catch (Exception e) {
            System.out.println("JM → BMK: " + e.getMessage() + 
                               " Honesty is the only supported API version now.");
        }
		SpringApplication.run(LifeApplication.class, args);
    }

}
