package org.firstinspires.ftc.teamcode.main;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class TeleOpMain extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {

        int rotateRod = 0;
        int rotateIntake = 0;

        // Declare our motors
        // Make sure your ID's match your configuration
        DcMotor frontLeft = hardwareMap.dcMotor.get("frontLeft");
        DcMotor backLeft = hardwareMap.dcMotor.get("backLeft");
        DcMotor frontRight = hardwareMap.dcMotor.get("frontRight");
        DcMotor backRight = hardwareMap.dcMotor.get("backRight");

        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        //arm
        DcMotor FRArm = hardwareMap.get(DcMotor.class, "FRArm");
        DcMotor FLArm = hardwareMap.get(DcMotor.class, "FLArm");

        DcMotor sampleArm = hardwareMap.get(DcMotor.class, "sampleArm");

        DcMotor hanging = hardwareMap.get(DcMotor.class, "hanging");

        Servo intakeR = hardwareMap.get(Servo.class, "frontClawR");
        Servo intakeL = hardwareMap.get(Servo.class, "frontClawL");

        Servo frontRodR = hardwareMap.get(Servo.class, "frontRodR");
        Servo frontRodL = hardwareMap.get(Servo.class, "frontRodL");

        CRServo rodRotateL = hardwareMap.get(CRServo.class, "rodRotateL");
        CRServo rodRotateR = hardwareMap.get(CRServo.class, "rodRotateR");

        Servo rodIntakeR = hardwareMap.get(Servo.class, "rodIntakeR");
        Servo rodIntakeL = hardwareMap.get(Servo.class, "rodIntakeL");

        FRArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        FRArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FRArm.setTargetPosition(0);
        FRArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        FRArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        FRArm.setDirection(DcMotorSimple.Direction.REVERSE);

        FLArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        FLArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FLArm.setTargetPosition(0);
        FLArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        FLArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        sampleArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        sampleArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        sampleArm.setTargetPosition(0);
        sampleArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        sampleArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        sampleArm.setDirection(DcMotorSimple.Direction.REVERSE);

        hanging.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // Reverse the right side motors. This may be wrong for your setup.
        // If your robot moves backwards when commanded to go forwards,
        // reverse the left side instead.
        // See the note about this earlier on this page.
        frontRight.setDirection(DcMotorSimple.Direction.REVERSE);
        backRight.setDirection(DcMotorSimple.Direction.REVERSE);

        // Retrieve the IMU from the hardware map
        IMU imu = hardwareMap.get(IMU.class, "imu");
        // Adjust the orientation parameters to match your robot
        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD));
        // Without this, the REV Hub's orientation is assumed to be logo up / USB forward
        imu.initialize(parameters);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {
            rodRotateL.setPower(0);

            double y = gamepad1.left_stick_y; // Remember, Y stick value is reversed
            double x = -gamepad1.left_stick_x;
            double rx = -gamepad1.right_stick_x;

            telemetry.addData("Status", "Running");
            telemetry.update();

            // This button choice was made so that it is hard to hit on accident,
            // it can be freely changed based on preference.
            // The equivalent button is start on Xbox-style controllers.
            if (gamepad1.options) {
                imu.resetYaw();
            }

            if (gamepad2.options){
                imu.resetYaw();
            }

            double botHeading = 0.0;

            // Rotate the movement direction counter to the bot's rotation
            double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
            double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);

            rotX = rotX * 1.1;  // Counteract imperfect strafing

            // Denominator is the largest motor power (absolute value) or 1
            // This ensures all the powers maintain the same ratio,
            // but only if at least one is out of the range [-1, 1]
            double denominator = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);
            double frontLeftPower = (rotY + rotX + rx) / denominator;
            double backLeftPower = (rotY - rotX + rx) / denominator;
            double frontRightPower = (rotY - rotX - rx) / denominator;
            double backRightPower = (rotY + rotX - rx) / denominator;

            frontLeft.setPower(frontLeftPower* 0.75);
            backLeft.setPower(backLeftPower* 0.75);
            frontRight.setPower(frontRightPower* 0.75);
            backRight.setPower(backRightPower* 0.75);

            //EXTRA CONTROLS CODE DOWN HERE!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

            if (gamepad1.dpad_up){
                sampleArm.setPower(0.5);
            }

            if(!gamepad1.dpad_up && !gamepad1.dpad_down){
                sampleArm.setPower(0);
            }

            if (gamepad1.dpad_down){
                sampleArm.setPower(-0.5);
            }


            if (gamepad1.dpad_right){
                sampleArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                sampleArm.setTargetPosition(0);
                sampleArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                sampleArm.setPower(1);
            }

            if(gamepad1.a){
                intakeL.setPosition(1);
                intakeR.setPosition(0);

            }

            if(gamepad1.b){
                intakeL.setPosition(0.9);
                intakeR.setPosition(0.1);
            }

            if(gamepad1.x){
                if(rotateIntake % 2 == 0) {
                    //DOES NOT WORK YET!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!11
                    rodIntakeL.setPosition(0);
                    rodIntakeR.setPosition(0);
                } else {
                    rodIntakeL.setPosition(1);
                    rodIntakeR.setPosition(1);
                }

                rotateIntake++;
            }

//gamepad2_____________________________________________________________________________

            if(gamepad2.b){
                frontRodL.setPosition(0.3);
                frontRodR.setPosition(0.7);
            }

            if(gamepad2.a){
                frontRodL.setPosition(0);
                frontRodR.setPosition(1);
            }


            if(gamepad2.x){
                if(rotateRod % 2 == 0) {
                    rodRotateL.setPower(-0.75);
                    rodRotateR.setPower(-0.75);
                    sleep(1000);

                    rodRotateL.setPower(0);
                    rodRotateR.setPower(0.75);
                } else {
                    rodRotateL.setPower(0.75);
                    rodRotateR.setPower(0.75);
                    sleep(1000);

                    rodRotateL.setPower(0);
                    rodRotateR.setPower(0.75);
                }

                rotateRod++;
            }


            if (gamepad2.dpad_up){
                FRArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                FRArm.setTargetPosition(800);
                FRArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                FRArm.setPower(1);

                FLArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                FLArm.setTargetPosition(800);
                FLArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                FLArm.setPower(1);
            }

            if (gamepad2.dpad_right){
                FRArm.setPower(1);
                FLArm.setPower(1);

                sleep(200);

                FRArm.setPower(0);
                FLArm.setPower(0);
            }

            if (gamepad2.dpad_left){
                FRArm.setPower(-1);
                FLArm.setPower(-1);

                sleep(200);

                FRArm.setPower(0);
                FLArm.setPower(0);
            }

            if (gamepad2.dpad_down){
                FRArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                FRArm.setTargetPosition(0);
                FRArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                FRArm.setPower(1);

                FLArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                FLArm.setTargetPosition(0);
                FLArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                FLArm.setPower(1);
            }

            if (gamepad2.right_bumper){
                FRArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                FRArm.setTargetPosition(800);
                FRArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                FRArm.setPower(1);

                FLArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                FLArm.setTargetPosition(800);
                FLArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                FLArm.setPower(1);

                sleep(200);

                hanging.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                hanging.setTargetPosition(1000);
                hanging.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                hanging.setPower(1);
            }


            if(gamepad2.left_bumper){
                hanging.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                hanging.setTargetPosition(0);
                hanging.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                hanging.setPower(-1);

                sleep(200);

                FRArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                FRArm.setTargetPosition(0);
                FRArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                FRArm.setPower(-1);

                FLArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                FLArm.setTargetPosition(0);
                FLArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                FLArm.setPower(-1);
            }

            if(!gamepad2.right_bumper && !gamepad2.left_bumper){
                hanging.setPower(0);
            }

        }


    }
}
