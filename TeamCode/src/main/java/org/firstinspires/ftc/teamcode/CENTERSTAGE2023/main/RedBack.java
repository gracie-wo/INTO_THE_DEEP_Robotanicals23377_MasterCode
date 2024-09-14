package org.firstinspires.ftc.teamcode.CENTERSTAGE2023.main;////RedBack
//package org.firstinspires.ftc.teamcode.CENTERSTAGEMain;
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
//public class RedBack extends LinearOpMode {
//
//    //Machine Learning
//    private static final String TFOD_MODEL_ASSET = "red box updated.tflite";
//    // TFOD_MODEL_FILE points to a model file stored onboard the Robot Controller's storage,
//    // this is used when uploading models directly to the RC using the model upload interface.
//    private static final String TFOD_MODEL_FILE = "/sdcard/FIRST/tflitemodels/red box updated";
//    // Define the labels recognized in the model for TFOD (must be in training order!)
//    private static final String[] LABELS = {
//            "red box"
//    };
//    private TfodProcessor tfod;
//
//    private static final boolean USE_WEBCAM = true;  // true for webcam, false for phone camerate AprilTagProcessor aprilTag;
//    private VisionPortal visionPortal;
//
//    boolean middleLine = false;
//    boolean leftLine = false;
//    boolean rightLine = false;
//
//    /* Declare OpMode members. */
//    private DcMotor         leftDrive   = null;
//    private DcMotor         rightDrive  = null;
//    private DcMotor         backRightDrive = null;
//    private DcMotor         backLeftDrive = null;
//
//    private DcMotor         arm = null;
//
//    private Servo longClaw = null;
//    private Servo shortClaw = null;
//
//    private IMU             imu         = null;      // Control/Expansion Hub IMU
//
//    private double          headingError  = 0;
//
//    // These variable are declared here (as class members) so they can be updated in various methods,
//    // but still be displayed by sendTelemetry()
//    private double  targetHeading = 0;
//    private double  driveSpeed    = 0;
//    private double  turnSpeed     = 0;
//    private double  leftSpeed     = 0;
//    private double  rightSpeed    = 0;
//    private int     leftTarget    = 0;
//    private int     rightTarget   = 0;
//
//    private ElapsedTime     runtime = new ElapsedTime();
//
//    // Calculate the COUNTS_PER_INCH for your specific drive train.
//    // Go to your motor vendor website to determine your motor's COUNTS_PER_MOTOR_REV
//    // For external drive gearing, set DRIVE_GEAR_REDUCTION as needed.
//    // For example, use a value of 2.0 for a 12-tooth spur gear driving a 24-tooth spur gear.
//    // This is gearing DOWN for less speed and more torque.
//    // For gearing UP, use a gear ratio less than 1.0. Note this will affect the direction of wheel rotation.
//    static final double     COUNTS_PER_MOTOR_REV    = 537.7 ;   // eg: GoBILDA 312 RPM Yellow Jacket
//    static final double     DRIVE_GEAR_REDUCTION    = 1.0 ;     // No External Gearing.
//    static final double     WHEEL_DIAMETER_INCHES   = 4.0 ;     // For figuring circumference
//    static final double     COUNTS_PER_INCH         = (COUNTS_PER_MOTOR_REV * DRIVE_GEAR_REDUCTION) /
//            (WHEEL_DIAMETER_INCHES * 3.1415);
//
//    // These constants define the desired driving/control characteristics
//    // They can/should be tweaked to suit the specific robot drive train.
//    static final double     ARM_SPEED               = 0.6;
//    static final double     DRIVE_SPEED             = 0.4;     // Max driving speed for better distance accuracy.
//    static final double     TURN_SPEED              = 0.4;     // Max Turn speed to limit turn rate
//    static final double     HEADING_THRESHOLD       = 1.0 ;    // How close must the heading get to the target before moving to next step.
//    // Requiring more accuracy (a smaller number) will often make the turn take longer to get into the final position.
//    // Define the Proportional control coefficient (or GAIN) for "heading control".
//    // We define one value when Turning (larger errors), and the other is used when Driving straight (smaller errors).
//    // Increase these numbers if the heading does not corrects strongly enough (eg: a heavy robot or using tracks)
//    // Decrease these numbers if the heading does not settle on the correct value (eg: very agile robot with omni wheels)
//    static final double     P_TURN_GAIN            = 0.02;     // Larger is more responsive, but also less stable
//    static final double     P_DRIVE_GAIN           = 0.03;     // Larger is more responsive, but also less stable
//
//
//    @Override
//    public void runOpMode() {
//        int line = 0;
//
//        initTfod();
//
//        // Initialize the drive system variables.
//        leftDrive  = hardwareMap.get(DcMotor.class, "frontLeft");
//        rightDrive = hardwareMap.get(DcMotor.class, "frontRight");
//        backRightDrive = hardwareMap.get(DcMotor.class, "backRight");
//        backLeftDrive = hardwareMap.get(DcMotor.class, "backLeft");
//
//        arm = hardwareMap.get(DcMotor.class, "arm");
//
//        longClaw = hardwareMap.get(Servo.class, "longClaw");
//        shortClaw = hardwareMap.get(Servo.class, "shortClaw");
//
//        // To drive forward, most robots need the motor on one side to be reversed, because the axles point in opposite directions.
//        // When run, this OpMode should start both motors driving forward. So adjust these two lines based on your first test drive.
//        // Note: The settings here assume direct drive on left and right wheels.  Gear Reduction or 90 Deg drives may require direction flips
//        leftDrive.setDirection(DcMotor.Direction.REVERSE);
//        rightDrive.setDirection(DcMotor.Direction.FORWARD);
//        backRightDrive.setDirection(DcMotor.Direction.FORWARD);
//        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
//
//        arm.setDirection(DcMotor.Direction.FORWARD);
//
//        /* The next two lines define Hub orientation.
//         * The Default Orientation (shown) is when a hub is mounted horizontally with the printed logo pointing UP and the USB port pointing FORWARD.
//         *
//         * To Do:  EDIT these two lines to match YOUR mounting configuration.
//         */
//        RevHubOrientationOnRobot.LogoFacingDirection logoDirection = RevHubOrientationOnRobot.LogoFacingDirection.UP;
//        RevHubOrientationOnRobot.UsbFacingDirection  usbDirection  = RevHubOrientationOnRobot.UsbFacingDirection.LEFT;
//        RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(logoDirection, usbDirection);
//
//        // Now initialize the IMU with this mounting orientation
//        // This sample expects the IMU to be in a REV Hub and named "imu".
//        imu = hardwareMap.get(IMU.class, "imu");
//        imu.initialize(new IMU.Parameters(orientationOnRobot));
//
//        // Ensure the robot is stationary.  Reset the encoders and set the motors to BRAKE mode
//        leftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        rightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        backRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        backLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//
//        arm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//
//        leftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        rightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        backRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        backLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//
//        arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//
//        // Wait for the game to start (Display Gyro value while waiting)
//        while (opModeInInit()) {
//            line = telemetryTfod();
//        }
//
//        // Set the encoders for closed loop speed control, and reset the heading.
//        leftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        rightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        backRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        backLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//
//        arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//
//        imu.resetYaw();
//
//        line = 1;
//        //display box info
//        if(line == 0){
//            telemetry.addData(">", "left line");
//            leftLine = true;
//        } else if (line == 1){
//            telemetry.addData(">", "middle line");
//            middleLine = true;
//        } else if (line == 2){
//            telemetry.addData(">", "right line");
//            rightLine = true;
//        } else {
//            middleLine = true;
//        }
//
//        telemetry.update();
//
//        // Pathway:
//        if(middleLine){
//            shortClaw.setPosition(0);
//            driveRnL(DRIVE_SPEED, -3.0, 3.0, 5.0, false);
//            encoderDrive(DRIVE_SPEED, 13.5, 13.5, 30.0, false);
//
//            //put pixel on line
//            //claw -> true = up, down = false
//            armDrive(ARM_SPEED, 54.0, 5.0, true);
//            armDrive(ARM_SPEED, 0.0, 5.0, true);
//            sleep(500);
//
//            armDrive(ARM_SPEED, -54.0, 5.0, true);
//
//            //to backboard
//            driveRnL(DRIVE_SPEED, -17.0, 17.0, 5.0, true);
//            encoderDrive(DRIVE_SPEED, 43.5, 43.5, 30.0, true);
//            turnToHeading(TURN_SPEED, -90.0, true);
//            encoderDrive(DRIVE_SPEED, 95.0, 95.0, 30.0, true);
//            driveRnL(DRIVE_SPEED, 29.0, -29.0, 5.0, true);
//
//            //to back
//            encoderDrive(DRIVE_SPEED, 13.0, 13.0, 5.0, true);
//            armDrive(ARM_SPEED, 43.0, 43.0, true);
//            armDrive(ARM_SPEED, 0.0, 5.0, true);
//            sleep(300);
//            shortClaw.setPosition(0.75);
//            armDrive(ARM_SPEED, 0.0, 5.0, true);
//            sleep(100);
//
//            armDrive(ARM_SPEED, -20.0, 5.0, true);
//
//        }else if (leftLine){
//            shortClaw.setPosition(0);
//            driveRnL(DRIVE_SPEED, -10.5, 10.5, 11.0, false);
//            encoderDrive(DRIVE_SPEED, 2.5, 2.5, 30.0, false);
//
//            //put pixel on line
//            armDrive(ARM_SPEED, 54.0, 5.0, true);
//            armDrive(ARM_SPEED, 0.0, 5.0, true);
//            sleep(500);
//
//            armDrive(ARM_SPEED, -54.0, 5.0, true);
//            // to backboard
//            driveRnL(DRIVE_SPEED, -12.25, 12.25, 11.0, true);
//            encoderDrive(DRIVE_SPEED, 50.5, 50.5, 30.0, true);
//            turnToHeading(TURN_SPEED, -90.0, true);
//            encoderDrive(DRIVE_SPEED, 90.0, 90.0, 30.0, true);
//            driveRnL(DRIVE_SPEED, 17.5, -17.5, 5.0, true);
//
//            //to back
//            encoderDrive(DRIVE_SPEED, 16.5, 16.5, 5.0, true);
//            armDrive(ARM_SPEED, 43.0, 43.0, true);
//            armDrive(ARM_SPEED, 0.0, 5.0, true);
//            sleep(300);
//            shortClaw.setPosition(0.75);
//            armDrive(ARM_SPEED, 0.0, 5.0, true);
//            sleep(100);
//
//            armDrive(ARM_SPEED, -20.0, 5.0, true);
//
//        }else if (rightLine){
//            shortClaw.setPosition(0);
//            driveRnL(DRIVE_SPEED, -2.5, 2.5, 3.0, false);
//            encoderDrive(DRIVE_SPEED, 7.5, 7.5, 30.0, false);
//            turnToHeading(TURN_SPEED, -40.0, false);
//
//            armDrive(ARM_SPEED, 54.0, 5.0, false);
//            armDrive(ARM_SPEED, 0.0, 5.0, true);
//            sleep(500);
//
//            armDrive(ARM_SPEED, -54.0, 5.0, true);
//
//            // to backboard
//            turnToHeading(TURN_SPEED, 5.0, true);
//            encoderDrive(DRIVE_SPEED, 46.5, 46.5, 30.0, true);
//            turnToHeading(TURN_SPEED, -90.0, true);
//            encoderDrive(DRIVE_SPEED, 90.0, 90.0, 30.0, true);
//            driveRnL(DRIVE_SPEED, 35, -35, 5.0, true);
//
//            //to back
//            encoderDrive(DRIVE_SPEED, 8.0, 8.0, 5.0, true);
//            armDrive(ARM_SPEED, 43.0, 43.0, true);
//            armDrive(ARM_SPEED, 0.0, 5.0, true);
//            sleep(300);
//            shortClaw.setPosition(0.75);
//            armDrive(ARM_SPEED, 0.0, 5.0, true);
//            sleep(100);
//
//            armDrive(ARM_SPEED, -20.0, 5.0, true);
//
//        }
//
//
//
//
//
//        telemetry.addData("Path", "Complete");
//        telemetry.update();
//        sleep(1000);  // Pause to display last telemetry message.
//    }
//
//    public void armDrive(double speed, double armInches,
//                         double timeoutS, boolean claw) {
//
//        int armTarget;
//
//        // Ensure that the OpMode is still active
//        if (opModeIsActive()) {
//            if(!claw){
//                longClaw.setPosition(1);
//            }
//
//            // Determine new target position, and pass to motor controller
//            armTarget= arm.getCurrentPosition() + (int)(armInches * COUNTS_PER_INCH);
//
//
//            arm.setTargetPosition(armTarget);
//
//            // Turn On RUN_TO_POSITION
//            arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//
//
//            // reset the timeout time and start motion.
//            runtime.reset();
//            arm.setPower(Math.abs(speed));
//
//            // keep looping while we are still active, and there is time left, and both motors are running.
//            // Note: We use (isBusy() && isBusy()) in the loop test, which means that when EITHER motor hits
//            // its target position, the motion will stop.  This is "safer" in the event that the robot will
//            // always end the motion as soon as possible.
//            // However, if you require that BOTH motors have finished their moves before the robot continues
//            // onto the next step, use (isBusy() || isBusy()) in the loop test.
//            while (opModeIsActive() &&
//                    (runtime.seconds() < timeoutS) &&
//                    (arm.isBusy())) {
//
//                // Display it for the driver.
//                telemetry.addData("Running to",  " %7d", armTarget);
//                telemetry.addData("Currently at",  " at %7d",
//                        arm.getCurrentPosition());
//                telemetry.update();
//            }
//
//            // Stop all motion;
//            arm.setPower(0);
//
//
//            // Turn off RUN_TO_POSITION
//            arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            // rightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            // backLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            // backRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//
//            sleep(250);   // optional pause after each move.
//
//            if(claw){
//                longClaw.setPosition(0.5);
//            }
//        }
//    }
//
//    public void encoderDrive(double speed,
//                             double leftInches, double rightInches,
//                             double timeoutS, boolean claw) {
//
//        leftDrive.setDirection(DcMotor.Direction.REVERSE);
//        rightDrive.setDirection(DcMotor.Direction.FORWARD);
//        backRightDrive.setDirection(DcMotor.Direction.FORWARD);
//        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
//
//        int newLeftTarget;
//        int newRightTarget;
//        int backRightTarget;
//        int backLeftTarget;
//
//        // Ensure that the OpMode is still active
//        if (opModeIsActive()) {
//            if(claw){
//                longClaw.setPosition(0.5);
//            } else {
//                longClaw.setPosition(1);
//            }
//
//            // Determine new target position, and pass to motor controller
//            newLeftTarget = leftDrive.getCurrentPosition() + (int)(leftInches * COUNTS_PER_INCH);
//            newRightTarget = rightDrive.getCurrentPosition() + (int)(rightInches * COUNTS_PER_INCH);
//            backRightTarget = backRightDrive.getCurrentPosition() + (int)(rightInches * COUNTS_PER_INCH);
//            backLeftTarget = backLeftDrive.getCurrentPosition() + (int)(leftInches * COUNTS_PER_INCH);
//
//            leftDrive.setTargetPosition(newLeftTarget);
//            rightDrive.setTargetPosition(newRightTarget);
//            backLeftDrive.setTargetPosition(backLeftTarget);
//            backRightDrive.setTargetPosition(backRightTarget);
//
//            // Turn On RUN_TO_POSITION
//            leftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//            rightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//            backLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//            backRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//
//            // reset the timeout time and start motion.
//            runtime.reset();
//            leftDrive.setPower(Math.abs(speed));
//            rightDrive.setPower(Math.abs(speed));
//            backLeftDrive.setPower(Math.abs(speed));
//            backRightDrive.setPower(Math.abs(speed));
//
//            // keep looping while we are still active, and there is time left, and both motors are running.
//            // Note: We use (isBusy() && isBusy()) in the loop test, which means that when EITHER motor hits
//            // its target position, the motion will stop.  This is "safer" in the event that the robot will
//            // always end the motion as soon as possible.
//            // However, if you require that BOTH motors have finished their moves before the robot continues
//            // onto the next step, use (isBusy() || isBusy()) in the loop test.
//            while (opModeIsActive() &&
//                    (runtime.seconds() < timeoutS) &&
//                    (leftDrive.isBusy() && rightDrive.isBusy())) {
//
//                // Display it for the driver.
//                telemetry.addData("Running to",  " %7d :%7d", newLeftTarget,  newRightTarget);
//                telemetry.addData("Currently at",  " at %7d :%7d",
//                        leftDrive.getCurrentPosition(), rightDrive.getCurrentPosition());
//                telemetry.update();
//            }
//
//            // Stop all motion;
//            leftDrive.setPower(0);
//            rightDrive.setPower(0);
//            backLeftDrive.setPower(0);
//            backRightDrive.setPower(0);
//
//            // Turn off RUN_TO_POSITION
//            leftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            rightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            backLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            backRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//
//            sleep(250);   // optional pause after each move.
//        }
//    }
//
//    public void driveRnL(double speed,
//                         double leftInches, double rightInches,
//                         double timeoutS, boolean claw) {
//
//        leftDrive.setDirection(DcMotor.Direction.REVERSE);
//        rightDrive.setDirection(DcMotor.Direction.FORWARD);
//        backRightDrive.setDirection(DcMotor.Direction.FORWARD);
//        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
//
//        int newLeftTarget;
//        int newRightTarget;
//        int backRightTarget;
//        int backLeftTarget;
//
//        // Ensure that the OpMode is still active
//        if (opModeIsActive()) {
//            if(claw){
//                longClaw.setPosition(0.5);
//            } else {
//                longClaw.setPosition(1);
//            }
//
//            // Determine new target position, and pass to motor controller
//            newLeftTarget = leftDrive.getCurrentPosition() + (int)(leftInches * COUNTS_PER_INCH);
//            newRightTarget = rightDrive.getCurrentPosition() + (int)(rightInches * COUNTS_PER_INCH);
//            backRightTarget = backRightDrive.getCurrentPosition() + (int)(leftInches * COUNTS_PER_INCH);
//            backLeftTarget = backLeftDrive.getCurrentPosition() + (int)(rightInches * COUNTS_PER_INCH);
//
//            leftDrive.setTargetPosition(newLeftTarget);
//            rightDrive.setTargetPosition(newRightTarget);
//            backLeftDrive.setTargetPosition(backLeftTarget);
//            backRightDrive.setTargetPosition(backRightTarget);
//
//            // Turn On RUN_TO_POSITION
//            leftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//            rightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//            backLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//            backRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//
//            // reset the timeout time and start motion.
//            runtime.reset();
//            leftDrive.setPower(Math.abs(speed));
//            rightDrive.setPower(Math.abs(speed));
//            backLeftDrive.setPower(Math.abs(speed));
//            backRightDrive.setPower(Math.abs(speed));
//
//            // keep looping while we are still active, and there is time left, and both motors are running.
//            // Note: We use (isBusy() && isBusy()) in the loop test, which means that when EITHER motor hits
//            // its target position, the motion will stop.  This is "safer" in the event that the robot will
//            // always end the motion as soon as possible.
//            // However, if you require that BOTH motors have finished their moves before the robot continues
//            // onto the next step, use (isBusy() || isBusy()) in the loop test.
//            while (opModeIsActive() &&
//                    (runtime.seconds() < timeoutS) &&
//                    (leftDrive.isBusy() && rightDrive.isBusy())) {
//
//                // Display it for the driver.
//                telemetry.addData("Running to",  " %7d :%7d", newLeftTarget,  newRightTarget);
//                telemetry.addData("Currently at",  " at %7d :%7d",
//                        leftDrive.getCurrentPosition(), rightDrive.getCurrentPosition());
//                telemetry.update();
//            }
//
//            // Stop all motion;
//            leftDrive.setPower(0);
//            rightDrive.setPower(0);
//            backLeftDrive.setPower(0);
//            backRightDrive.setPower(0);
//
//            // Turn off RUN_TO_POSITION
//            leftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            rightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            backLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            backRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//
//            sleep(250);   // optional pause after each move.
//        }
//    }
//
//    public void turnToHeading(double maxTurnSpeed, double heading, boolean claw) {
//
//        leftDrive.setDirection(DcMotor.Direction.REVERSE);
//        rightDrive.setDirection(DcMotor.Direction.FORWARD);
//        backRightDrive.setDirection(DcMotor.Direction.FORWARD);
//        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
//
//        // Run getSteeringCorrection() once to pre-calculate the current error
//        getSteeringCorrection(heading, P_DRIVE_GAIN);
//
//        // keep looping while we are still active, and not on heading.
//        while (opModeIsActive() && (Math.abs(headingError) > HEADING_THRESHOLD)) {
//            if(claw){
//                longClaw.setPosition(0.5);
//            } else {
//                longClaw.setPosition(1);
//            }
//
//            // Determine required steering to keep on heading
//            turnSpeed = getSteeringCorrection(heading, P_TURN_GAIN);
//
//            // Clip the speed to the maximum permitted value.
//            turnSpeed = Range.clip(turnSpeed, -maxTurnSpeed, maxTurnSpeed);
//
//            // Pivot in place by applying the turning correction
//            moveRobot(0, turnSpeed);
//
//            // Display drive status for the driver.
//            sendTelemetry(false);
//        }
//
//        // Stop all motion;
//        moveRobot(0, 0);
//    }
//
//    public void holdHeading(double maxTurnSpeed, double heading, double holdTime) {
//
//        ElapsedTime holdTimer = new ElapsedTime();
//        holdTimer.reset();
//
//        // keep looping while we have time remaining.
//        while (opModeIsActive() && (holdTimer.time() < holdTime)) {
//            // Determine required steering to keep on heading
//            turnSpeed = getSteeringCorrection(heading, P_TURN_GAIN);
//
//            // Clip the speed to the maximum permitted value.
//            turnSpeed = Range.clip(turnSpeed, -maxTurnSpeed, maxTurnSpeed);
//
//            // Pivot in place by applying the turning correction
//            moveRobot(0, turnSpeed);
//
//            // Display drive status for the driver.
//            sendTelemetry(false);
//        }
//
//        // Stop all motion;
//        moveRobot(0, 0);
//    }
//
//    public double getSteeringCorrection(double desiredHeading, double proportionalGain) {
//
//        targetHeading = desiredHeading;  // Save for telemetry
//
//        // Determine the heading current error
//        headingError = targetHeading - getHeading();
//
//        // Normalize the error to be within +/- 180 degrees
//        while (headingError > 180)  headingError -= 360;
//        while (headingError <= -180) headingError += 360;
//
//        // Multiply the error by the gain to determine the required steering correction/  Limit the result to +/- 1.0
//        return Range.clip(headingError * proportionalGain, -1, 1);
//    }
//
//
//    public void moveRobot(double drive, double turn) {
//        driveSpeed = drive;     // save this value as a class member so it can be used by telemetry.
//        turnSpeed  = turn;      // save this value as a class member so it can be used by telemetry.
//
//        leftSpeed  = drive - turn;
//        rightSpeed = drive + turn;
//
//        // Scale speeds down if either one exceeds +/- 1.0;
//        double max = Math.max(Math.abs(leftSpeed), Math.abs(rightSpeed));
//        if (max > 1.0)
//        {
//            leftSpeed /= max;
//            rightSpeed /= max;
//        }
//
//        leftDrive.setPower(leftSpeed);
//        rightDrive.setPower(rightSpeed);
//        backRightDrive.setPower(rightSpeed);
//        backLeftDrive.setPower(leftSpeed);
//    }
//
//    private void sendTelemetry(boolean straight) {
//
//        if (straight) {
//            telemetry.addData("Motion", "Drive Straight");
//            telemetry.addData("Target Pos L:R",  "%7d:%7d",      leftTarget,  rightTarget);
//            telemetry.addData("Actual Pos L:R",  "%7d:%7d",      leftDrive.getCurrentPosition(),
//                    rightDrive.getCurrentPosition());
//        } else {
//            telemetry.addData("Motion", "Turning");
//        }
//
//        telemetry.addData("Heading- Target : Current", "%5.2f : %5.0f", targetHeading, getHeading());
//        telemetry.addData("Error  : Steer Pwr",  "%5.1f : %5.1f", headingError, turnSpeed);
//        telemetry.addData("Wheel Speeds L : R", "%5.2f : %5.2f", leftSpeed, rightSpeed);
//        telemetry.update();
//    }
//
//
//    public double getHeading() {
//        YawPitchRollAngles orientation = imu.getRobotYawPitchRollAngles();
//        return orientation.getYaw(AngleUnit.DEGREES);
//    }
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
//    private int telemetryTfod() {
//
//        double x = 0.0;
//        double y = 0.0;
//
//        List<Recognition> currentRecognitions = tfod.getRecognitions();
//        // telemetry.addData("# Objects Detected", currentRecognitions.size());
//
//        // Step through the list of recognitions and display info for each one.
//        for (Recognition recognition : currentRecognitions) {
//            x = (recognition.getLeft() + recognition.getRight()) / 2 ;
//            y = (recognition.getTop()  + recognition.getBottom()) / 2 ;
//
//            // telemetry.addData(""," ");
//            // telemetry.addData("Image", "%s (%.0f %% Conf.)", recognition.getLabel(), recognition.getConfidence() * 100);
//            // telemetry.addData("- Position", "%.0f / %.0f", x, y);
//            // telemetry.addData("- Size", "%.0f x %.0f", recognition.getWidth(), recognition.getHeight());
//        }
//
//        if (x > 70 && x < 470){
//            // telemetry.addData(">", "middle line");
//            return 1;
//        } else if (x > 500){
//            // telemetry.addData(">", "right line");
//            return 2;
//        } else if (x < 60){
//            // telemetry.addData(">", "left line");
//            return 0;
//        }
//        return 1;
//    }
//
//}
