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
@Autonomous(name = "BLUE_AUTO_RR", group = "Autonomous")
public class BlueAutoRR extends LinearOpMode {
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
            frArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        }

        public class FRArmToBar implements Action {
            private boolean initialized = false;
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                if (!initialized) {
                    frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                    frArm.setTargetPosition(4500);
                    frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    frArm.setPower(0.85);
                    initialized = true;
                }
                if(frArm.getCurrentPosition() < 4500){
                    return true;
                } else {
                    return false;
                }

            }
        }

        public Action frArmToBar() {
            return new FRArmToBar();
        }

        public class FRArmToBucket implements Action {
            private boolean initialized = false;
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                if(!initialized) {
                    frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                    frArm.setTargetPosition(3350);
                    frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    frArm.setPower(0.85);
                    initialized = true;
                }
                if(frArm.getCurrentPosition() < 3350){
                    packet.put("position", frArm.getCurrentPosition());
                    return true;
                } else {
                    frArm.setPower(0.0);
                    return false;
                }
            }
        }

        public Action frArmToBucket() {
            return new FRArmToBucket();
        }

        public class FRArmToZero implements Action {
            private boolean initialized = false;
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                if(!initialized) {
                    frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                    frArm.setTargetPosition(0);
                    frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    frArm.setPower(-0.85);
                    initialized = true;
                }
                if(frArm.getCurrentPosition() > 0){
                    return true;
                } else {
                    frArm.setPower(0);
                    return false;
                }
            }
        }

        public Action frArmToZero() {
            return new FRArmToZero();
        }

        public class FRArmScore implements Action {

            private boolean initialized = false;
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                if(!initialized) {
                    frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                    frArm.setTargetPosition(3350);
                    frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    frArm.setPower(-0.85);
                    initialized = true;
                }
                if(frArm.getCurrentPosition() > 3350){
                    packet.put("position", frArm.getCurrentPosition());
                    return true;
                } else {
                    frArm.setPower(0.0);
                    return false;
                }
            }
        }

        public Action frArmScore() {
            return new FRArmScore();
        }

        public class FRArmPickUp implements Action {
            private boolean initialized = false;
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                if(!initialized) {
                    frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                    frArm.setTargetPosition(610);
                    frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    frArm.setPower(0.85);
                    return false;
                }
                if(frArm.getCurrentPosition() < 610){
                    return true;
                } else {
                    frArm.setPower(0.0);
                    return false;
                }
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
                frArm.setPower(0.85);

                return false;
            }
//            public class FLArmTest{
//                private DcMotorEx flArmTest;
//
//                public FLArmTest(HardwareMap hardwareMap) {
//                    flArmTest = hardwareMap.get(DcMotorEx.class, "FLArm");
//                    flArmTest.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
//                    flArmTest.setDirection(DcMotorSimple.Direction.FORWARD);
//                }
//
//                public class FLArmToBarTest implements Action {
//
//                    @Override
//                    public boolean run(@NonNull TelemetryPacket packet) {
//                        flArmTest.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                        flArmTest.setTargetPosition(3000);
//                        flArmTest.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                        flArmTest.setPower(0.45);
//
//                        return false;
//                    }
//                }
//
//                public Action flArmToBarTest() {
//                    return new FLArmToBarTest();
//                }
//
//            }

        }
        public Action frArmPark() {
            return new FRArmPark();
        }

    }

//    public class FRArmTest{
//        private DcMotorEx frArmTest;
//
//        public FRArmTest(HardwareMap hardwareMap) {
//            frArmTest = hardwareMap.get(DcMotorEx.class, "FLArm");
//            frArmTest.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
//            frArmTest.setDirection(DcMotorSimple.Direction.FORWARD);
//        }
//
//        public class FRArmToBarTest implements Action {
//
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                frArmTest.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                frArmTest.setTargetPosition(4500);
//                frArmTest.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                frArmTest.setPower(0.85);
//
//                return false;
//            }
//        }
//
//        public Action frArmToBarTest() {
//            return new FRArmToBarTest();
//        }
//
//    }

        public class FLArm {
            private DcMotorEx flArm;

            public FLArm(HardwareMap hardwareMap) {
                flArm = hardwareMap.get(DcMotorEx.class, "FLArm");
                flArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
                flArm.setDirection(DcMotorSimple.Direction.FORWARD);
                flArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            }

            public class FLArmToBar implements Action {
                private boolean initialized = false;

                @Override
                public boolean run(@NonNull TelemetryPacket packet) {
                    if (!initialized) {
                        flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                        flArm.setTargetPosition(2250);
                        flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                        flArm.setPower(0.45);
                        initialized = true;
                    }
                    if (flArm.getCurrentPosition() < 2250) {
                        packet.put("position", flArm.getCurrentPosition());
                        return true;
                    } else {
                        return false;
                    }
                }
            }
                public Action flArmToBar() {
                    return new FLArmToBar();
                }

                public class FLArmToBucket implements Action {
                    private boolean initialized = false;

                    @Override
                    public boolean run(@NonNull TelemetryPacket packet) {
                        if (!initialized) {
                            flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                            flArm.setTargetPosition(1675);
                            flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                            flArm.setPower(0.45);
                            initialized = true;
                        }

                        if (flArm.getCurrentPosition() < 1675) {
                            packet.put("position", flArm.getCurrentPosition());
                            return true;
                        } else {
                            flArm.setPower(0.0);
                            return false;
                        }
                    }
                }

                public Action flArmToBucket() {
                    return new FLArmToBucket();
                }

                public class FLArmToZero implements Action {
                    boolean initialized = false;

                    @Override
                    public boolean run(@NonNull TelemetryPacket packet) {
                        if (!initialized) {
                            flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                            flArm.setTargetPosition(10);
                            flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                            flArm.setPower(-0.38);
                            initialized = true;
                        }
                        if (flArm.getCurrentPosition() > 0) {
                            return true;
                        } else {
                            flArm.setPower(0.0);
                            return false;
                        }
                    }
                }

                public Action flArmToZero() {
                    return new FLArmToZero();
                }

                public class FLArmScore implements Action {

                    private boolean initialized = false;

                    @Override
                    public boolean run(@NonNull TelemetryPacket packet) {
                        if (!initialized) {
                            flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                            flArm.setTargetPosition(1675);
                            flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                            flArm.setPower(-0.38);
                            initialized = true;
                        }

                        if (flArm.getCurrentPosition() > 1675) {
                            packet.put("position", flArm.getCurrentPosition());
                            return true;
                        } else {
                            flArm.setPower(0.0);
                            return false;
                        }
                    }
                }

                public Action flArmScore() {
                    return new FLArmScore();
                }

                public class FLArmPickUp implements Action {
                    private boolean initialized = false;

                    @Override
                    public boolean run(@NonNull TelemetryPacket packet) {
                        if (!initialized) {
                            flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                            flArm.setTargetPosition(353);
                            flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                            flArm.setPower(0.45);
                            initialized = true;
                        }
                        if (flArm.getCurrentPosition() < 353) {
                            return true;
                        } else {
                            flArm.setPower(0.0);
                            return false;
                        }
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
                        flArm.setPower(0.45);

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
                frontRodR.setPosition(0.3);
                return false;
            }
        }
        public Action rSpecimenOpen() {
            return new RSpecimenOpen();
        }

        public class RSpecimenClose implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                frontRodR.setPosition(0);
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
                frontRodL.setPosition(0.7);
                return false;
            }
        }
        public Action lSpecimenOpen() {
            return new LSpecimenOpen();
        }

        public class LSpecimenClose implements Action {
            @Override
            public boolean run(@NonNull TelemetryPacket packet) {
                frontRodL.setPosition(1);
                return false;
            }
        }
        public Action lSpecimenClose() {
            return new LSpecimenClose();
        }
    }

//    public class RodRotateR {
//        private Servo rodRotateR;
//
//        public RodRotateR(HardwareMap hardwareMap) {
//            rodRotateR = hardwareMap.get(Servo.class, "rodRotateR");
//        }
//
//        public Action rSpecimenDown() {
//            return new RSpecimenDown();
//        }
//        public class RSpecimenDown implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                rodRotateR.setPower(-0.5);
//                sleep(0.5);
//
//                rodRotateR.setPower(0);
//                return false;
//            }
//        }
//
//        public class RSpecimenUp implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                rodRotateR.setPower(0.75);
//                sleep(1000);
//
//                rodRotateR.setPower(0);
//                return false;
//            }
//        }
//        public Action rSpecimenUp() {
//            return new RSpecimenDown();
//        }
//    }

//    public class RodRotateL {
//        private Servo rodRotateL;
//
//        public RodRotateL(HardwareMap hardwareMap) {
//            rodRotateL = hardwareMap.get(Servo.class, "rodRotateL");
//        }
//
//        public class LSpecimenDown implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                rodRotateL.setPower(0.75);
//                sleep(1000);
//
//                rodRotateL.setPower(0);
//                return false;
//            }
//        }
//        public Action lSpecimenDown() {
//            return new LSpecimenDown();
//        }
//
//        public class LSpecimenUp implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                rodRotateL.setPower(-0.75);
//                sleep(1000);
//
//                rodRotateL.setPower(0);
//                return false;
//            }
//        }
//        public Action lSpecimenUp() {
//            return new LSpecimenDown();
//        }
//    }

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
//        Pose2d pose1 = new Pose2d(24, 15, Math.toRadians(0));
        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPose);

        FRArm frArm = new FRArm(hardwareMap);
        FLArm flArm = new FLArm(hardwareMap);

//        FRArmTest frArmTest = new FRArmTest(hardwareMap);
//        FLArmTest flArmTest = new FLArmTest(hardwareMap);

        SampleArm sampleArm = new SampleArm(hardwareMap);

        IntakeR intakeR = new IntakeR(hardwareMap);
        IntakeL intakeL = new IntakeL(hardwareMap);

        FrontRodR frontRodR = new FrontRodR(hardwareMap);
        FrontRodL frontRodL = new FrontRodL(hardwareMap);

//        RodRotateL rodRotateL = new RodRotateL(hardwareMap);
//        RodRotateR rodRotateR = new RodRotateR(hardwareMap);

        RodIntakeR rodIntakeR = new RodIntakeR(hardwareMap);
        RodIntakeL rodIntakeL = new RodIntakeL(hardwareMap);

        TrajectoryActionBuilder startToBar = drive.actionBuilder(initialPose)
                //to bar
                .setTangent(0)
                .splineToConstantHeading(new Vector2d(26, 15), Math.PI / 2);

        TrajectoryActionBuilder score = startToBar.fresh()
                //to bar
                .setTangent(0)
                .splineToConstantHeading(new Vector2d(26.75, 15), Math.PI / 2)
                .waitSeconds(2);
//
        TrajectoryActionBuilder moveBack = score.fresh()
                //to bar
                .setTangent(0)
                .splineToConstantHeading(new Vector2d(25, 15), Math.PI / 2)
                .waitSeconds(2);

        TrajectoryActionBuilder park = score.fresh()
                //to bar
                .setTangent(0)
                .strafeTo(new Vector2d (0, -45))

                .waitSeconds(2);

//        TrajectoryActionBuilder waitAtBar = drive.actionBuilder(initialPose)
//                //to bar
//                .setTangent(0)
//                .splineToConstantHeading(new Vector2d(24, 0), Math.PI / 2)
//                .waitSeconds(5);

        TrajectoryActionBuilder barSampleToHuman = score.fresh()
//        TrajectoryActionBuilder barSampleToHuman = drive.actionBuilder(initialPose)
                //to bar
                .setTangent(0)
                .splineToConstantHeading(new Vector2d(15, 15), 0)
                .waitSeconds(0.5)
                .splineToConstantHeading(new Vector2d(19, -50), 0)
                .waitSeconds(0.5)
//                .waitSeconds(10);
                .splineToConstantHeading(new Vector2d(31, -50), Math.PI / 2)
                .waitSeconds(0.5)
                .splineToConstantHeading(new Vector2d(31, -60), Math.PI / 2)
                .waitSeconds(0.5)
                .splineToConstantHeading(new Vector2d(6, -60), Math.PI / 2);

////
//                .waitSeconds(5);

        TrajectoryActionBuilder humanToBar = barSampleToHuman.fresh()
                //to bar
                .setTangent(0)
                .splineToConstantHeading(new Vector2d(24, 15), Math.PI / 2);

        TrajectoryActionBuilder barToHuman = score.fresh()
                //to bar
                .turnTo((-5*Math.PI) / 6)

                        .lineToX(8);
//        TrajectoryActionBuilder waitAtHuman = drive.actionBuilder(initialPose)
//                //to bar
//                .setTangent(0)
//                .splineToSplineHeading(new Pose2d(5, 36, -Math.PI/2), Math.PI / 2)
//                .waitSeconds(5);

        Actions.runBlocking(frontRodR.rSpecimenClose());
        Actions.runBlocking(frontRodL.lSpecimenClose());

        waitForStart();
        Action initial_action = startToBar.build();
        Action score_action = score.build();
        Action bar_sample_to_human = barSampleToHuman.build();
        Action human_to_bar = humanToBar.build();
        Action bar_to_human = barToHuman.build();
        Action move_back_action = moveBack.build();
        Action park_action = park.build();


        if (isStopRequested()) return;

        Actions.runBlocking(
                new SequentialAction(
                        //tobar
//
                        new ParallelAction(
                            initial_action,
                            frArm.frArmToBar(),
                            flArm.flArmToBar()
                        ),

                        score_action,

                        new ParallelAction(
//                                new SleepAction(1.0),
                                frArm.frArmScore(),
                                flArm.flArmScore()
                       ),

                        new ParallelAction(
                                frontRodL.lSpecimenOpen(),
                                frontRodR.rSpecimenOpen()
                        ),

                        new ParallelAction(
                                flArm.flArmToZero(),
                                frArm.frArmToZero(),
                                park_action
                        )


//                        move_back_action,
//
//
//                        new ParallelAction(
//                                flArm.flArmToZero(),
//                                frArm.frArmToZero(),
//                                bar_to_human
//                        )

//                         new ParallelAction(
//                                frArm.frArmPickUp(),
//                                flArm.flArmPickUp()
//                        ),

//                        new ParallelAction(
//
//                                waitAtBar.build(),
//                                frontRodL.lSpecimenClose(),
//                                frontRodR.rSpecimenClose()
//                        ),

//                        new ParallelAction(
//                              human_to_bar,
//                            frArm.frArmToBar(),
//                            flArm.flArmToBar()
//                        ),

//                        score_action,
//
//                        new ParallelAction(
////                                new SleepAction(1.0),
//                                frArm.frArmScore(),
//                                flArm.flArmScore()
//                       ),
//
//                        new ParallelAction(
//                                frontRodL.lSpecimenOpen(),
//                                frontRodR.rSpecimenOpen()
//                        ),
//
////                        new ParallelAction(
////                                flArm.flArmToZero(),
////                                frArm.frArmToZero(),
////                                bar_to_human
////                        )

//                        new ParallelAction(
//                                frArm.frArmPickUp(),
//                                flArm.flArmPickUp()
//                        ),

//                        new ParallelAction(
//
//                                waitAtBar.build(),
//                                frontRodL.lSpecimenClose(),
//                                frontRodR.rSpecimenClose()
//                        ),

//                        new ParallelAction(
//                              human_to_bar,
//                            frArm.frArmToBar(),
//                            flArm.flArmToBar()
//                        ),

//                        score_action,
//
//                        new ParallelAction(
////                                new SleepAction(1.0),
//                                frArm.frArmScore(),
//                                flArm.flArmScore()
//                       ),
//
//                        new ParallelAction(
//                                frontRodL.lSpecimenOpen(),
//                                frontRodR.rSpecimenOpen()
//                        ),

//                        new ParallelAction(
////                                flArm.flArmToZero(),
////                                frArm.frArmToZero(),
////                                bar_to_human
////                        )


///////////////////////////////////////

//                        new ParallelAction(
//                                waitAtBar.build(),
//                                frArm.frArmScore(),
//                                flArm.flArmScore()
//                        ),
//
//                        new ParallelAction(
//                                waitAtBar.build(),
//                                frontRodL.lSpecimenOpen(),
//                                frontRodR.rSpecimenOpen()
//                        ),
//
//                        //scored 1
//
//                        new ParallelAction(
//                                barToHuman.build(),
//                                frArm.frArmToZero(),
//                                flArm.flArmToZero()
//                        ),
//
//
//                        new ParallelAction(
//
//                                waitAtHuman.build(),
//                                frArm.frArmPickUp(),
//                                flArm.flArmPickUp()
//                        ),
//
//                        new ParallelAction(
//
//                                waitAtBar.build(),
//                                frontRodL.lSpecimenClose(),
//                                frontRodR.rSpecimenClose()
//                        ),
//
//                        //back to bar to score 2
//                        new ParallelAction(
//                                frArm.frArmToZero(),
//                                flArm.flArmToZero(),
//                                humanToBar.build()
//                        ),
//
//                        new ParallelAction(
//
//                                waitAtBar.build(),
//                                frArm.frArmToBar(),
//                                flArm.flArmToBar()
//                        ),
//
//                        new ParallelAction(
//
//                                waitAtBar.build(),
//                                frArm.frArmScore(),
//                                flArm.flArmScore()
//                        ),
//
//                        new ParallelAction(
//
//                                waitAtBar.build(),
//                                frontRodL.lSpecimenOpen(),
//                                frontRodR.rSpecimenOpen()
//                        ),
//                        //scored 2
//
//                        new ParallelAction(
//                                frArm.frArmToZero(),
//                                flArm.flArmToZero(),
//                                barToHuman.build()
//                        ),
//
//                        new ParallelAction(
//                                waitAtHuman.build(),
//                                frArm.frArmPickUp(),
//                                flArm.flArmPickUp()
//                        ),
//
//                        new ParallelAction(
//                                waitAtHuman.build(),
//                                frontRodL.lSpecimenClose(),
//                                frontRodR.rSpecimenClose()
//                        ),
//
//                        //to bar to score 3
//                        new ParallelAction(
//                                frArm.frArmToZero(),
//                                flArm.flArmToZero(),
//                                humanToBar.build()
//                        )
//
//
//                        new ParallelAction(
//
//                                waitAtBar.build(),
//                                frArm.frArmToBar(),
//                                flArm.flArmToBar()
//                        ),
//
//                        new ParallelAction(
//
//                                waitAtBar.build(),
//                                frArm.frArmScore(),
//                                flArm.flArmScore()
//                        ),
//
//                        new ParallelAction(
//
//                                waitAtBar.build(),
//                                frontRodL.lSpecimenOpen(),
//                                frontRodR.rSpecimenOpen()
//                        ),
//
//                        //scored 3
//
//                        new ParallelAction(
//                                barToHuman.build(),
//                                frArm.frArmToZero(),
//                                flArm.flArmToZero()
//                        )
//                        //park

                )


        );
    }

}

