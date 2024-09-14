//REF_AllButtonsTeleOp

/*
Copyright 2023 FIRST Tech Challenge Team FTC

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
associated documentation files (the "Software"), to deal in the Software without restriction,
including without limitation the rights to use, copy, modify, merge, publish, distribute,
sublicense, and/or sell copies of the Software, and to pxermit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all copies or substantial
portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
*/
package org.firstinspires.ftc.teamcode.CENTERSTAGE2023.backup;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

/**
 * This file contains an minimal example of a Linear "OpMode". An OpMode is a 'program' that runs in either
 * the autonomous or the teleop period of an FTC match. The names of OpModes appear on the menu
 * of the FTC Driver Station. When an selection is made from the menu, the corresponding OpMode
 * class is instantiated on the Robot Controller and executed.
 *
 * This particular OpMode just executes a basic Tank Drive Teleop for a PushBot
 * It includes all the skeletal structure that all linear OpModes contain.
 *
 * Remove a @Disabled the on the next line or two (if present) to add this opmode to the Driver Station OpMode list,
 * or add a @Disabled annotation to prevent this OpMode from being added to the Driver Station
 */
@TeleOp

// frontLeft is frontLeft

// frontRIght is backRight

//backRight is backLeft

public class AllButtonsTeleOp extends LinearOpMode {
    //   private Gyroscope imu;
    private DcMotor frontLeft;
    // front Left is actually back left
    private DcMotor frontRight;
    private DcMotor backRight;
    //back right is actually front left
    private DcMotor backLeft;
    //back left is back right
    // private DigitalChannel digitalTouch;
    // private DistanceSensor sensorColorRange;
    // private Servo servoTest;

    //claw stuff
    static final double INCREMENT   = 0.01;     // amount to slew servo each CYCLE_MS cycle
    static final int    CYCLE_MS    =   10;     // period of each cycle
    static final double MAX_POS     =  10.0;     // Maximum rotational position
    static final double MIN_POS     =  -10.0;     // Minimum rotational position

    // Define class members
    Servo   longClaw;
    double position = 0;
    // double  position = (MAX_POS - MIN_POS) / 2; // Start at halfway position
    //if the claw can go up
    boolean canGoUp;

    Servo shortClaw;

    //arm stuff
    private DcMotor arm;


    @Override
    public void runOpMode() {
        //   imu = hardwareMap.get(Gyroscope.class, "imu");
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");
        // digitalTouch = hardwareMap.get(DigitalChannel.class, "digitalTouch");
        // sensorColorRange = hardwareMap.get(DistanceSensor.class, "sensorColorRange");
        // servoTest = hardwareMap.get(Servo.class, "servoTest");

        // claw
        longClaw = hardwareMap.get(Servo.class, "longClaw");
        shortClaw = hardwareMap.get(Servo.class, "shortClaw");

        //arm stuff
        arm = hardwareMap.get(DcMotor.class, "arm");
        arm.setDirection(DcMotor.Direction.REVERSE);

        //   frontLeft.setDirection(DcMotor.Direction.FORWARD);
        //   backRight.setDirection(DcMotor.Direction.FORWARD);
        //   frontRight.setDirection(DcMotor.Direction.FORWARD);
        //   backLeft.setDirection(DcMotor.Direction.FORWARD);

        telemetry.addData("Status", "Initialized");
        telemetry.update();
        // Wait for the game to start (driver presses PLAY)
        waitForStart();

        // run until the end of the match (driver presses STOP)
        double yValue = 0;
        double xValue = 0;
        double zValue = 0;
        double tgtPower = 0;
        double newPower = 0;
        while (opModeIsActive()) {
            tgtPower = 0;
            yValue = this.gamepad1.left_stick_y;
            xValue = this.gamepad1.left_stick_x;
            zValue = -this.gamepad1.right_stick_x;
            newPower = 0;

            if(yValue != 0 && (xValue <0.75 && xValue > -0.75)){

                tgtPower = yValue * 0.75;
                frontLeft.setDirection(DcMotor.Direction.FORWARD);
                backRight.setDirection(DcMotor.Direction.REVERSE);
                frontRight.setDirection(DcMotor.Direction.REVERSE);
                backLeft.setDirection(DcMotor.Direction.FORWARD);

                newPower = tgtPower;

                if (zValue > 0){
                    tgtPower = tgtPower * 0.25;
                    newPower = newPower * 2;
                } else if (zValue < 0){
                    newPower = newPower * 0.25;
                    tgtPower = tgtPower * 2;
                }


                frontLeft.setPower(tgtPower);
                backLeft.setPower(tgtPower);
                backRight.setPower(newPower);
                frontRight.setPower(newPower);

            } else if(xValue != 0 && (yValue < 0.75 && yValue > -0.75)){
                tgtPower = xValue * 0.75;
                frontLeft.setDirection(DcMotor.Direction.REVERSE);
                backRight.setDirection(DcMotor.Direction.FORWARD);
                frontRight.setDirection(DcMotor.Direction.REVERSE);
                backLeft.setDirection(DcMotor.Direction.FORWARD);

                frontLeft.setPower(tgtPower);
                backLeft.setPower(tgtPower);
                backRight.setPower(tgtPower);
                frontRight.setPower(tgtPower);
            } else if((zValue != 0) && (yValue == 0) && (xValue == 0)) {
                tgtPower = zValue *0.75;
                frontLeft.setDirection(DcMotor.Direction.FORWARD);
                backRight.setDirection(DcMotor.Direction.FORWARD);
                frontRight.setDirection(DcMotor.Direction.FORWARD);
                backLeft.setDirection(DcMotor.Direction.FORWARD);

                frontLeft.setPower(tgtPower);
                backLeft.setPower(tgtPower);
                backRight.setPower(tgtPower);
                frontRight.setPower(tgtPower);
            }

            telemetry.addData("Target Power", tgtPower);
            telemetry.addData("Motor Power", frontLeft.getPower());
            telemetry.addData("Motor Power", backRight.getPower());
            telemetry.addData("Motor Power", frontRight.getPower());
            telemetry.addData("Motor Power", backLeft.getPower());
            telemetry.addData("Status", "Running");
            telemetry.update();

            tgtPower = 0;
            newPower = 0;
            frontLeft.setPower(tgtPower);
            backLeft.setPower(tgtPower);
            backRight.setPower(tgtPower);
            frontRight.setPower(tgtPower);

            //arm controls
            if(gamepad1.dpad_up == true){
                arm.setPower(0.5);
                sleep(100);

                arm.setPower(0);
            }

            if(gamepad1.dpad_down == true){
                arm.setPower(-0.5);
                sleep(100);

                arm.setPower(0);
            }

            if(gamepad1.dpad_right == true){
                arm.setPower(0.25);
                sleep(100);

                arm.setPower(0);
            }

            if(gamepad1.dpad_left == true){
                arm.setPower(-0.25);
                sleep(100);

                arm.setPower(0);
            }


            //claw controls
            if(gamepad1.a == true && gamepad1.x == true && gamepad1.right_bumper == true){
                longClaw.setPosition(1);
                telemetry.addData(">", "Down");
                telemetry.update();

                shortClaw.setPosition(0);

                arm.setPower(0);
                sleep(600);

                arm.setPower(0.5);
                sleep(1000);

                arm.setPower(0);
            }

            //long claw
            if(gamepad1.b == true){
                longClaw.setPosition(0.5);
                telemetry.addData(">", "Up");
                telemetry.update();
            }

            if(gamepad1.a == true){
                longClaw.setPosition(1);
                telemetry.addData(">", "Down");
                telemetry.update();
            }

            if(gamepad1.a == true && gamepad1.right_bumper == true){
                longClaw.setPosition(1);
                telemetry.addData(">", "Down");
                telemetry.update();

                arm.setPower(0);
                sleep(600);

                arm.setPower(0.5);
                sleep(1000);

                arm.setPower(0);
            }

            if(gamepad1.b == true && gamepad1.right_bumper == true){
                longClaw.setPosition(0.5);
                telemetry.addData(">", "Up");
                telemetry.update();

                arm.setPower(0);
                sleep(600);

                arm.setPower(0.5);
                sleep(200);

                arm.setPower(0);
            }

            //shortClaw
            if(gamepad1.y == true){
                shortClaw.setPosition(0.75);
                telemetry.addData(">", "Up");
                telemetry.update();
            }

            if(gamepad1.x == true){
                shortClaw.setPosition(0);
                telemetry.addData(">", "Down");
                telemetry.update();
            }

            if(gamepad1.x == true && gamepad1.right_bumper == true){
                shortClaw.setPosition(0);
                telemetry.addData(">", "Down");
                telemetry.update();

                arm.setPower(0);
                sleep(600);

                arm.setPower(0.5);
                sleep(1000);

                arm.setPower(0);
            }

            if(gamepad1.y == true && gamepad1.right_bumper == true){
                shortClaw.setPosition(0.75);
                telemetry.addData(">", "Up");
                telemetry.update();

                arm.setPower(0);
                sleep(600);

                arm.setPower(0.5);
                sleep(200);

                arm.setPower(0);
            }


        }
    }
}

