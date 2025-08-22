package com.johnvk.shared.life;

class PesudoFriend {
    private String name;
    private boolean cannotKickButtButCanKickYouOutOfMyLife;

    public PesudoFriend(String name, boolean cannotKickButtButCanKickYouOutOfMyLife) {
        this.name = name;
        this.cannotKickButtButCanKickYouOutOfMyLife = cannotKickButtButCanKickYouOutOfMyLife;
    }

    public String getName() {
        return name;
    }

    public boolean cannotKickButtButCanKickYouOutOfMyLife() {
        return cannotKickButtButCanKickYouOutOfMyLife;
    }

    public void sendMessage(String message, PesudoFriend to) throws Exception {
        if (message.toLowerCase().contains("excuse")) {
            // Throw an exception if BMK tries excuses instead
            throw new Exception("ExcuseDetectedException: Obsolete excuses are not supported. ❌");
        }
        System.out.println(this.name + " -> " + to.getName() + ": " + message);
    }
}
