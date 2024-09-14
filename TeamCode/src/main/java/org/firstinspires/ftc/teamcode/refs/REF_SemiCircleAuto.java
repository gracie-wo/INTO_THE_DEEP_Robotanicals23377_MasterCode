//REF_SemiCircleAuto

package org.firstinspires.ftc.teamcode.refs;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous

public class REF_SemiCircleAuto extends LinearOpMode {

    // todo: write your code here
    private DcMotor frontLeft;
    private DcMotor frontRight;
    private DcMotor backRight;
    private DcMotor backLeft;

    /**
     * This function is executed when this OpMode is selected from the Driver Station.
     */
    @Override
    public void runOpMode() {
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");

        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backRight.setDirection(DcMotor.Direction.FORWARD);
        frontRight.setDirection(DcMotor.Direction.FORWARD);
        backLeft.setDirection(DcMotor.Direction.REVERSE);

        waitForStart();
        if (opModeIsActive()) {
            // Put run blocks here.
            backLeft.setPower(0.5);
            backRight.setPower(0.25);
            frontRight.setPower(0.25);
            frontLeft.setPower(0.5);

            sleep(10000);

            backLeft.setPower(0);
            backRight.setPower(0);
            frontRight.setPower(0);
            frontLeft.setPower(0);

            sleep(500);

            // backLeft.setPower(-0.5);
            // backRight.setPower(-0.5);
            // frontRight.setPower(-0.5);
            // frontLeft.setPower(-0.5);

            // sleep(1000);

            // backLeft.setPower(0);
            // backRight.setPower(0);
            // frontRight.setPower(0);
            // frontLeft.setPower(0);

            // sleep(1000);

            // frontLeft.setDirection(DcMotor.Direction.REVERSE);
            // backRight.setDirection(DcMotor.Direction.FORWARD);
            // frontRight.setDirection(DcMotor.Direction.REVERSE);
            // backLeft.setDirection(DcMotor.Direction.FORWARD);

            // backLeft.setPower(0.5);
            // backRight.setPower(0.5);
            // frontRight.setPower(0.5);
            // frontLeft.setPower(0.5);

            // sleep(1000);

            // backLeft.setPower(0);
            // backRight.setPower(0);
            // frontRight.setPower(0);
            // frontLeft.setPower(0);

            // sleep(500);

            // backLeft.setPower(-0.5);
            // backRight.setPower(-0.5);
            // frontRight.setPower(-0.5);
            // frontLeft.setPower(-0.5);

            // sleep(1000);
        }
    }
}
