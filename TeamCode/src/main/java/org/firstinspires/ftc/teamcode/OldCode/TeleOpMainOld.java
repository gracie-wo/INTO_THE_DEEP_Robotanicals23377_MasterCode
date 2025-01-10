package org.firstinspires.ftc.teamcode.OldCode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;

@TeleOp
public class TeleOpMainOld extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        // Declare our motors
        // Make sure your ID's match your configuration
        DcMotor frontLeft = hardwareMap.dcMotor.get("frontLeft");
        DcMotor backLeft = hardwareMap.dcMotor.get("backLeft");
        DcMotor frontRight = hardwareMap.dcMotor.get("frontRight");
        DcMotor backRight = hardwareMap.dcMotor.get("backRight");

        //arm
        DcMotor arm = hardwareMap.get(DcMotor.class, "arm");

        Servo armStick = hardwareMap.get(Servo.class, "armStick");
        Servo claw = hardwareMap.get(Servo.class, "claw");

        DcMotor hanging = hardwareMap.get(DcMotor.class, "hanging");
        Servo latch = hardwareMap.get(Servo.class, "latch");

        arm.setDirection(DcMotor.Direction.REVERSE);
        arm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        arm.setTargetPosition(0);
        arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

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

        claw.setPosition(0.53);
        armStick.setPosition(0.86);
        //ADDLATCH!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {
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
                arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                arm.setTargetPosition(420);
                arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                arm.setPower(1);
            }

            if(gamepad1.dpad_right){
                arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                arm.setTargetPosition(230);
                arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                arm.setPower(1);
            }

            if (gamepad1.dpad_left){
                arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                arm.setTargetPosition(80);
                arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                arm.setPower(-0.75);
            }

            if (gamepad1.dpad_down){
                arm.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
                arm.setPower(-0.75);
                sleep(200);

                arm.setPower(0);
            }

            if (gamepad1.left_bumper){
                arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                int currentPosition = arm.getCurrentPosition();
                arm.setTargetPosition(currentPosition - 100);
                arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                arm.setPower(0.3);
            }

            if (gamepad1.right_bumper){
                arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                int currentPosition = arm.getCurrentPosition();
                arm.setTargetPosition(currentPosition + 100);
                arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                arm.setPower(0.3);
            }

            if(gamepad1.a){
                claw.setPosition(0.43);
                telemetry.addData(">", "Close");
                telemetry.update();
            }

            if(gamepad1.b){
                claw.setPosition(0.6);
                telemetry.addData(">", "Open");
                telemetry.update();
            }

            if(gamepad1.y){
                armStick.setPosition(0.86);
                telemetry.addData(">", "Close");
                telemetry.update();
            }

            if(gamepad1.x){
                armStick.setPosition(0.55);
                telemetry.addData(">", "Close");
                telemetry.update();
            }

            // hanging - gamepad2
            // if(gamepad2.b ){
            //     latch.setPosition(1);
            // }

            // if(gamepad2.a){
            //     latch.setPosition(0);
            // }
            // if(gamepad2.a && gamepad2.y){
            //     latch.setPosition(0.75);

            //     sleep(1000);
            //     telemetry.addData(">", "latch down");
            //     telemetry.update();

            //     sleep(200);
            // }

            // if(gamepad2.dpad_up){
            //     hanging.setPower(1);
            //     sleep(100);

            //     hanging.setPower(0);
            // }

            // if(gamepad2.dpad_down){
            //     hanging.setPower(-1);
            //     sleep(100);

            //     hanging.setPower(0);
            // }

        }


    }
}
