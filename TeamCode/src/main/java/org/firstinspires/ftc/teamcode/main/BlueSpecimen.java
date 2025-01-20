package org.firstinspires.ftc.teamcode.main;

import androidx.annotation.NonNull;

// RR-specific imports
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;

// Non-RR imports
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import org.firstinspires.ftc.teamcode.MecanumDrive;

import com.acmerobotics.roadrunner.ParallelAction;

@Config
@Autonomous(name = "BLUE_SPECIMEN", group = "Autonomous")
public class BlueSpecimen extends LinearOpMode {
    public class SampleArm{
        private DcMotorEx sampleArm;
        public SampleArm(HardwareMap hardwareMap) {
            sampleArm = hardwareMap.get(DcMotorEx.class, "sampleArm");
            sampleArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
            sampleArm.setDirection(DcMotorSimple.Direction.REVERSE);
        }

        public class SampleOut implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                sampleArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                sampleArm.setTargetPosition(200);
                sampleArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                sampleArm.setPower(0.75);

                return false;
            }
        }

        public Action sampleOut() {
            return new SampleOut();
        }

        public class SampleIn implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                sampleArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                sampleArm.setTargetPosition(0);
                sampleArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                sampleArm.setPower(-0.75);

                return false;
            }
        }

        public Action sampleIn() {
            return new SampleIn();
        }
    }

    public class FRArm{
        private DcMotorEx frArm;
        public FRArm(HardwareMap hardwareMap) {
            frArm = hardwareMap.get(DcMotorEx.class, "FRArm");
            frArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            frArm.setDirection(DcMotorSimple.Direction.REVERSE);
        }

        public class FRArmToBar implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                frArm.setTargetPosition(700);
                frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                frArm.setPower(0.75);

                return false;
            }
        }

        public Action frArmToBar() {
            return new FRArmToBar();
        }

        public class FRArmToBucket implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                frArm.setTargetPosition(1000);
                frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                frArm.setPower(0.75);

                return false;
            }
        }

        public Action frArmToBucket() {
            return new FRArmToBucket();
        }

        public class FRArmToZero implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                frArm.setTargetPosition(0);
                frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                frArm.setPower(0.75);

                return false;
            }
        }

        public Action frArmToZero() {
            return new FRArmToZero();
        }

        public class FRArmScore implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                frArm.setTargetPosition(650);
                frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                frArm.setPower(0.75);

                return false;
            }
        }

        public Action frArmScore() {
            return new FRArmScore();
        }

        public class FRArmPickUp implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                frArm.setTargetPosition(300);
                frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                frArm.setPower(0.75);
                return false;
            }
        }

        public Action frArmPickUp() {
            return new FRArmPickUp();
        }

        public class FRArmPark implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                frArm.setTargetPosition(450);
                frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                frArm.setPower(0.75);

                return false;
            }
        }

        public Action frArmPark() {
            return new FRArmPark();
        }
    }

    public class FLArm{
        private DcMotorEx flArm;
        public FLArm(HardwareMap hardwareMap) {
            flArm = hardwareMap.get(DcMotorEx.class, "FLArm");
            flArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
            flArm.setDirection(DcMotorSimple.Direction.FORWARD);
        }

        public class FLArmToBar implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                flArm.setTargetPosition(700);
                flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                flArm.setPower(0.75);

                return false;
            }
        }

        public Action flArmToBar() {
            return new FLArmToBar();
        }

        public class FLArmToBucket implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                flArm.setTargetPosition(1000);
                flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                flArm.setPower(0.75);

                return false;
            }
        }

        public Action flArmToBucket() {
            return new FLArmToBucket();
        }

        public class FLArmToZero implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                flArm.setTargetPosition(0);
                flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                flArm.setPower(0.75);

                return false;
            }
        }

        public Action flArmToZero() {
            return new FLArmToZero();
        }

        public class FLArmScore implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                flArm.setTargetPosition(650);
                flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                flArm.setPower(0.75);

                return false;
            }
        }

        public Action flArmScore() {
            return new FLArmScore();
        }

        public class FLArmPickUp implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                flArm.setTargetPosition(300);
                flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                flArm.setPower(0.75);
                return false;
            }
        }

        public Action flArmPickUp() {
            return new FLArmPickUp();
        }

        public class FLArmPark implements Action {

            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                flArm.setTargetPosition(450);
                flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                flArm.setPower(0.75);

                return false;
            }
        }

        public Action flArmPark() {
            return new FLArmPark();
        }
    }

    public class IntakeR {
        private Servo intakeR;

        public IntakeR(HardwareMap hardwareMap) {
            intakeR = hardwareMap.get(Servo.class, "frontClawR");
        }

        public class RIntakeOpen implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                intakeR.setPosition(0.1);
                return false;
            }
        }
        public Action rIntakeOpen() {
            return new RIntakeOpen();
        }

        public class RIntakeClose implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                intakeR.setPosition(0);
                return false;
            }
        }

        public Action rIntakeClose() {
            return new RIntakeClose();
        }
    }

    public class IntakeL {
        private Servo intakeL;

        public IntakeL(HardwareMap hardwareMap) {
            intakeL = hardwareMap.get(Servo.class, "frontClawL");
        }

        public class LIntakeOpen implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                intakeL.setPosition(0.9);
                return false;
            }
        }
        public Action lIntakeOpen() {
            return new LIntakeOpen();
        }

        public class LIntakeClose implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                intakeL.setPosition(1);
                return false;
            }
        }
        public Action lIntakeClose() {
            return new LIntakeClose();
        }
    }

    public class FrontRodR {
        private Servo frontRodR;

        public FrontRodR(HardwareMap hardwareMap) {
            frontRodR = hardwareMap.get(Servo.class, "frontRodR");
        }

        public class RSpecimenOpen implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                frontRodR.setPosition(0.7);
                return false;
            }
        }
        public Action rSpecimenOpen() {
            return new RSpecimenOpen();
        }

        public class RSpecimenClose implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                frontRodR.setPosition(1);
                return false;
            }
        }
        public Action rSpecimenClose() {
            return new RSpecimenClose();
        }
    }

    public class FrontRodL {
        private Servo frontRodL;

        public FrontRodL(HardwareMap hardwareMap) {
            frontRodL = hardwareMap.get(Servo.class, "frontRodL");
        }

        public class LSpecimenOpen implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                frontRodL.setPosition(0.3);
                return false;
            }
        }
        public Action lSpecimenOpen() {
            return new LSpecimenOpen();
        }

        public class LSpecimenClose implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                frontRodL.setPosition(0);
                return false;
            }
        }
        public Action lSpecimenClose() {
            return new LSpecimenOpen();
        }
    }

    public class RodRotateR {
        private CRServo rodRotateR;

        public RodRotateR(HardwareMap hardwareMap) {
            rodRotateR = hardwareMap.get(CRServo.class, "rodRotateR");
        }

        public class RSpecimenDown implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                rodRotateR.setPower(-0.75);
                sleep(1000);

                rodRotateR.setPower(0);
                return false;
            }
        }
        public Action rSpecimenDown() {
            return new RSpecimenDown();
        }

        public class RSpecimenUp implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                rodRotateR.setPower(0.75);
                sleep(1000);

                rodRotateR.setPower(0);
                return false;
            }
        }
        public Action rSpecimenUp() {
            return new RSpecimenDown();
        }
    }

    public class RodRotateL {
        private CRServo rodRotateL;

        public RodRotateL(HardwareMap hardwareMap) {
            rodRotateL = hardwareMap.get(CRServo.class, "rodRotateL");
        }

        public class LSpecimenDown implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                rodRotateL.setPower(0.75);
                sleep(1000);

                rodRotateL.setPower(0);
                return false;
            }
        }
        public Action lSpecimenDown() {
            return new LSpecimenDown();
        }

        public class LSpecimenUp implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                rodRotateL.setPower(-0.75);
                sleep(1000);

                rodRotateL.setPower(0);
                return false;
            }
        }
        public Action lSpecimenUp() {
            return new LSpecimenDown();
        }
    }

    public class RodIntakeR {
        private Servo rodIntakeR;

        public RodIntakeR(HardwareMap hardwareMap) {
            rodIntakeR = hardwareMap.get(Servo.class, "rodIntakeR");
        }

        public class RIntakeDown implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                rodIntakeR.setPosition(1);
                return false;
            }
        }
        public Action rIntakeDown() {
            return new RIntakeDown();
        }

        public class RIntakeUp implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                rodIntakeR.setPosition(0);
                return false;
            }
        }
        public Action rIntakeUp() {
            return new RIntakeUp();
        }
    }

    public class RodIntakeL {
        private Servo rodIntakeL;

        public RodIntakeL(HardwareMap hardwareMap) {
            rodIntakeL = hardwareMap.get(Servo.class, "rodIntakeL");
        }

        public class LIntakeDown implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                rodIntakeL.setPosition(0);
                return false;
            }
        }
        public Action lIntakeDown() {
            return new LIntakeDown();
        }

        public class LIntakeUp implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                rodIntakeL.setPosition(1);
                return false;
            }
        }
        public Action lIntakeUp() {
            return new LIntakeUp();
        }
    }



    @Override
    public void runOpMode() {
        // instantiate your MecanumDrive at a particular pose.
        Pose2d initialPose = new Pose2d(0, 0, Math.toRadians(0));
        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPose);

        FRArm frArm = new FRArm(hardwareMap);
        FLArm flArm = new FLArm(hardwareMap);

        SampleArm sampleArm = new SampleArm(hardwareMap);

        IntakeR intakeR = new IntakeR(hardwareMap);
        IntakeL intakeL = new IntakeL(hardwareMap);

        FrontRodR frontRodR = new FrontRodR(hardwareMap);
        FrontRodL frontRodL = new FrontRodL(hardwareMap);

        RodRotateL rodRotateL = new RodRotateL(hardwareMap);
        RodRotateR rodRotateR = new RodRotateR(hardwareMap);

        RodIntakeR rodIntakeR = new RodIntakeR(hardwareMap);
        RodIntakeL rodIntakeL = new RodIntakeL(hardwareMap);

        TrajectoryActionBuilder startToBar = drive.actionBuilder(initialPose)
                //to bar
                .setTangent(0)
                .splineToConstantHeading(new Vector2d(24, 0), Math.PI / 2)
                .waitSeconds(10);
        TrajectoryActionBuilder barSampleToHuman = drive.actionBuilder(initialPose)
                //to bar
                .setTangent(0)
                .splineToSplineHeading(new Pose2d(40, 36, -Math.PI/2), Math.PI / 2)
                .splineToConstantHeading(new Vector2d(5, 36), Math.PI / 2)
                .waitSeconds(10);
        TrajectoryActionBuilder barToHuman = drive.actionBuilder(initialPose)
                //to bar
                .setTangent(0)
                .splineToSplineHeading(new Pose2d(5, 36, -Math.PI/2), Math.PI / 2)
                .waitSeconds(10);
        TrajectoryActionBuilder humanToBar = drive.actionBuilder(initialPose)
                //to bar
                .setTangent(0)
                .splineToSplineHeading(new Pose2d(24, 0, 0), Math.PI / 2)
                .waitSeconds(10);

        Actions.runBlocking(frontRodR.rSpecimenClose());
        Actions.runBlocking(frontRodL.lSpecimenClose());

        waitForStart();

        if (isStopRequested()) return;

        Actions.runBlocking(
                new SequentialAction(
                        //tobar
                        startToBar.build(),

                        new ParallelAction(
                                frArm.frArmToBar(),
                                flArm.flArmToBar()
                        ),

                        new ParallelAction(
                                frArm.frArmScore(),
                                flArm.flArmScore()
                        ),

                        new ParallelAction(
                                frontRodL.lSpecimenOpen(),
                                frontRodR.rSpecimenOpen()
                        ),

                        //scored 1

                        new ParallelAction(
                                frArm.frArmToZero(),
                                flArm.flArmToZero(),
                                barSampleToHuman.build()
                        ),


                        new ParallelAction(
                                frArm.frArmPickUp(),
                                flArm.flArmPickUp()
                        ),

                        new ParallelAction(
                                frontRodL.lSpecimenClose(),
                                frontRodR.rSpecimenClose()
                        ),

                        //back to bar to score 2
                        new ParallelAction(
                                frArm.frArmToZero(),
                                flArm.flArmToZero(),
                                humanToBar.build()
                        ),

                        new ParallelAction(
                                frArm.frArmToBar(),
                                flArm.flArmToBar()
                        ),

                        new ParallelAction(
                                frArm.frArmScore(),
                                flArm.flArmScore()
                        ),

                        new ParallelAction(
                                frontRodL.lSpecimenOpen(),
                                frontRodR.rSpecimenOpen()
                        ),
                        //scored 2

                        new ParallelAction(
                                frArm.frArmToZero(),
                                flArm.flArmToZero(),
                                barToHuman.build()
                        ),

                        new ParallelAction(
                                frArm.frArmPickUp(),
                                flArm.flArmPickUp()
                        ),

                        //to bar to score 3
                        new ParallelAction(
                                frArm.frArmToZero(),
                                flArm.flArmToZero(),
                                humanToBar.build()
                        ),


                        new ParallelAction(
                                frArm.frArmToBar(),
                                flArm.flArmToBar()
                        ),

                        new ParallelAction(
                                frArm.frArmScore(),
                                flArm.flArmScore()
                        ),

                        new ParallelAction(
                                frontRodL.lSpecimenOpen(),
                                frontRodR.rSpecimenOpen()
                        ),

                        //scored 3

                        new ParallelAction(
                                frArm.frArmToZero(),
                                flArm.flArmToZero(),
                                barToHuman.build()
                        )
                        //park

                )


        );
    }

}

