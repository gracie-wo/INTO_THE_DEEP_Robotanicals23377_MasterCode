//ToMiddleLineAuto

package org.firstinspires.ftc.teamcode.CENTERSTAGE2023.backup;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous

public class ToMiddleLineAuto extends LinearOpMode{

    private DcMotor frontLeft;
    private DcMotor frontRight;
    private DcMotor backRight;
    private DcMotor backLeft;

    private DcMotor arm;

    static final double INCREMENT   = 0.01;     // amount to slew servo each CYCLE_MS cycle
    static final int    CYCLE_MS    =   10;     // period of each cycle
    static final double MAX_POS     =  1.0;     // Maximum rotational position
    static final double MIN_POS     =  0.50;     // Minimum rotational position

    Servo   longClaw;
    double position = 1;
    int count = 0;
    // double  position = (MAX_POS - MIN_POS) / 2; // Start at halfway position
    //if the claw can go up
    boolean canGoUp;

    @Override
    public void runOpMode() {
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");

        arm = hardwareMap.get(DcMotor.class, "arm");

        longClaw = hardwareMap.get(Servo.class, "longClaw");

        waitForStart();

        if (opModeIsActive()) {

            longClaw.setPosition(0.5);

            //move towards middle line
            frontLeft.setDirection(DcMotor.Direction.REVERSE);
            backRight.setDirection(DcMotor.Direction.FORWARD);
            frontRight.setDirection(DcMotor.Direction.FORWARD);
            backLeft.setDirection(DcMotor.Direction.REVERSE);

            backLeft.setPower(0.5);
            backRight.setPower(0.5);
            frontRight.setPower(0.5);
            frontLeft.setPower(0.5);

            sleep(230);

            backLeft.setPower(0);
            backRight.setPower(0);
            frontRight.setPower(0);
            frontLeft.setPower(0);

            //drops pixel on line (middle)
            arm.setPower(0.5);
            sleep(1600);

            arm.setPower(0);
            sleep(800);

            longClaw.setPosition(1);

            arm.setPower(0);
            sleep(600);

            //puts arm back into position
            arm.setPower(-0.5);
            sleep(2000);

            longClaw.setPosition(0.5);

            //move to start of backstage position
            frontLeft.setDirection(DcMotor.Direction.REVERSE);
            backRight.setDirection(DcMotor.Direction.FORWARD);
            frontRight.setDirection(DcMotor.Direction.FORWARD);
            backLeft.setDirection(DcMotor.Direction.REVERSE);

            backLeft.setPower(0.5);
            backRight.setPower(0.5);
            frontRight.setPower(0.5);
            frontLeft.setPower(0.5);

            sleep(240);

            backLeft.setPower(0);
            backRight.setPower(0);
            frontRight.setPower(0);
            frontLeft.setPower(0);

            sleep(200);

            frontLeft.setDirection(DcMotor.Direction.REVERSE);
            backRight.setDirection(DcMotor.Direction.REVERSE);
            frontRight.setDirection(DcMotor.Direction.REVERSE);
            backLeft.setDirection(DcMotor.Direction.REVERSE);

            //right turn omg im bleeding
            backLeft.setPower(0.5);
            backRight.setPower(0.5);
            frontRight.setPower(0.5);
            frontLeft.setPower(0.5);

            sleep(870);

            backLeft.setPower(0);
            backRight.setPower(0);
            frontRight.setPower(0);
            frontLeft.setPower(0);

            sleep(500);

            //forward
            frontLeft.setDirection(DcMotor.Direction.REVERSE);
            backRight.setDirection(DcMotor.Direction.FORWARD);
            frontRight.setDirection(DcMotor.Direction.FORWARD);
            backLeft.setDirection(DcMotor.Direction.REVERSE);

            backLeft.setPower(0.5);
            backRight.setPower(0.5);
            frontRight.setPower(0.5);
            frontLeft.setPower(0.5);

            sleep(1700);

            backLeft.setPower(0);
            backRight.setPower(0);
            frontRight.setPower(0);
            frontLeft.setPower(0);

        }
    }
}   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    