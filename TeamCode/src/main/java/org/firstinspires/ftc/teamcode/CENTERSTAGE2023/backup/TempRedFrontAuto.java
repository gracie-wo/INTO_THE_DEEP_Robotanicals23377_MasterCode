package org.firstinspires.ftc.teamcode.CENTERSTAGE2023.backup;////TempRedFrontAuto
//
//package org.firstinspires.ftc.teamcode.CENTERSTAGE2023.backup;
//
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.hardware.DigitalChannel;
//import com.qualcomm.robotcore.hardware.DistanceSensor;
//import com.qualcomm.robotcore.hardware.Servo;
//import com.qualcomm.robotcore.hardware.Blinker;
//import com.qualcomm.robotcore.hardware.Gyroscope;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.eventloop.opmode.Disabled;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//import com.qualcomm.robotcore.util.ElapsedTime;
//import org.firstinspires.ftc.robotcore.external.hardware.camera.BuiltinCameraDirection;
//import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
//import org.firstinspires.ftc.vision.VisionPortal;
//import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
//import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
//import java.util.List;
//import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
//import com.qualcomm.robotcore.hardware.IMU;
//import com.qualcomm.robotcore.util.Range;
//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
//import org.firstinspires.ftc.robotcore.external.tfod.Recognition;
//import org.firstinspires.ftc.vision.tfod.TfodProcessor;
//
//@Autonomous
//
////REMINDER: ENCODERS FOR ALL LINES + ENCODERS FOR APRIL TAGS
////CHANGE MACHINE LEARNING FILES
//public class TempRedFrontAuto extends LinearOpMode{
//
//    //Machine Learning
//    private static final String TFOD_MODEL_ASSET = "blue box ml.tflite";
//    // TFOD_MODEL_FILE points to a model file stored onboard the Robot Controller's storage,
//    // this is used when uploading models directly to the RC using the model upload interface.
//    private static final String TFOD_MODEL_FILE = "/sdcard/FIRST/tflitemodels/blue box ml";
//    // Define the labels recognized in the model for TFOD (must be in training order!)
//    private static final String[] LABELS = {
//            "blue box"
//    };
//    private TfodProcessor tfod;
//
//    // //Encoders
//    // private DcMotor         leftDrive   = null;
//    // private DcMotor         rightDrive  = null;
//    // private IMU             imu         = null;      // Control/Expansion Hub IMU
//
//    // private double          headingError  = 0;
//
//    // // These variable are declared here (as class members) so they can be updated in various methods,
//    // // but still be displayed by sendTelemetry()
//    // private double  targetHeading = 0;
//    // private double  driveSpeed    = 0;
//    // private double  turnSpeed     = 0;
//    // private double  leftSpeed     = 0;
//    // private double  rightSpeed    = 0;
//    // private int     leftTarget    = 0;
//    // private int     rightTarget   = 0;
//
//    // // Calculate the COUNTS_PER_INCH for your specific drive train.
//    // // Go to your motor vendor website to determine your motor's COUNTS_PER_MOTOR_REV
//    // // For external drive gearing, set DRIVE_GEAR_REDUCTION as needed.
//    // // For example, use a value of 2.0 for a 12-tooth spur gear driving a 24-tooth spur gear.
//    // // This is gearing DOWN for less speed and more torque.
//    // // For gearing UP, use a gear ratio less than 1.0. Note this will affect the direction of wheel rotation.
//    // static final double     COUNTS_PER_MOTOR_REV    = 320 ;   // eg: GoBILDA 312 RPM Yellow Jacket
//    // static final double     DRIVE_GEAR_REDUCTION    = 1.0 ;     // No External Gearing.
//    // static final double     WHEEL_DIAMETER_INCHES   = 3.77 ;     // For figuring circumference
//    // static final double     COUNTS_PER_INCH         = (COUNTS_PER_MOTOR_REV * DRIVE_GEAR_REDUCTION) /
//    //                                                   (WHEEL_DIAMETER_INCHES * 3.1415);
//
//    // // These constants define the desired driving/control characteristics
//    // // They can/should be tweaked to suit the specific robot drive train.
//    // static final double     DRIVE_SPEED             = 0.05;     // Max driving speed for better distance accuracy.
//    // static final double     TURN_SPEED              = 0.2;     // Max Turn speed to limit turn rate
//    // static final double     HEADING_THRESHOLD       = 1.0 ;    // How close must the heading get to the target before moving to next step.
//    //                                                           // Requiring more accuracy (a smaller number) will often make the turn take longer to get into the final position.
//    // // Define the Proportional control coefficient (or GAIN) for "heading control".
//    // // We define one value when Turning (larger errors), and the other is used when Driving straight (smaller errors).
//    // // Increase these numbers if the heading does not corrects strongly enough (eg: a heavy robot or using tracks)
//    // // Decrease these numbers if the heading does not settle on the correct value (eg: very agile robot with omni wheels)
//    // static final double     P_TURN_GAIN            = 0.00;     // Larger is more responsive, but also less stable
//    // static final double     P_DRIVE_GAIN           = 0.00;     // Larger is more responsive, but also less stable
//
//    //April Tag
//    private static final boolean USE_WEBCAM = true;  // true for webcam, false for phone camerate AprilTagProcessor aprilTag;
//    private VisionPortal visionPortal;
//    private AprilTagProcessor aprilTag;
//
//    //Wheels
//    private DcMotor frontLeft;
//    private DcMotor frontRight;
//    private DcMotor backRight;
//    private DcMotor backLeft;
//
//    //Arm
//    private DcMotor arm;
//
//    //Claw
//    static final double INCREMENT   = 0.01;     // amount to slew servo each CYCLE_MS cycle
//    static final int    CYCLE_MS    =   10;     // period of each cycle
//    static final double MAX_POS     =  1.0;     // Maximum rotational position
//    static final double MIN_POS     =  0.50;     // Minimum rotational position
//
//    Servo   longClaw;
//    Servo shortClaw;
//    double position = 1;
//    int count = 0;
//    // double  position = (MAX_POS - MIN_POS) / 2; // Start at halfway position
//    //if the claw can go up
//    boolean canGoUp;
//
//    boolean leftLine = false;
//    boolean middleLine = false;
//    boolean rightLine = false;
//
//    @Override
//    public void runOpMode() {
//
//        // Wait for the DS start button to be touched.
//        initAprilTag();
//        initTfod();
//
//        telemetry.addData("DS preview on/off", "3 dots, Camera Stream");
//        telemetry.addData(">", "Touch Play to start OpMode");
//        telemetry.update();
//        waitForStart();
//
//        if (opModeIsActive()) {
//
//            frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
//            backRight = hardwareMap.get(DcMotor.class, "backRight");
//            frontRight = hardwareMap.get(DcMotor.class, "frontRight");
//            backLeft = hardwareMap.get(DcMotor.class, "backLeft");
//
//            arm = hardwareMap.get(DcMotor.class, "arm");
//
//            longClaw = hardwareMap.get(Servo.class, "longClaw");
//            shortClaw = hardwareMap.get(Servo.class, "shortClaw");
//
//            longClaw.setPosition(1);
//            shortClaw.setPosition(0);
//
//            frontLeft.setDirection(DcMotor.Direction.REVERSE);
//            backRight.setDirection(DcMotor.Direction.FORWARD);
//            frontRight.setDirection(DcMotor.Direction.FORWARD);
//            backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//            // /* The next two lines define Hub orientation.
//            //  * The Default Orientation (shown) is when a hub is mounted horizontally with the printed logo pointing UP and the USB port pointing FORWARD.
//            //  *
//            //  * To Do:  EDIT these two lines to match YOUR mounting configuration.
//            //  */
//            // RevHubOrientationOnRobot.LogoFacingDirection logoDirection = RevHubOrientationOnRobot.LogoFacingDirection.UP;
//            // RevHubOrientationOnRobot.UsbFacingDirection  usbDirection  = RevHubOrientationOnRobot.UsbFacingDirection.FORWARD;
//            // RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(logoDirection, usbDirection);
//
//            // // Now initialize the IMU with this mounting orientation
//            // // This sample expects the IMU to be in a REV Hub and named "imu".
//            // imu = hardwareMap.get(IMU.class, "imu");
//            // imu.initialize(new IMU.Parameters(orientationOnRobot));
//
//            // // Ensure the robot is stationary.  Reset the encoders and set the motors to BRAKE mode
//            // frontLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//            // frontRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//            // backLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//            // backRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//            // frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//            // frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//            // backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//            // backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//
//            // // Wait for the game to start (Display Gyro value while waiting)
//            // while (opModeInInit()) {
//            //     telemetry.addData(">", "Robot Heading = %4.0f", getHeading());
//            //     telemetry.update();
//            // }
//
//            // // Set the encoders for closed loop speed control, and reset the heading.
//            // frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            // frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            // backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            // backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//
//            // imu.resetYaw();
//
//            //display box info
//            int middle = 0;
//            int left = 0;
//            int right = 0;
//
//            for(int i = 0; i < 50; i++){
//
//                telemetryTfod();
//
//
//                if(middleLine){
//                    middle++;
//                } else if(rightLine){
//                    right++;
//                } else if(leftLine){
//                    left++;
//                }
//            }
//
//
//            if(middle > left && middle > right){
//                middleLine = true;
//            } else if(left > middle && left > right){
//                leftLine = true;
//            } else if(right > middle && right > left){
//                rightLine = true;
//            } else if(middle == left && middle == right){
//                telemetryTfod();
//            } else if(!middleLine && !rightLine && !leftLine){
//                leftLine = true;
//            } else {
//                middleLine = true;
//                telemetry.addData(">", "we failed");
//            }
//
//            telemetry.update();
//
//
//
//            // Put run blocks here.
//            if(leftLine == true){
//                longClaw.setPosition(0.5);
//
//                //move towards middle line
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.FORWARD);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                backLeft.setPower(0.5);
//                backRight.setPower(0.5);
//                frontRight.setPower(0.5);
//                frontLeft.setPower(0.5);
//
//                sleep(700);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                sleep(180);
//
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.REVERSE);
//                frontRight.setDirection(DcMotor.Direction.REVERSE);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                //left turn
//                backLeft.setPower(-0.5);
//                backRight.setPower(-0.5);
//                frontRight.setPower(-0.5);
//                frontLeft.setPower(-0.5);
//
//                sleep(790);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                sleep(500);
//
//                //put arm down
//                arm.setPower(0.5);
//                sleep(1600);
//
//                arm.setPower(0);
//
//                //backwards
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.FORWARD);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                backLeft.setPower(-0.5);
//                backRight.setPower(-0.5);
//                frontRight.setPower(-0.5);
//                frontLeft.setPower(-0.5);
//
//                sleep(370);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                sleep(400);
//
//                //drop pixel on line
//                longClaw.setPosition(1);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                sleep(100);
//
//                // move backwards
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.FORWARD);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                backLeft.setPower(-0.5);
//                backRight.setPower(-0.5);
//                frontRight.setPower(-0.5);
//                frontLeft.setPower(-0.5);
//
//                sleep(1300);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                //puts arm back into position
//                arm.setPower(-0.5);
//                sleep(2000);
//
//                longClaw.setPosition(0.5);
//
//                //180 turn
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.REVERSE);
//                frontRight.setDirection(DcMotor.Direction.REVERSE);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                backLeft.setPower(0.5);
//                backRight.setPower(0.5);
//                frontRight.setPower(0.5);
//                frontLeft.setPower(0.5);
//
//                sleep(1600);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                sleep(500);
//
//
//            } else if (middleLine == true){
//                longClaw.setPosition(1);
//
//                //move towards middle line
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.FORWARD);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                backLeft.setPower(0.5);
//                backRight.setPower(0.5);
//                frontRight.setPower(0.5);
//                frontLeft.setPower(0.5);
//
//                sleep(230);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                //drops pixel on line (middle)
//                arm.setPower(0.5);
//                sleep(1600);
//
//                arm.setPower(0);
//                sleep(800);
//
//                longClaw.setPosition(0.5);
//
//                arm.setPower(0);
//                sleep(600);
//
//                //puts arm back into position
//                arm.setPower(-0.5);
//                sleep(2000);
//
//                longClaw.setPosition(0.5);
//
//                //move to start of backstage position
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.FORWARD);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                backLeft.setPower(0.5);
//                backRight.setPower(0.5);
//                frontRight.setPower(0.5);
//                frontLeft.setPower(0.5);
//
//                sleep(240);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                sleep(200);
//
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.REVERSE);
//                frontRight.setDirection(DcMotor.Direction.REVERSE);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                //right turn omg im bleeding
//                backLeft.setPower(0.5);
//                backRight.setPower(0.5);
//                frontRight.setPower(0.5);
//                frontLeft.setPower(0.5);
//
//                sleep(870);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                sleep(500);
//
//                //forward
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.FORWARD);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                backLeft.setPower(0.5);
//                backRight.setPower(0.5);
//                frontRight.setPower(0.5);
//                frontLeft.setPower(0.5);
//
//                sleep(1000);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//
//            } else if (rightLine == true){
//                longClaw.setPosition(0.5);
//
//                //move towards middle line
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.FORWARD);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                backLeft.setPower(0.5);
//                backRight.setPower(0.5);
//                frontRight.setPower(0.5);
//                frontLeft.setPower(0.5);
//
//                sleep(600);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                sleep(180);
//
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.REVERSE);
//                frontRight.setDirection(DcMotor.Direction.REVERSE);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                //left turn
//                backLeft.setPower(-0.5);
//                backRight.setPower(-0.5);
//                frontRight.setPower(-0.5);
//                frontLeft.setPower(-0.5);
//
//                sleep(740);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                sleep(500);
//
//                //put arm down
//                arm.setPower(0.5);
//                sleep(1600);
//
//                arm.setPower(0);
//
//                //backwards
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.FORWARD);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                backLeft.setPower(-0.5);
//                backRight.setPower(-0.5);
//                frontRight.setPower(-0.5);
//                frontLeft.setPower(-0.5);
//
//                sleep(1150);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                sleep(400);
//
//                //drop pixel on line
//                longClaw.setPosition(1);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                sleep(100);
//
//                //move backwards
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.FORWARD);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                backLeft.setPower(-0.5);
//                backRight.setPower(-0.5);
//                frontRight.setPower(-0.5);
//                frontLeft.setPower(-0.5);
//
//                sleep(300);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                //puts arm back into position
//                arm.setPower(-0.5);
//                sleep(2000);
//
//                longClaw.setPosition(0.5);
//
//                //180 turn
//                frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                backRight.setDirection(DcMotor.Direction.REVERSE);
//                frontRight.setDirection(DcMotor.Direction.REVERSE);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                backLeft.setPower(0.5);
//                backRight.setPower(0.5);
//                frontRight.setPower(0.5);
//                frontLeft.setPower(0.5);
//
//                sleep(1600);
//
//                backLeft.setPower(0);
//                backRight.setPower(0);
//                frontRight.setPower(0);
//                frontLeft.setPower(0);
//
//                sleep(500);
//
//
//            }
//
//            //standard go to backboard
//            frontLeft.setDirection(DcMotor.Direction.REVERSE);
//            backRight.setDirection(DcMotor.Direction.FORWARD);
//            frontRight.setDirection(DcMotor.Direction.FORWARD);
//            backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//            backLeft.setPower(0.5);
//            backRight.setPower(0.5);
//            frontRight.setPower(0.5);
//            frontLeft.setPower(0.5);
//
//            sleep(500);
//
//            backLeft.setPower(0);
//            backRight.setPower(0);
//            frontRight.setPower(0);
//            frontLeft.setPower(0);
//
//            while(opModeIsActive()){
//                telemetryAprilTag();
//                detectTag();
//                // Push telemetry to the Driver Station.
//                telemetry.update();
//
//                // // Save CPU resources; can resume streaming when needed.
//                // if (gamepad1.dpad_down) {
//                //     visionPortal.stopStreaming();
//                // } else if (gamepad1.dpad_up) {
//                //     visionPortal.resumeStreaming();
//                // }
//
//                // Share the CPU.
//                sleep(20);
//            }
//        }
//
//        // Save more CPU resources when camera is no longer needed.
//        visionPortal.close();
//
//    }   // end method runOpMode()
//
//    /**
//     * Initialize the AprilTag processor.
//     */
//    private void initAprilTag() {
//
//        // Create the AprilTag processor.
//        aprilTag = new AprilTagProcessor.Builder()
//
//                // The following default settings are available to un-comment and edit as needed.
//                //.setDrawAxes(false)
//                //.setDrawCubeProjection(false)
//                //.setDrawTagOutline(true)
//                //.setTagFamily(AprilTagProcessor.TagFamily.TAG_36h11)
//                //.setTagLibrary(AprilTagGameDatabase.getCenterStageTagLibrary())
//                //.setOutputUnits(DistanceUnit.INCH, AngleUnit.DEGREES)
//
//                // == CAMERA CALIBRATION ==
//                // If you do not manually specify calibration parameters, the SDK will attempt
//                // to load a predefined calibration for your camera.
//                //.setLensIntrinsics(578.272, 578.272, 402.145, 221.506)
//                .setLensIntrinsics(664.394, 664.394, 306.229, 235.071)
//                // ... these parameters are fx, fy, cx, cy.
//
//                .build();
//
//        // Adjust Image Decimation to trade-off detection-range for detection-rate.
//        // eg: Some typical detection data using a Logitech C920 WebCam
//        // Decimation = 1 ..  Detect 2" Tag from 10 feet away at 10 Frames per second
//        // Decimation = 2 ..  Detect 2" Tag from 6  feet away at 22 Frames per second
//        // Decimation = 3 ..  Detect 2" Tag from 4  feet away at 30 Frames Per Second (default)
//        // Decimation = 3 ..  Detect 5" Tag from 10 feet away at 30 Frames Per Second (default)
//        // Note: Decimation can be changed on-the-fly to adapt during a match.
//        //aprilTag.setDecimation(3);
//
//        // Create the vision portal by using a builder.
//        VisionPortal.Builder builder = new VisionPortal.Builder();
//
//        // Set the camera (webcam vs. built-in RC phone camera).
//        if (USE_WEBCAM) {
//            builder.setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"));
//        } else {
//            builder.setCamera(BuiltinCameraDirection.BACK);
//        }
//
//        // Choose a camera resolution. Not all cameras support all resolutions.
//        //builder.setCameraResolution(new Size(640, 480));
//
//        // Enable the RC preview (LiveView).  Set "false" to omit camera monitoring.
//        //builder.enableLiveView(true);
//
//        // Set the stream format; MJPEG uses less bandwidth than default YUY2.
//        //builder.setStreamFormat(VisionPortal.StreamFormat.YUY2);
//
//        // Choose whether or not LiveView stops if no processors are enabled.
//        // If set "true", monitor shows solid orange screen if no processors enabled.
//        // If set "false", monitor shows camera view without annotations.
//        //builder.setAutoStopLiveView(false);
//
//        // Set and enable the processor.
//        builder.addProcessor(aprilTag);
//
//        // Build the Vision Portal, using the above settings.
//        visionPortal = builder.build();
//
//        // Disable or re-enable the aprilTag processor at any time.
//        //visionPortal.setProcessorEnabled(aprilTag, true);
//
//    }   // end method initAprilTag()
//
//
//    /**
//     * Add telemetry about AprilTag detections.
//     */
//    private void telemetryAprilTag() {
//
//        List<AprilTagDetection> currentDetections = aprilTag.getDetections();
//        telemetry.addData("# AprilTags Detected", currentDetections.size());
//
//        // Step through the list of detections and display info for each one.
//        for (AprilTagDetection detection : currentDetections) {
//            if (detection.metadata != null) {
//                telemetry.addLine(String.format("\n==== (ID %d) %s", detection.id, detection.metadata.name));
//                telemetry.addLine(String.format("XYZ %6.1f %6.1f %6.1f  (inch)", detection.ftcPose.x, detection.ftcPose.y, detection.ftcPose.z));
//                telemetry.addLine(String.format("PRY %6.1f %6.1f %6.1f  (deg)", detection.ftcPose.pitch, detection.ftcPose.roll, detection.ftcPose.yaw));
//                telemetry.addLine(String.format("RBE %6.1f %6.1f %6.1f  (inch, deg, deg)", detection.ftcPose.range, detection.ftcPose.bearing, detection.ftcPose.elevation));
//            } else {
//                telemetry.addLine(String.format("\n==== (ID %d) Unknown", detection.id));
//                telemetry.addLine(String.format("Center %6.0f %6.0f   (pixels)", detection.center.x, detection.center.y));
//            }
//        }   // end for() loop
//
//        // Add "key" information to telemetry
//        telemetry.addLine("\nkey:\nXYZ = X (Right), Y (Forward), Z (Up) dist.");
//        telemetry.addLine("PRY = Pitch, Roll & Yaw (XYZ Rotation)");
//        telemetry.addLine("RBE = Range, Bearing & Elevation");
//
//    }   // end method telemetryAprilTag()
//
//    public void detectTag(){
//        List<AprilTagDetection> currentDetections = aprilTag.getDetections();
//        telemetry.addData("# AprilTags Detected", currentDetections.size());
//        // boolean double_check;
//        //create array with 3 values to represent 3 april tags
//        boolean[] tags = {false, false, false};
//        double power = 0.0;
//
//        // Step through the list of detections and display info for each one.
//        for (AprilTagDetection detection : currentDetections) {
//            //if the cam detects april tag id, set array index to true
//            if(detection.id == 1 || detection.id == 4){
//                tags[0] = true;
//            }
//            if(detection.id == 2 || detection.id == 5){
//                tags[1] = true;
//            }
//            if(detection.id == 3 || detection.id == 6){
//                tags[2] = true;
//            }
//        }
//
//        if(middleLine){
//            //if cam sees the leftmost tag, move right
//            if(tags[0] == true && tags[1] == false && tags[2] == false){
//                frontLeft.setDirection(DcMotor.Direction.FORWARD);
//                backRight.setDirection(DcMotor.Direction.REVERSE);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                power = -0.5;
//            }
//
//            //if cam sees the rightmost tag, move left
//            if(tags[2] == true && tags[0] == false && tags[1] == false){
//                frontLeft.setDirection(DcMotor.Direction.FORWARD);
//                backRight.setDirection(DcMotor.Direction.REVERSE);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                power = 0.5;
//            }
//
//            //if the cam sees the middle tag...
//            if(tags[1] == true){
//                //if cam sees all 3, move forward
//                if(tags[0] == true && tags[2] == true){
//                    frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                    backRight.setDirection(DcMotor.Direction.FORWARD);
//                    frontRight.setDirection(DcMotor.Direction.FORWARD);
//                    backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                    power = 0.5;
//                }else if (tags[0] == true && tags[2] == false){
//                    //if cam sees left and middle, move right
//                    frontLeft.setDirection(DcMotor.Direction.FORWARD);
//                    backRight.setDirection(DcMotor.Direction.REVERSE);
//                    frontRight.setDirection(DcMotor.Direction.FORWARD);
//                    backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                    power = -0.25;
//                }else if (tags[2] == true && tags[0] == false){
//                    //if cam sees right and middle, move left
//                    frontLeft.setDirection(DcMotor.Direction.FORWARD);
//                    backRight.setDirection(DcMotor.Direction.REVERSE);
//                    frontRight.setDirection(DcMotor.Direction.FORWARD);
//                    backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                    power = 0.25;
//                }
//
//            }
//
//            if(tags[1] == true && tags [0] == false && tags[2] == false){
//                //if cam sees only middle, then it stops
//                // frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                // backRight.setDirection(DcMotor.Direction.FORWARD);
//                // frontRight.setDirection(DcMotor.Direction.FORWARD);
//                // backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                // backLeft.setPower(0.25);
//                // backRight.setPower(0.25);
//                // frontRight.setPower(0.25);
//                // frontLeft.setPower(0.25);
//                if(count != -1){
//                    count += 1;
//                }
//                telemetry.addData("Count is: ", count);
//                if(count > 30){
//
//                    // frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                    // backRight.setDirection(DcMotor.Direction.FORWARD);
//                    // frontRight.setDirection(DcMotor.Direction.FORWARD);
//                    // backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                    // backLeft.setPower(0.25);
//                    // backRight.setPower(0.25);
//                    // frontRight.setPower(0.25);
//                    // frontLeft.setPower(0.25);
//                    // sleep(1000);
//
//                    frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                    backRight.setDirection(DcMotor.Direction.FORWARD);
//                    frontRight.setDirection(DcMotor.Direction.FORWARD);
//                    backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                    backLeft.setPower(0.5);
//                    backRight.setPower(0.5);
//                    frontRight.setPower(0.5);
//                    frontLeft.setPower(0.5);
//
//                    sleep(150);
//
//                    power = 0;
//
//                    backLeft.setPower(0);
//                    backRight.setPower(0);
//                    frontRight.setPower(0);
//                    frontLeft.setPower(0);
//
//                    arm.setPower(0.5);
//                    sleep(1800);
//
//                    longClaw.setPosition(0.5);
//                    shortClaw.setPosition(0.75);
//                    count = -1;
//
//                    arm.setPower(0);
//                    sleep(600);
//
//                    arm.setPower(-0.50);
//                    sleep(400);
//
//                    arm.setPower(0);
//
//
//                }
//            }
//            backLeft.setPower(power);
//            backRight.setPower(power);
//            frontRight.setPower(power);
//            frontLeft.setPower(power);
//            sleep(10);
//
//        } else if(rightLine){
//            //if cam sees the leftmost tag, move right
//            if(tags[0] == true && tags[1] == false && tags[2] == false){
//                frontLeft.setDirection(DcMotor.Direction.FORWARD);
//                backRight.setDirection(DcMotor.Direction.REVERSE);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                power = -0.5;
//            }
//
//            //if cam sees the middle tag, move right
//            if(tags[2] == false && tags[0] == true && tags[1] == false){
//                frontLeft.setDirection(DcMotor.Direction.FORWARD);
//                backRight.setDirection(DcMotor.Direction.REVERSE);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                power = 0.5;
//            }
//
//            //if cam sees left and middle tag, move right
//            if(tags[0] && tags[1] && !tags[2]){
//                //yuh
//            }
//
//            //if the cam sees the right tag...
//            if(tags[2] == true){
//                //if cam sees all 3, move forward
//                if(tags[0] == true && tags[1] == true){
//                    frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                    backRight.setDirection(DcMotor.Direction.FORWARD);
//                    frontRight.setDirection(DcMotor.Direction.FORWARD);
//                    backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                    power = 0.5;
//                }else if (tags[1] == true && tags[0] == false){
//                    //if cam sees right and middle, move right
//                    frontLeft.setDirection(DcMotor.Direction.FORWARD);
//                    backRight.setDirection(DcMotor.Direction.REVERSE);
//                    frontRight.setDirection(DcMotor.Direction.FORWARD);
//                    backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                    power = 0.25;
//                }
//
//            }
//
//            if(tags[2] == true && tags [0] == false && tags[1] == false){
//                //if cam sees only middle, then it stops
//                // frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                // backRight.setDirection(DcMotor.Direction.FORWARD);
//                // frontRight.setDirection(DcMotor.Direction.FORWARD);
//                // backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                // backLeft.setPower(0.25);
//                // backRight.setPower(0.25);
//                // frontRight.setPower(0.25);
//                // frontLeft.setPower(0.25);
//                if(count != -1){
//                    count += 1;
//                }
//                telemetry.addData("Count is: ", count);
//                if(count > 30){
//
//                    // frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                    // backRight.setDirection(DcMotor.Direction.FORWARD);
//                    // frontRight.setDirection(DcMotor.Direction.FORWARD);
//                    // backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                    // backLeft.setPower(0.25);
//                    // backRight.setPower(0.25);
//                    // frontRight.setPower(0.25);
//                    // frontLeft.setPower(0.25);
//                    // sleep(1000);
//
//                    frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                    backRight.setDirection(DcMotor.Direction.FORWARD);
//                    frontRight.setDirection(DcMotor.Direction.FORWARD);
//                    backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                    backLeft.setPower(0.5);
//                    backRight.setPower(0.5);
//                    frontRight.setPower(0.5);
//                    frontLeft.setPower(0.5);
//
//                    sleep(150);
//
//                    power = 0;
//
//                    backLeft.setPower(0);
//                    backRight.setPower(0);
//                    frontRight.setPower(0);
//                    frontLeft.setPower(0);
//
//                    arm.setPower(0.5);
//                    sleep(1800);
//
//                    longClaw.setPosition(0.5);
//                    shortClaw.setPosition(0.75);
//                    count = -1;
//
//                    arm.setPower(0);
//                    sleep(600);
//
//                    arm.setPower(-0.50);
//                    sleep(400);
//
//                    arm.setPower(0);
//
//
//                }
//            }
//            backLeft.setPower(power);
//            backRight.setPower(power);
//            frontRight.setPower(power);
//            frontLeft.setPower(power);
//            sleep(10);
//
//        } else if (leftLine){
//            //if cam sees the rightmost tag, move left
//            if(tags[0] == false && tags[1] == false && tags[2] == true){
//                frontLeft.setDirection(DcMotor.Direction.FORWARD);
//                backRight.setDirection(DcMotor.Direction.REVERSE);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                power = -0.5;
//            }
//
//            //if cam sees the middle tag, move left
//            if(tags[2] == false && tags[0] == true && tags[1] == false){
//                frontLeft.setDirection(DcMotor.Direction.FORWARD);
//                backRight.setDirection(DcMotor.Direction.REVERSE);
//                frontRight.setDirection(DcMotor.Direction.FORWARD);
//                backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                power = 0.5;
//            }
//
//            //if cam sees right and middle tag, move left
//            if(tags[2] && tags[1] && !tags[0]){
//                //yuh
//            }
//
//            //if the cam sees the right tag...
//            if(tags[0] == true){
//                //if cam sees all 3, move forward
//                if(tags[2] == true && tags[1] == true){
//                    frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                    backRight.setDirection(DcMotor.Direction.FORWARD);
//                    frontRight.setDirection(DcMotor.Direction.FORWARD);
//                    backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                    power = 0.5;
//                }else if (tags[1] == true && tags[2] == false){
//                    //if cam sees left and middle, move left
//                    frontLeft.setDirection(DcMotor.Direction.FORWARD);
//                    backRight.setDirection(DcMotor.Direction.REVERSE);
//                    frontRight.setDirection(DcMotor.Direction.FORWARD);
//                    backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                    power = 0.25;
//                }
//
//            }
//
//            if(tags[0] == true && tags [2] == false && tags[1] == false){
//                //if cam sees only middle, then it stops
//                // frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                // backRight.setDirection(DcMotor.Direction.FORWARD);
//                // frontRight.setDirection(DcMotor.Direction.FORWARD);
//                // backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                // backLeft.setPower(0.25);
//                // backRight.setPower(0.25);
//                // frontRight.setPower(0.25);
//                // frontLeft.setPower(0.25);
//                if(count != -1){
//                    count += 1;
//                }
//                telemetry.addData("Count is: ", count);
//                if(count > 30){
//
//
//                    frontLeft.setDirection(DcMotor.Direction.REVERSE);
//                    backRight.setDirection(DcMotor.Direction.FORWARD);
//                    frontRight.setDirection(DcMotor.Direction.FORWARD);
//                    backLeft.setDirection(DcMotor.Direction.REVERSE);
//
//                    backLeft.setPower(0.5);
//                    backRight.setPower(0.5);
//                    frontRight.setPower(0.5);
//                    frontLeft.setPower(0.5);
//
//                    sleep(150);
//
//                    power = 0;
//
//                    backLeft.setPower(0);
//                    backRight.setPower(0);
//                    frontRight.setPower(0);
//                    frontLeft.setPower(0);
//
//                    arm.setPower(0.5);
//                    sleep(1600);
//
//                    longClaw.setPosition(0.5);
//                    shortClaw.setPosition(0.75);
//                    count = -1;
//
//                    arm.setPower(0);
//                    sleep(800);
//
//                    arm.setPower(-0.50);
//                    sleep(400);
//
//                    arm.setPower(0);
//
//
//                }
//            }
//            backLeft.setPower(power);
//            backRight.setPower(power);
//            frontRight.setPower(power);
//            frontLeft.setPower(power);
//            sleep(10);
//        }
//
//    }
//
//
//    // /*
//    //  * ====================================================================================================
//    //  * Driving "Helper" functions are below this line.
//    //  * These provide the high and low level methods that handle driving straight and turning.
//    //  * ====================================================================================================
//    //  */
//
//    // // **********  HIGH Level driving functions.  ********************
//
//    // /**
//    // *  Drive in a straight line, on a fixed compass heading (angle), based on encoder counts.
//    // *  Move will stop if either of these conditions occur:
//    // *  1) Move gets to the desired position
//    // *  2) Driver stops the OpMode running.
//    // *
//    // * @param maxDriveSpeed MAX Speed for forward/rev motion (range 0 to +1.0) .
//    // * @param distance   Distance (in inches) to move from current position.  Negative distance means move backward.
//    // * @param heading      Absolute Heading Angle (in Degrees) relative to last gyro reset.
//    // *                   0 = fwd. +ve is CCW from fwd. -ve is CW from forward.
//    // *                   If a relative angle is required, add/subtract from the current robotHeading.
//    // */
//    // public void driveStraight(double maxDriveSpeed,
//    //                           double distance,
//    //                           double heading) {
//
//    //     // Ensure that the OpMode is still active
//    //     if (opModeIsActive()) {
//
//    //         // Determine new target position, and pass to motor controller
//    //         int moveCounts = (int)(distance * COUNTS_PER_INCH);
//    //         leftTarget = 300;
//    //         rightTarget = 300;
//
//    //         // Set Target FIRST, then turn on RUN_TO_POSITION
//    //         leftDrive.setTargetPosition(leftTarget);
//    //         rightDrive.setTargetPosition(rightTarget);
//
//    //         leftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//    //         rightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//
//    //         // Set the required driving speed  (must be positive for RUN_TO_POSITION)
//    //         // Start driving straight, and then enter the control loop
//    //         maxDriveSpeed = Math.abs(maxDriveSpeed);
//    //         moveRobot(0.02, 0);
//
//    //         // keep looping while we are still active, and BOTH motors are running.
//    //         while (opModeIsActive() &&
//    //               (leftDrive.isBusy() && rightDrive.isBusy())) {
//
//    //             // Determine required steering to keep on heading
//    //             turnSpeed = getSteeringCorrection(heading, P_DRIVE_GAIN);
//
//    //             // if driving in reverse, the motor correction also needs to be reversed
//    //             if (distance < 0)
//    //                 turnSpeed *= -1.0;
//
//    //             // Apply the turning correction to the current driving speed.
//    //             moveRobot(0.02, 0);
//
//    //             // Display drive status for the driver.
//    //             sendTelemetry(true);
//    //         }
//
//    //         // Stop all motion & Turn off RUN_TO_POSITION
//    //         moveRobot(0, 0);
//    //         leftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//    //         rightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//    //     }
//    // }
//
//    // /**
//    //  *  Spin on the central axis to point in a new direction.
//    //  *  <p>
//    //  *  Move will stop if either of these conditions occur:
//    //  *  <p>
//    //  *  1) Move gets to the heading (angle)
//    //  *  <p>
//    //  *  2) Driver stops the OpMode running.
//    //  *
//    //  * @param maxTurnSpeed Desired MAX speed of turn. (range 0 to +1.0)
//    //  * @param heading Absolute Heading Angle (in Degrees) relative to last gyro reset.
//    //  *              0 = fwd. +ve is CCW from fwd. -ve is CW from forward.
//    //  *              If a relative angle is required, add/subtract from current heading.
//    //  */
//    // public void turnToHeading(double maxTurnSpeed, double heading) {
//
//    //     // Run getSteeringCorrection() once to pre-calculate the current error
//    //     getSteeringCorrection(heading, P_DRIVE_GAIN);
//
//    //     // keep looping while we are still active, and not on heading.
//    //     while (opModeIsActive() && (Math.abs(headingError) > HEADING_THRESHOLD)) {
//
//    //         // Determine required steering to keep on heading
//    //         turnSpeed = getSteeringCorrection(heading, P_TURN_GAIN);
//
//    //         // Clip the speed to the maximum permitted value.
//    //         turnSpeed = Range.clip(turnSpeed, -maxTurnSpeed, maxTurnSpeed);
//
//    //         // Pivot in place by applying the turning correction
//    //         moveRobot(0, turnSpeed);
//
//    //         // Display drive status for the driver.
//    //         sendTelemetry(false);
//    //     }
//
//    //     // Stop all motion;
//    //     moveRobot(0, 0);
//    // }
//
//    // /**
//    //  *  Obtain & hold a heading for a finite amount of time
//    //  *  <p>
//    //  *  Move will stop once the requested time has elapsed
//    //  *  <p>
//    //  *  This function is useful for giving the robot a moment to stabilize it's heading between movements.
//    //  *
//    //  * @param maxTurnSpeed      Maximum differential turn speed (range 0 to +1.0)
//    //  * @param heading    Absolute Heading Angle (in Degrees) relative to last gyro reset.
//    //  *                   0 = fwd. +ve is CCW from fwd. -ve is CW from forward.
//    //  *                   If a relative angle is required, add/subtract from current heading.
//    //  * @param holdTime   Length of time (in seconds) to hold the specified heading.
//    //  */
//    // public void holdHeading(double maxTurnSpeed, double heading, double holdTime) {
//
//    //     ElapsedTime holdTimer = new ElapsedTime();
//    //     holdTimer.reset();
//
//    //     // keep looping while we have time remaining.
//    //     while (opModeIsActive() && (holdTimer.time() < holdTime)) {
//    //         // Determine required steering to keep on heading
//    //         turnSpeed = getSteeringCorrection(heading, P_TURN_GAIN);
//
//    //         // Clip the speed to the maximum permitted value.
//    //         turnSpeed = Range.clip(turnSpeed, -maxTurnSpeed, maxTurnSpeed);
//
//    //         // Pivot in place by applying the turning correction
//    //         moveRobot(0, turnSpeed);
//
//    //         // Display drive status for the driver.
//    //         sendTelemetry(false);
//    //     }
//
//    //     // Stop all motion;
//    //     moveRobot(0, 0);
//    // }
//
//    // // **********  LOW Level driving functions.  ********************
//
//    // /**
//    //  * Use a Proportional Controller to determine how much steering correction is required.
//    //  *
//    //  * @param desiredHeading        The desired absolute heading (relative to last heading reset)
//    //  * @param proportionalGain      Gain factor applied to heading error to obtain turning power.
//    //  * @return                      Turning power needed to get to required heading.
//    //  */
//    // public double getSteeringCorrection(double desiredHeading, double proportionalGain) {
//    //     targetHeading = desiredHeading;  // Save for telemetry
//
//    //     // Determine the heading current error
//    //     headingError = targetHeading - getHeading();
//
//    //     // Normalize the error to be within +/- 180 degrees
//    //     while (headingError > 180)  headingError -= 360;
//    //     while (headingError <= -180) headingError += 360;
//
//    //     // Multiply the error by the gain to determine the required steering correction/  Limit the result to +/- 1.0
//    //     return Range.clip(headingError * proportionalGain, -1, 1);
//    // }
//
//    // /**
//    //  * Take separate drive (fwd/rev) and turn (right/left) requests,
//    //  * combines them, and applies the appropriate speed commands to the left and right wheel motors.
//    //  * @param drive forward motor speed
//    //  * @param turn  clockwise turning motor speed.
//    //  */
//    // public void moveRobot(double drive, double turn) {
//    //     driveSpeed = drive;     // save this value as a class member so it can be used by telemetry.
//    //     turnSpeed  = turn;      // save this value as a class member so it can be used by telemetry.
//
//    //     leftSpeed  = drive - turn;
//    //     rightSpeed = drive + turn;
//
//    //     // Scale speeds down if either one exceeds +/- 1.0;
//    //     // double max = Math.max(Math.abs(leftSpeed), Math.abs(rightSpeed));
//    //     // if (max > 1.0)
//    //     // {
//    //     //     leftSpeed /= max;
//    //     //     rightSpeed /= max;
//    //     // }
//
//    //     leftDrive.setPower(leftSpeed);
//    //     rightDrive.setPower(rightSpeed);
//    // }
//
//    // /**
//    //  *  Display the various control parameters while driving
//    //  *
//    //  * @param straight  Set to true if we are driving straight, and the encoder positions should be included in the telemetry.
//    //  */
//    // private void sendTelemetry(boolean straight) {
//
//    //     if (straight) {
//    //         telemetry.addData("Motion", "Drive Straight");
//    //         telemetry.addData("Target Pos L:R",  "%7d:%7d",      leftTarget,  rightTarget);
//    //         telemetry.addData("Actual Pos L:R",  "%7d:%7d",      leftDrive.getCurrentPosition(),
//    //                 rightDrive.getCurrentPosition());
//    //     } else {
//    //         telemetry.addData("Motion", "Turning");
//    //     }
//
//    //     telemetry.addData("Heading- Target : Current", "%5.2f : %5.0f", targetHeading, getHeading());
//    //     telemetry.addData("Error  : Steer Pwr",  "%5.1f : %5.1f", headingError, turnSpeed);
//    //     telemetry.addData("Wheel Speeds L : R", "%5.2f : %5.2f", leftSpeed, rightSpeed);
//    //     telemetry.update();
//    // }
//
//    // /**
//    //  * read the Robot heading directly from the IMU (in degrees)
//    //  */
//    // public double getHeading() {
//    //     YawPitchRollAngles orientation = imu.getRobotYawPitchRollAngles();
//    //     return orientation.getYaw(AngleUnit.DEGREES);
//    // }
//
//    //Machine Learning Methods
//    private void initTfod() {
//
//        // Create the TensorFlow processor by using a builder.
//        tfod = new TfodProcessor.Builder()
//
//                .setModelFileName(TFOD_MODEL_ASSET)
//
//                // The following default settings are available to un-comment and edit as needed to
//                // set parameters for custom models.
//                .setModelLabels(LABELS)
//                //.setIsModelTensorFlow2(true)
//                .setIsModelQuantized(true)
//                //.setModelInputSize(300)
//                //.setModelAspectRatio(16.0 / 9.0)
//
//                .build();
//
//        // Create the vision portal by using a builder.
//        VisionPortal.Builder builder = new VisionPortal.Builder();
//
//        // Set the camera (webcam vs. built-in RC phone camera).
//        if (USE_WEBCAM) {
//            builder.setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"));
//        } else {
//            builder.setCamera(BuiltinCameraDirection.BACK);
//        }
//
//        builder.addProcessor(tfod);
//
//        // Build the Vision Portal, using the above settings.
//        visionPortal = builder.build();
//
//    }
//
//    private void telemetryTfod() {
//
//        double x = 0.0;
//        double y = 0.0;
//
//        // tfod.activate();
//        List<Recognition> currentRecognitions = tfod.getRecognitions();
//        for(int i = 0; i < 10000; i++){
//            tfod.getFreshRecognitions();
//        }
//        telemetry.addData("# Objects Detected", currentRecognitions.size());
//
//        // Step through the list of recognitions and display info for each one.
//        for (Recognition recognition : currentRecognitions) {
//            x = (recognition.getLeft() + recognition.getRight()) / 2 ;
//            y = (recognition.getTop()  + recognition.getBottom()) / 2 ;
//
//            telemetry.addData(""," ");
//            telemetry.addData("Image", "%s (%.0f %% Conf.)", recognition.getLabel(), recognition.getConfidence() * 100);
//            telemetry.addData("- Position", "%.0f / %.0f", x, y);
//            telemetry.addData("- Size", "%.0f x %.0f", recognition.getWidth(), recognition.getHeight());
//
//            sleep(100);
//        }
//
//
//        if (x > 110 && x < 350){
//            telemetry.addData(">", "middle line");
//            middleLine = true;
//
//        } else if (x > 450){
//            telemetry.addData(">", "right line");
//            rightLine = true;
//
//        } else if (x > 0 && x < 50){
//            telemetry.addData(">", "left line");
//            leftLine = true;
//
//        }
//
//
//
//    }
//
//
//}
//
//
//
//
//
//
//
//
//