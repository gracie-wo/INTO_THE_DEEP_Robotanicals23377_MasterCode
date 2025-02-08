//package org.firstinspires.ftc.teamcode.main;
//
//import androidx.annotation.NonNull;
//
//// RR-specific imports
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
//import com.acmerobotics.roadrunner.Action;
//import com.acmerobotics.roadrunner.Pose2d;
//import com.acmerobotics.roadrunner.SequentialAction;
//import com.acmerobotics.roadrunner.SleepAction;
//import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
//import com.acmerobotics.roadrunner.Vector2d;
//import com.acmerobotics.roadrunner.ftc.Actions;
//
//// Non-RR imports
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//import com.qualcomm.robotcore.hardware.Servo;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import org.firstinspires.ftc.teamcode.MecanumDrive;
//
//import com.acmerobotics.roadrunner.ParallelAction;
//
//@Config
//@Autonomous(name = "old_basket", group = "Autonomous")
//public class OldBasket extends LinearOpMode {
//
//    public class HoriArm {
//        private DcMotorEx horiArm;
//
//        public HoriArm(HardwareMap hardwareMap) {
//            horiArm = hardwareMap.get(DcMotorEx.class, "sampleArm");
//            horiArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//            horiArm.setDirection(DcMotorSimple.Direction.REVERSE);
//            horiArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        }
//
//        public class HoriArmStart implements Action {
//            private boolean initialized = false;
//
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                if (!initialized) {
//                    horiArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                    horiArm.setTargetPosition(50);
//                    horiArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                    horiArm.setPower(0.5);
//                    initialized = true;
//                }
//
//                if (horiArm.getCurrentPosition() < 1640) {
//                    return true;
//                } else {
//                    return false;
//                }
//
//            }
//        }
//
//        public Action horiArmStart() {
//            return new HoriArmStart();
//        }
//    }
//    public class FRArm{
//        private DcMotorEx frArm;
//        public FRArm(HardwareMap hardwareMap) {
//            frArm = hardwareMap.get(DcMotorEx.class, "FRArm");
//            frArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//            frArm.setDirection(DcMotorSimple.Direction.REVERSE);
//            frArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        }
//
//        public class FRArmToBar implements Action {
//            private boolean initialized = false;
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                if (!initialized) {
//                    frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                    frArm.setTargetPosition(1640);
//                    frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                    frArm.setPower(0.5);
//                    initialized = true;
//                }
//
//                if(frArm.getCurrentPosition() < 1640){
//                    return true;
//                } else {
//                    return false;
//                }
//
//            }
//        }
//
//        public Action frArmToBar() {
//            return new FRArmToBar();
//        }
//
//        public class FRArmToBucket implements Action {
//            private boolean initialized = false;
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                if(!initialized) {
//                    frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                    frArm.setTargetPosition(6500);
//                    frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                    frArm.setPower(1);
//                    initialized = true;
//                }
//                if(frArm.getCurrentPosition() < 6500){
//                    packet.put("position", frArm.getCurrentPosition());
//                    return true;
//                } else {
//                    frArm.setPower(0.0);
//                    return false;
//                }
//            }
//        }
//
//        public Action frArmToBucket() {
//            return new FRArmToBucket();
//        }
//
//        public class FRArmToZero implements Action {
//            private boolean initialized = false;
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                if(!initialized) {
//                    frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                    frArm.setTargetPosition(0);
//                    frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                    frArm.setPower(-1);
//                    initialized = true;
//                }
//                if(frArm.getCurrentPosition() > 0){
//                    return true;
//                } else {
//                    frArm.setPower(0);
//                    return false;
//                }
//            }
//        }
//
//        public Action frArmToZero() {
//            return new FRArmToZero();
//        }
//
//        public class FRArmScore implements Action {
//
//            private boolean initialized = false;
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                if(!initialized) {
//                    frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                    frArm.setTargetPosition(2690);
//                    frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                    frArm.setPower(0.5);
//                    initialized = true;
//                }
//                if(frArm.getCurrentPosition() < 2690){
//                    packet.put("position", frArm.getCurrentPosition());
//                    return true;
//                } else {
//                    frArm.setPower(0.0);
//                    return false;
//                }
//            }
//        }
//
//        public Action frArmScore() {
//            return new FRArmScore();
//        }
//
//
//        public class FRArmPark implements Action {
//
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                frArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                frArm.setTargetPosition(450);
//                frArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                frArm.setPower(0.85);
//
//                return false;
//            }
//        }
//        public Action frArmPark() {
//            return new FRArmPark();
//        }
//
//    }
//
//    public class FLArm {
//        private DcMotorEx flArm;
//
//        public FLArm(HardwareMap hardwareMap) {
//            flArm = hardwareMap.get(DcMotorEx.class, "FLArm");
//            flArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
//            flArm.setDirection(DcMotorSimple.Direction.FORWARD);
//            flArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        }
//
//        public class FLArmToBar implements Action {
//            private boolean initialized = false;
//
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                if (!initialized) {
//                    flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                    flArm.setTargetPosition(1640);
//                    flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                    flArm.setPower(0.5);
//                    initialized = true;
//                }
//                if (flArm.getCurrentPosition() < 1640) {
//                    packet.put("position", flArm.getCurrentPosition());
//                    return true;
//                } else {
//                    return false;
//                }
//            }
//        }
//        public Action flArmToBar() {
//            return new FLArmToBar();
//        }
//
//        public class FLArmToBucket implements Action {
//            private boolean initialized = false;
//
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                if (!initialized) {
//                    flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                    flArm.setTargetPosition(6500);
//                    flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                    flArm.setPower(1);
//                    initialized = true;
//                }
//
//                if (flArm.getCurrentPosition() < 6500) {
//                    return true;
//                } else {
//                    flArm.setPower(0.0);
//                    return false;
//                }
//            }
//        }
//
//        public Action flArmToBucket() {
//            return new FLArmToBucket();
//        }
//
//        public class FLArmToZero implements Action {
//            boolean initialized = false;
//
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                if (!initialized) {
//                    flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                    flArm.setTargetPosition(0);
//                    flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                    flArm.setPower(-1);
//                    initialized = true;
//                }
//                if (flArm.getCurrentPosition() > 0) {
//                    return true;
//                } else {
//                    flArm.setPower(0.0);
//                    return false;
//                }
//            }
//        }
//
//        public Action flArmToZero() {
//            return new FLArmToZero();
//        }
//
//        public class FLArmScore implements Action {
//
//            private boolean initialized = false;
//
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                if (!initialized) {
//                    flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                    flArm.setTargetPosition(2690);
//                    flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                    flArm.setPower(1);
//                    initialized = true;
//                }
//
//                if (flArm.getCurrentPosition() < 2690) {
//                    packet.put("position", flArm.getCurrentPosition());
//                    return true;
//                } else {
//                    flArm.setPower(0.0);
//                    return false;
//                }
//            }
//        }
//
//        public Action flArmScore() {
//            return new FLArmScore();
//        }
//
//        public class FLArmPark implements Action {
//
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                flArm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//                flArm.setTargetPosition(450);
//                flArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                flArm.setPower(0.45);
//
//                return false;
//            }
//        }
//
//        public Action flArmPark() {
//            return new FLArmPark();
//        }
//
//    }
//    public class IntakeR {
//        private Servo intakeR;
//
//        public IntakeR(HardwareMap hardwareMap) {
//            intakeR = hardwareMap.get(Servo.class, "intakeR");
//        }
//
//        public class RIntakeOpen implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                intakeR.setPosition(0.2);
//                return false;
//            }
//        }
//        public Action rIntakeOpen() {
//            return new RIntakeOpen();
//        }
//
//        public class RIntakeClose implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                intakeR.setPosition(0);
//                return false;
//            }
//        }
//
//        public Action rIntakeClose() {
//            return new RIntakeClose();
//        }
//    }
//
//    public class IntakeL {
//        private Servo intakeL;
//
//        public IntakeL(HardwareMap hardwareMap) {
//            intakeL = hardwareMap.get(Servo.class, "intakeL");
//        }
//
//        public class LIntakeOpen implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                intakeL.setPosition(0.8);
//                return false;
//            }
//        }
//        public Action lIntakeOpen() {
//            return new LIntakeOpen();
//        }
//
//        public class LIntakeClose implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                intakeL.setPosition(1);
//                return false;
//            }
//        }
//        public Action lIntakeClose() {
//            return new LIntakeClose();
//        }
//    }
//
//    public class ClawR {
//        private Servo clawR;
//
//        public ClawR(HardwareMap hardwareMap) {
//            clawR = hardwareMap.get(Servo.class, "clawR");
//        }
//
//        public class RSpecimenOpen implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                clawR.setPosition(0.15);
//                return false;
//            }
//        }
//        public Action rSpecimenOpen() {
//            return new RSpecimenOpen();
//        }
//
//        public class RSpecimenClose implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                clawR.setPosition(0);
//                return false;
//            }
//        }
//        public Action rSpecimenClose() {
//            return new RSpecimenClose();
//        }
//    }
//
//    public class ClawL {
//        private Servo clawL;
//
//        public ClawL(HardwareMap hardwareMap) {
//            clawL = hardwareMap.get(Servo.class, "clawL");
//        }
//
//        public class LSpecimenOpen implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                clawL.setPosition(0.85);
//                return false;
//            }
//        }
//        public Action lSpecimenOpen() {
//            return new LSpecimenOpen();
//        }
//
//        public class LSpecimenClose implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                clawL.setPosition(1);
//                return false;
//            }
//        }
//        public Action lSpecimenClose() {
//            return new LSpecimenClose();
//        }
//    }
//
//    public class VertRodR {
//        private Servo vertRodR;
//
//        public VertRodR(HardwareMap hardwareMap) {
//            vertRodR = hardwareMap.get(Servo.class, "vertRodR");
//        }
//
//        public class VertRodRTransfer implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                vertRodR.setPosition(0.16);
//                return false;
//            }
//        }
//
//
//        public Action vertRodRTransfer() {
//            return new VertRodRTransfer();
//        }
//
//        public class VertRodRScore implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                vertRodR.setPosition(0.5);
//                return false;
//            }
//        }
//        public Action vertRodRScore() {
//            return new VertRodRScore();
//        }
//    }
//
//    public class VertRodL {
//        private Servo vertRodL;
//
//        public VertRodL(HardwareMap hardwareMap) {
//            vertRodL = hardwareMap.get(Servo.class, "vertRodL");
//        }
//
//        public class VertRodLTransfer implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                vertRodL.setPosition(0.84);
//                return false;
//            }
//        }
//        public Action vertRodLTransfer() {
//            return new VertRodLTransfer();
//        }
//
//        public class VertRodLScore implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                vertRodL.setPosition(0.5);
//                return false;
//            }
//        }
//        public Action vertRodLScore() {
//            return new VertRodLScore();
//        }
//    }
//
//    public class RodIntakeR {
//        private Servo rodIntakeR;
//
//        public RodIntakeR(HardwareMap hardwareMap) {
//            rodIntakeR = hardwareMap.get(Servo.class, "rodIntakeR");
//        }
//
//        public class RIntakeDown implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                rodIntakeR.setPosition(0.95);
//                return false;
//            }
//        }
//        public Action rIntakeDown() {
//            return new RIntakeDown();
//        }
//
//        public class RIntakeUp implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                rodIntakeR.setPosition(0.4);
//                return false;
//            }
//        }
//        public Action rIntakeUp() {
//            return new RIntakeUp();
//        }
//    }
//
//    public class RodIntakeL {
//        private Servo rodIntakeL;
//
//        public RodIntakeL(HardwareMap hardwareMap) {
//            rodIntakeL = hardwareMap.get(Servo.class, "rodIntakeL");
//        }
//
//        public class LIntakeDown implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                rodIntakeL.setPosition(0.05);
//                return false;
//            }
//        }
//        public Action lIntakeDown() {
//            return new LIntakeDown();
//        }
//
//        public class LIntakeUp implements Action {
//            @Override
//            public boolean run(@NonNull TelemetryPacket packet) {
//                rodIntakeL.setPosition(0.6);
//                return false;
//            }
//        }
//        public Action lIntakeUp() {
//            return new LIntakeUp();
//        }
//    }
//
//
//
//    @Override
//    public void runOpMode() {
//        // instantiate your MecanumDrive at a particular pose.
//        Pose2d initialPose = new Pose2d(0, 0, Math.toRadians(0));
////        Pose2d pose1 = new Pose2d(24, 15, Math.toRadians(0));
//        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPose);
//
//        HoriArm horiArm = new HoriArm(hardwareMap);
//
//        FRArm frArm = new FRArm(hardwareMap);
//        FLArm flArm = new FLArm(hardwareMap);
//
//        IntakeR intakeR = new IntakeR(hardwareMap);
//        IntakeL intakeL = new IntakeL(hardwareMap);
//
//        ClawR clawR = new ClawR(hardwareMap);
//        ClawL clawL = new ClawL(hardwareMap);
//
//        VertRodL vertRodL = new VertRodL(hardwareMap);
//        VertRodR vertRodR = new VertRodR(hardwareMap);
//
//        RodIntakeR rodIntakeR = new RodIntakeR(hardwareMap);
//        RodIntakeL rodIntakeL = new RodIntakeL(hardwareMap);
//
//        TrajectoryActionBuilder toBasket = drive.actionBuilder(initialPose)
//                //to bar
//                .strafeToLinearHeading(new Vector2d(24, -8), Math.PI/4);
//        TrajectoryActionBuilder forwardsScore1 = toBasket.fresh()
//                //to bar
//                .strafeToConstantHeading(new Vector2d(28, -4));
//        TrajectoryActionBuilder backwardsScore1 = forwardsScore1.fresh()
//                //to bar
//                .strafeToConstantHeading(new Vector2d(24, -8));
//        TrajectoryActionBuilder pickup2 = backwardsScore1.fresh()
//                //to bar
//                .strafeToLinearHeading(new Vector2d(17, -26), -Math.PI/2);
//        TrajectoryActionBuilder score2 = pickup2.fresh()
//                //to bar
//                .strafeToLinearHeading(new Vector2d(24, -8), Math.PI/4);
//        TrajectoryActionBuilder forwardsScore2 = score2.fresh()
//                //to bar
//                .strafeToConstantHeading(new Vector2d(28, -4));
//        TrajectoryActionBuilder backwardsScore2 = forwardsScore2.fresh()
//                //to bar
//                .strafeToConstantHeading(new Vector2d(24, -8));
//
//        TrajectoryActionBuilder pickup3 = backwardsScore2.fresh()
//                //to bar
//                .strafeToLinearHeading(new Vector2d(27, -26), -Math.PI/2);
//        TrajectoryActionBuilder score3 = pickup3.fresh()
//                //to bar
//                .strafeToLinearHeading(new Vector2d(24, -8), Math.PI/4);
//        TrajectoryActionBuilder forwardsScore3 = score3.fresh()
//                //to bar
//                .strafeToConstantHeading(new Vector2d(28, -4));
//        TrajectoryActionBuilder backwardsScore3 = forwardsScore3.fresh()
//                //to bar
//                .strafeToConstantHeading(new Vector2d(24, -8));
//        TrajectoryActionBuilder toPark = backwardsScore3.fresh()
//                //to bar
//                .strafeToConstantHeading(new Vector2d(1, -49))
//                .turnTo(Math.PI);
//        TrajectoryActionBuilder toPark2 = toPark.fresh()
//                .strafeToConstantHeading(new Vector2d(-11, -49));
//
//
//
//
//
//        Actions.runBlocking(clawR.rSpecimenClose());
//        Actions.runBlocking(clawL.lSpecimenClose());
//        Actions.runBlocking(vertRodR.vertRodRTransfer());
//        Actions.runBlocking(vertRodL.vertRodLTransfer());
//        Actions.runBlocking(horiArm.horiArmStart());
//
//
//        waitForStart();
//        Action to_basket_action = toBasket.build();
//        Action forwards_score1_action = forwardsScore1.build();
//        Action backwards_score1_action = backwardsScore1.build();
//        Action pickup2_action = pickup2.build();
//        Action score2_action = score2.build();
//        Action forwards_score2_action = forwardsScore2.build();
//        Action backwards_score2_action = backwardsScore2.build();
//        Action pickup3_action = pickup3.build();
//        Action score3_action = score3.build();
//        Action forwards_score3_action = forwardsScore3.build();
//        Action backwards_score3_action = backwardsScore3.build();
//        Action to_park_action = toPark.build();
//        Action to_park2_action = toPark2.build();
//
//
//        if (isStopRequested()) return;
//
//        Actions.runBlocking(
//                new SequentialAction(
//                        new ParallelAction(
//                                to_basket_action,
//                                frArm.frArmToBucket(),
//                                flArm.flArmToBucket(),
//                                vertRodR.vertRodRScore(),
//                                vertRodL.vertRodLScore()
//                        ),
//
//                        forwards_score1_action,
//
//                        new ParallelAction(
//                                clawR.rSpecimenOpen(),
//                                clawL.lSpecimenOpen()
//                        ),
//
//                        backwards_score1_action,
//
//                        new ParallelAction(
//                                frArm.frArmToZero(),
//                                flArm.flArmToZero(),
//                                pickup2_action
//                        ),
//
//                        new ParallelAction(
//                                clawR.rSpecimenOpen(),
//                                clawL.lSpecimenOpen(),
//                                vertRodL.vertRodLScore(),
//                                vertRodR.vertRodRScore(),
//
//                                rodIntakeR.rIntakeDown(),
//                                rodIntakeL.lIntakeDown(),
//                                intakeR.rIntakeOpen(),
//                                intakeL.lIntakeOpen(),
//                                new SleepAction(1.1)
//                        ),
//
//                        new ParallelAction(
//                                intakeR.rIntakeClose(),
//                                intakeL.lIntakeClose(),
//                                new SleepAction(0.1)
//                        ),
//
//                        new ParallelAction(
//                                score2_action,
//
//                                new SequentialAction(
////
//                                        new ParallelAction(
//                                                vertRodR.vertRodRTransfer(),
//                                                vertRodL.vertRodLTransfer(),
//
//                                                rodIntakeL.lIntakeUp(),
//                                                rodIntakeR.rIntakeUp(),
//                                                new SleepAction(0.8)
//                                        ),
//
//                                        new ParallelAction(
//                                                clawR.rSpecimenClose(),
//                                                clawL.lSpecimenClose(),
//                                                new SleepAction(0.1)
//                                        ),
//
//////
//                                        new ParallelAction(
//                                                intakeR.rIntakeOpen(),
//                                                intakeL.lIntakeOpen(),
//                                                new SleepAction(0.1)
//                                        ),
//
//                                        new ParallelAction(
//                                                vertRodR.vertRodRScore(),
//                                                vertRodL.vertRodLScore()
//                                        ),
//
//                                        new ParallelAction(
//                                                frArm.frArmToBucket(),
//                                                flArm.flArmToBucket()
//                                        )
//                                )
//                        ),
//
//                        forwards_score2_action,
//
//                        new ParallelAction(
//                                clawR.rSpecimenOpen(),
//                                clawL.lSpecimenOpen()
//                        ),
//
//                        backwards_score2_action,
//
//                        new ParallelAction(
//                                frArm.frArmToZero(),
//                                flArm.flArmToZero(),
//                                pickup3_action
//                        ),
//
//                        new ParallelAction(
//                                clawR.rSpecimenOpen(),
//                                clawL.lSpecimenOpen(),
//                                vertRodL.vertRodLScore(),
//                                vertRodR.vertRodRScore(),
//
//                                rodIntakeR.rIntakeDown(),
//                                rodIntakeL.lIntakeDown(),
//                                intakeR.rIntakeOpen(),
//                                intakeL.lIntakeOpen(),
//                                new SleepAction(1.1)
//                        ),
//
//                        new ParallelAction(
//                                intakeR.rIntakeClose(),
//                                intakeL.lIntakeClose(),
//                                new SleepAction(0.1)
//                        ),
//
//                        new ParallelAction(
//                                score3_action,
//
//                                new SequentialAction(
////
//                                        new ParallelAction(
//                                                vertRodR.vertRodRTransfer(),
//                                                vertRodL.vertRodLTransfer(),
//
//                                                rodIntakeL.lIntakeUp(),
//                                                rodIntakeR.rIntakeUp(),
//                                                new SleepAction(0.8)
//                                        ),
//
//                                        new ParallelAction(
//                                                clawR.rSpecimenClose(),
//                                                clawL.lSpecimenClose(),
//                                                new SleepAction(0.1)
//                                        ),
//
//////
//                                        new ParallelAction(
//                                                intakeR.rIntakeOpen(),
//                                                intakeL.lIntakeOpen(),
//                                                new SleepAction(0.1)
//                                        ),
//
//                                        new ParallelAction(
//                                                vertRodR.vertRodRScore(),
//                                                vertRodL.vertRodLScore()
//                                        ),
//
//                                        new ParallelAction(
//                                                frArm.frArmToBucket(),
//                                                flArm.flArmToBucket()
//                                        )
//                                )
//                        ),
//
//                        forwards_score3_action,
//
//                        new ParallelAction(
//                                clawR.rSpecimenOpen(),
//                                clawL.lSpecimenOpen()
//                        ),
//
//                        backwards_score3_action,
//
//                        new ParallelAction(
//                                frArm.frArmToBar(),
//                                flArm.flArmToBar(),
//                                to_park_action
//                        )
//
////                        to_park2_action
//
//                )
//
//
//        );
//    }
//
//}
//
