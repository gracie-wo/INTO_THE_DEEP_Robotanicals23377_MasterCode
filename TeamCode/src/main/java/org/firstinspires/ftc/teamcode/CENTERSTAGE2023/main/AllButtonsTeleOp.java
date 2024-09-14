//AllButtonsTeleOp

package org.firstinspires.ftc.teamcode.CENTERSTAGE2023.main;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.Blinker;
import com.qualcomm.robotcore.hardware.Gyroscope;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp
public class AllButtonsTeleOp extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        // Declare our motors
        // Make sure your ID's match your configuration
        DcMotor frontLeft = hardwareMap.dcMotor.get("frontLeft");
        DcMotor backLeft = hardwareMap.dcMotor.get("backLeft");
        DcMotor frontRight = hardwareMap.dcMotor.get("frontRight");
        DcMotor backRight = hardwareMap.dcMotor.get("backRight");

        //claws
        Servo longClaw = hardwareMap.get(Servo.class, "longClaw");
        Servo shortClaw = hardwareMap.get(Servo.class, "shortClaw");
        Servo plane = hardwareMap.get(Servo.class, "plane");
        //arm
        DcMotor arm = hardwareMap.dcMotor.get("arm");
        arm.setDirection(DcMotor.Direction.REVERSE);
        //hanging
        DcMotor hang = hardwareMap.dcMotor.get("hang");
        Servo latch = hardwareMap.get(Servo.class, "latch");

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
                RevHubOrientationOnRobot.UsbFacingDirection.RIGHT));
        // Without this, the REV Hub's orientation is assumed to be logo up / USB forward
        imu.initialize(parameters);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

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


            //plane controls
            plane.setPosition(0.5);



            //hanging controls

            if(gamepad2.a && gamepad2.y){
                latch.setPosition(0.75);

                sleep(1000);
                telemetry.addData(">", "latch down");
                telemetry.update();

                sleep(200);
            }

            if(gamepad2.dpad_up){
                hang.setPower(0.2);
                sleep(100);

                hang.setPower(0);
            }

            if(gamepad2.dpad_down){
                hang.setPower(-0.2);
                sleep(100);

                hang.setPower(0);
            }

            //arm controls
            if(gamepad1.dpad_up){
                arm.setPower(0.5);
                sleep(100);

                arm.setPower(0);
            }

            if(gamepad1.dpad_down){
                arm.setPower(-0.5);
                sleep(100);

                arm.setPower(0);
            }

            if(gamepad1.dpad_right){
                arm.setPower(0.25);
                sleep(100);

                arm.setPower(0);
            }

            if(gamepad1.dpad_left){
                arm.setPower(-0.25);
                sleep(100);

                arm.setPower(0);
            }


            //claw controls
            //   if(gamepad1.a && gamepad1.x && gamepad1.right_bumper){
            //     longClaw.setPosition(1);
            //     telemetry.addData(">", "Down");
            //     telemetry.update();

            //     shortClaw.setPosition(0);

            //     arm.setPower(0);
            //     sleep(600);

            //     arm.setPower(0.5);
            //     sleep(1000);

            //     arm.setPower(0);
            //   }

            //long claw
            if(gamepad1.b){
                longClaw.setPosition(0.5);
                telemetry.addData(">", "Up");
                telemetry.update();
            }

            if(gamepad1.a){
                longClaw.setPosition(1);
                telemetry.addData(">", "Down");
                telemetry.update();
            }

            if(gamepad1.a && gamepad1.right_bumper){
                longClaw.setPosition(1);
                telemetry.addData(">", "Down");
                telemetry.update();

                arm.setPower(0);
                sleep(600);

                arm.setPower(0.5);
                sleep(1000);

                arm.setPower(0);
            }

            if(gamepad1.b && gamepad1.right_bumper){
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
            if(gamepad1.y){
                shortClaw.setPosition(0.75);
                telemetry.addData(">", "Up");
                telemetry.update();
            }

            if(gamepad1.x){
                shortClaw.setPosition(0);
                telemetry.addData(">", "Down");
                telemetry.update();
            }

            if(gamepad1.x && gamepad1.right_bumper){
                shortClaw.setPosition(0);
                telemetry.addData(">", "Down");
                telemetry.update();

                arm.setPower(0);
                sleep(600);

                arm.setPower(0.5);
                sleep(1000);

                arm.setPower(0);
            }

            if(gamepad1.y && gamepad1.right_bumper){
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