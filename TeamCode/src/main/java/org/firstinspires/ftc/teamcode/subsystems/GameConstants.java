package org.firstinspires.ftc.teamcode.subsystems;

public class GameConstants {
    Alliance ALLIANCE;
    Hives ACTIVE_HIVE;

    public GameConstants(Alliance alliance) {
        ALLIANCE = alliance;

        if (ALLIANCE == Alliance.BLUE) {
            ACTIVE_HIVE = Hives.BLUE_REAR;
        } else {
            ACTIVE_HIVE = Hives.RED_AUDIENCE;
        }
    }

    // update from scoring (switch sides)
    public void updateActiveHive() {
        switch (ACTIVE_HIVE) {
            case BLUE_REAR:
                ACTIVE_HIVE = Hives.BLUE_AUDIENCE;
            case BLUE_AUDIENCE:
                ACTIVE_HIVE = Hives.BLUE_REAR;
            case RED_REAR:
                ACTIVE_HIVE = Hives.RED_AUDIENCE;
            case RED_AUDIENCE:
                ACTIVE_HIVE = Hives.RED_REAR;
        }
    }
}
