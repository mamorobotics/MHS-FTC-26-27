
package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.*;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoPaths {

    private final PoseFactory p = PoseFactory.degrees();


    public final Pose startPose = p.of(24, 24, 90);


    private final Pose starttoScoreEnd = p.of(70.4818, 118.6465, 270);
    private final Pose starttoScoreControl1 = p.of(49.1775, 30.7103, 0);
    private final Pose starttoScoreControl2 = p.of(4.3269, 136.9695, 0);




    private final Pose scoreToFlowerStart =
            p.of(58.8473, 104.9719, 270);

    private final Pose scoreToFlowerEnd =
            p.of(47.3978, 134.579, 90);



    // P    A     T     H     S
    public Path startToScore() {
        return curve(startPose, starttoScoreControl1, starttoScoreControl2, starttoScoreEnd)
                .linear(startPose, starttoScoreEnd);
    }


    public Path scoreToFlower() {
        return line(
                scoreToFlowerStart,
                scoreToFlowerEnd
        ).linear(scoreToFlowerStart, scoreToFlowerEnd);
    }

}
