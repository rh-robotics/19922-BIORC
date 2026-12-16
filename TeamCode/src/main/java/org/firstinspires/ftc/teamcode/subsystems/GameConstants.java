package org.firstinspires.ftc.teamcode.subsystems;

public class GameConstants {
    Alliance ALLIANCE;
    Hive ACTIVE_HIVE;
    Hive[] scorableHives;

    public GameConstants(Alliance alliance) {
        ALLIANCE = alliance;

        if (ALLIANCE == Alliance.BLUE) {
            ACTIVE_HIVE = Hive.BLUE_SCORING;
            scorableHives = new Hive[] {Hive.BLUE_SCORING, Hive.BLUE_AUDIENCE};
        } else {
            ACTIVE_HIVE = Hive.RED_AUDIENCE;
            scorableHives = new Hive[] {Hive.RED_SCORING, Hive.RED_AUDIENCE};
        }
    }

    // update from scoring (switch sides)
    public void updateActiveHive() {
        switch (ACTIVE_HIVE) {
            case BLUE_SCORING:
                ACTIVE_HIVE = Hive.BLUE_AUDIENCE;
            case BLUE_AUDIENCE:
                ACTIVE_HIVE = Hive.BLUE_SCORING;
            case RED_SCORING:
                ACTIVE_HIVE = Hive.RED_AUDIENCE;
            case RED_AUDIENCE:
                ACTIVE_HIVE = Hive.RED_SCORING;
        }
    }

    public boolean scorableHive(Hive hive) {
        if (ALLIANCE == Alliance.BLUE) {
            return hive.equals(Hive.BLUE_AUDIENCE) || hive.equals(Hive.BLUE_SCORING);
        } else {
            return hive.equals(Hive.RED_AUDIENCE) || hive.equals(Hive.RED_SCORING);
        }
    }
}
