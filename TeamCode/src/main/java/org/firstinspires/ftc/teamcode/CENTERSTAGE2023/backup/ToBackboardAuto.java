//ToBackboardAuto
package org.firstinspires.ftc.teamcode.CENTERSTAGE2023.backup;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.hardware.camera.BuiltinCameraDirection;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.List;

@Autonomous

public class ToBackboardAuto extends LinearOpMode{

    private static final boolean USE_WEBCAM = true;  // true for webcam, false for phone camerate AprilTagProcessor aprilTag;
    private VisionPortal visionPortal;
    private AprilTagProcessor aprilTag;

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
    Servo shortClaw;
    double position = 1;
    int count = 0;
    // double  position = (MAX_POS - MIN_POS) / 2; // Start at halfway position
    //if the claw can go up
    boolean canGoUp;

    boolean middleLine = true;
    boolean rightLine = false;
    boolean leftLine = false;

    @Override
    public void runOpMode() {

        // Wait for the DS start button to be touched.
        initAprilTag();

        telemetry.addData("DS preview on/off", "3 dots, Camera Stream");
        telemetry.addData(">", "Touch Play to start OpMode");
        telemetry.update();
        waitForStart();

        if (opModeIsActive()) {

            frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
            backRight = hardwareMap.get(DcMotor.class, "backRight");
            frontRight = hardwareMap.get(DcMotor.class, "frontRight");
            backLeft = hardwareMap.get(DcMotor.class, "backLeft");

            arm = hardwareMap.get(DcMotor.class, "arm");

            longClaw = hardwareMap.get(Servo.class, "longClaw");
            shortClaw = hardwareMap.get(Servo.class, "shortClaw");

            longClaw.setPosition(0.5);
            shortClaw.setPosition(0);

            frontLeft.setDirection(DcMotor.Direction.REVERSE);
            backRight.setDirection(DcMotor.Direction.FORWARD);
            frontRight.setDirection(DcMotor.Direction.FORWARD);
            backLeft.setDirection(DcMotor.Direction.REVERSE);

            // Put run blocks here.
            longClaw.setPosition(1);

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

            longClaw.setPosition(0.5);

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

            sleep(1000);

            backLeft.setPower(0);
            backRight.setPower(0);
            frontRight.setPower(0);
            frontLeft.setPower(0);




            while(opModeIsActive()){
                telemetryAprilTag();
                detectTag();
                // Push telemetry to the Driver Station.
                telemetry.update();

                // // Save CPU resources; can resume streaming when needed.
                // if (gamepad1.dpad_down) {
                //     visionPortal.stopStreaming();
                // } else if (gamepad1.dpad_up) {
                //     visionPortal.resumeStreaming();
                // }

                // Share the CPU.
                sleep(20);
            }
        }

        // Save more CPU resources when camera is no longer needed.
        visionPortal.close();

    }   // end method runOpMode()

    /**
     * Initialize the AprilTag processor.
     */
    private void initAprilTag() {

        // Create the AprilTag processor.
        aprilTag = new AprilTagProcessor.Builder()

                // The following default settings are available to un-comment and edit as needed.
                //.setDrawAxes(false)
                //.setDrawCubeProjection(false)
                //.setDrawTagOutline(true)
                //.setTagFamily(AprilTagProcessor.TagFamily.TAG_36h11)
                //.setTagLibrary(AprilTagGameDatabase.getCenterStageTagLibrary())
                //.setOutputUnits(DistanceUnit.INCH, AngleUnit.DEGREES)

                // == CAMERA CALIBRATION ==
                // If you do not manually specify calibration parameters, the SDK will attempt
                // to load a predefined calibration for your camera.
                //.setLensIntrinsics(578.272, 578.272, 402.145, 221.506)
                // ... these parameters are fx, fy, cx, cy.
                .setLensIntrinsics(664.394, 664.394, 306.229, 235.071)

                .build();

        // Adjust Image Decimation to trade-off detection-range for detection-rate.
        // eg: Some typical detection data using a Logitech C920 WebCam
        // Decimation = 1 ..  Detect 2" Tag from 10 feet away at 10 Frames per second
        // Decimation = 2 ..  Detect 2" Tag from 6  feet away at 22 Frames per second
        // Decimation = 3 ..  Detect 2" Tag from 4  feet away at 30 Frames Per Second (default)
        // Decimation = 3 ..  Detect 5" Tag from 10 feet away at 30 Frames Per Second (default)
        // Note: Decimation can be changed on-the-fly to adapt during a match.
        //aprilTag.setDecimation(3);

        // Create the vision portal by using a builder.
        VisionPortal.Builder builder = new VisionPortal.Builder();

        // Set the camera (webcam vs. built-in RC phone camera).
        if (USE_WEBCAM) {
            builder.setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"));
        } else {
            builder.setCamera(BuiltinCameraDirection.BACK);
        }

        // Choose a camera resolution. Not all cameras support all resolutions.
        //builder.setCameraResolution(new Size(640, 480));

        // Enable the RC preview (LiveView).  Set "false" to omit camera monitoring.
        //builder.enableLiveView(true);

        // Set the stream format; MJPEG uses less bandwidth than default YUY2.
        //builder.setStreamFormat(VisionPortal.StreamFormat.YUY2);

        // Choose whether or not LiveView stops if no processors are enabled.
        // If set "true", monitor shows solid orange screen if no processors enabled.
        // If set "false", monitor shows camera view without annotations.
        //builder.setAutoStopLiveView(false);

        // Set and enable the processor.
        builder.addProcessor(aprilTag);

        // Build the Vision Portal, using the above settings.
        visionPortal = builder.build();

        // Disable or re-enable the aprilTag processor at any time.
        //visionPortal.setProcessorEnabled(aprilTag, true);

    }   // end method initAprilTag()


    /**
     * Add telemetry about AprilTag detections.
     */
    private void telemetryAprilTag() {

        List<AprilTagDetection> currentDetections = aprilTag.getDetections();
        telemetry.addData("# AprilTags Detected", currentDetections.size());

        // Step through the list of detections and display info for each one.
        for (AprilTagDetection detection : currentDetections) {
            if (detection.metadata != null) {
                telemetry.addLine(String.format("\n==== (ID %d) %s", detection.id, detection.metadata.name));
                telemetry.addLine(String.format("XYZ %6.1f %6.1f %6.1f  (inch)", detection.ftcPose.x, detection.ftcPose.y, detection.ftcPose.z));
                telemetry.addLine(String.format("PRY %6.1f %6.1f %6.1f  (deg)", detection.ftcPose.pitch, detection.ftcPose.roll, detection.ftcPose.yaw));
                telemetry.addLine(String.format("RBE %6.1f %6.1f %6.1f  (inch, deg, deg)", detection.ftcPose.range, detection.ftcPose.bearing, detection.ftcPose.elevation));
            } else {
                telemetry.addLine(String.format("\n==== (ID %d) Unknown", detection.id));
                telemetry.addLine(String.format("Center %6.0f %6.0f   (pixels)", detection.center.x, detection.center.y));
            }
        }   // end for() loop

        // Add "key" information to telemetry
        telemetry.addLine("\nkey:\nXYZ = X (Right), Y (Forward), Z (Up) dist.");
        telemetry.addLine("PRY = Pitch, Roll & Yaw (XYZ Rotation)");
        telemetry.addLine("RBE = Range, Bearing & Elevation");

    }   // end method telemetryAprilTag()

    public void detectTag(){
        List<AprilTagDetection> currentDetections = aprilTag.getDetections();
        telemetry.addData("# AprilTags Detected", currentDetections.size());
        // boolean double_check;
        //create array with 3 values to represent 3 april tags
        boolean[] tags = {false, false, false};
        double power = 0.0;

        // Step through the list of detections and display info for each one.
        for (AprilTagDetection detection : currentDetections) {
            //if the cam detects april tag id, set array index to true
            if(detection.id == 1 || detection.id == 4){
                tags[0] = true;
            }
            if(detection.id == 2 || detection.id == 5){
                tags[1] = true;
            }
            if(detection.id == 3 || detection.id == 6){
                tags[2] = true;
            }
        }

        // //if camhttp://192.168.43.1:8080/java/editor.html?/src/org/firstinspires/ftc/teamcode/REF_FBRLAuto.java sees nothing, move forward
        // if(tags[0] == false && tags[1] == false && tags[2] == false){
        //     frontLeft.setDirection(DcMotor.Direction.REVERSE);
        //     backRight.setDirection(DcMotor.Direction.FORWARD);
        //     frontRight.setDirection(DcMotor.Direction.FORWARD);
        //     backLeft.setDirection(DcMotor.Direction.REVERSE);

        //     power = 0.5;
        // }

        // while(tags[2])
        // if(middleLine){
        //if cam sees the leftmost tag, move right
        if(tags[0] == true && tags[1] == false && tags[2] == false){
            frontLeft.setDirection(DcMotor.Direction.FORWARD);
            backRight.setDirection(DcMotor.Direction.REVERSE);
            frontRight.setDirection(DcMotor.Direction.FORWARD);
            backLeft.setDirection(DcMotor.Direction.REVERSE);

            power = -0.5;
        }

        //if cam sees the rightmost tag, move left
        if(tags[2] == true && tags[0] == false && tags[1] == false){
            frontLeft.setDirection(DcMotor.Direction.FORWARD);
            backRight.setDirection(DcMotor.Direction.REVERSE);
            frontRight.setDirection(DcMotor.Direction.FORWARD);
            backLeft.setDirection(DcMotor.Direction.REVERSE);

            power = 0.5;
        }

        //if the cam sees the middle tag...
        if(tags[1] == true){
            //if cam sees all 3, move forward
            if(tags[0] == true && tags[2] == true){
                frontLeft.setDirection(DcMotor.Direction.REVERSE);
                backRight.setDirection(DcMotor.Direction.FORWARD);
                frontRight.setDirection(DcMotor.Direction.FORWARD);
                backLeft.setDirection(DcMotor.Direction.REVERSE);

                power = 0.5;
            }else if (tags[0] == true && tags[2] == false){
                //if cam sees left and middle, move right
                frontLeft.setDirection(DcMotor.Direction.FORWARD);
                backRight.setDirection(DcMotor.Direction.REVERSE);
                frontRight.setDirection(DcMotor.Direction.FORWARD);
                backLeft.setDirection(DcMotor.Direction.REVERSE);

                power = -0.25;
            }else if (tags[2] == true && tags[0] == false){
                //if cam sees right and middle, move left
                frontLeft.setDirection(DcMotor.Direction.FORWARD);
                backRight.setDirection(DcMotor.Direction.REVERSE);
                frontRight.setDirection(DcMotor.Direction.FORWARD);
                backLeft.setDirection(DcMotor.Direction.REVERSE);

                power = 0.25;
            }

        }

        if(tags[1] == true && tags [0] == false && tags[2] == false){
            //if cam sees only middle, then it stops
            // frontLeft.setDirection(DcMotor.Direction.REVERSE);
            // backRight.setDirection(DcMotor.Direction.FORWARD);
            // frontRight.setDirection(DcMotor.Direction.FORWARD);
            // backLeft.setDirection(DcMotor.Direction.REVERSE);

            // backLeft.setPower(0.25);
            // backRight.setPower(0.25);
            // frontRight.setPower(0.25);
            // frontLeft.setPower(0.25);
            if(count != -1){
                count += 1;
            }
            telemetry.addData("Count is: ", count);
            if(count > 30){

                // frontLeft.setDirection(DcMotor.Direction.REVERSE);
                // backRight.setDirection(DcMotor.Direction.FORWARD);
                // frontRight.setDirection(DcMotor.Direction.FORWARD);
                // backLeft.setDirection(DcMotor.Direction.REVERSE);

                // backLeft.setPower(0.25);
                // backRight.setPower(0.25);
                // frontRight.setPower(0.25);
                // frontLeft.setPower(0.25);
                // sleep(1000);

                frontLeft.setDirection(DcMotor.Direction.REVERSE);
                backRight.setDirection(DcMotor.Direction.FORWARD);
                frontRight.setDirection(DcMotor.Direction.FORWARD);
                backLeft.setDirection(DcMotor.Direction.REVERSE);

                backLeft.setPower(0.5);
                backRight.setPower(0.5);
                frontRight.setPower(0.5);
                frontLeft.setPower(0.5);

                sleep(150);

                power = 0;

                backLeft.setPower(0);
                backRight.setPower(0);
                frontRight.setPower(0);
                frontLeft.setPower(0);

                arm.setPower(0.5);
                sleep(1800);

                longClaw.setPosition(0.5);
                shortClaw.setPosition(0.75);
                count = -1;

                arm.setPower(0);
                sleep(600);

                arm.setPower(-0.50);
                sleep(400);

                arm.setPower(0);


            }
        }
        backLeft.setPower(power);
        backRight.setPower(power);
        frontRight.setPower(power);
        frontLeft.setPower(power);
        sleep(10);

        // if(tags[0] == true && tags[1] == true && tags[2] == true){
        //     frontLeft.setDirection(DcMotor.Direction.REVERSE);
        //     backRight.setDirection(DcMotor.Direction.FORWARD);
        //     frontRight.setDirection(DcMotor.Direction.REVERSE);
        //     backLeft.setDirection(DcMotor.Direction.FORWARD);

        //       backLeft.setPower(0.5);
        //       backRight.setPower(0.5);
        //       frontRight.setPower(0.5);
        //       frontLeft.setPower(0.5);

        // }
    }

    // if(rightLine){
    //     //if cam sees the leftmost tag, move right
    //     if(tags[0] == true && tags[1] == false && tags[2] == false){
    //         frontLeft.setDirection(DcMotor.Direction.FORWARD);
    //         backRight.setDirection(DcMotor.Direction.REVERSE);
    //         frontRight.setDirection(DcMotor.Direction.FORWARD);
    //         backLeft.setDirection(DcMotor.Direction.REVERSE);

    //         power = -0.5;
    //     }

    //     //if cam sees the middle tag, move right
    //     if(tags[2] == false && tags[0] == false && tags[1] == true){
    //         frontLeft.setDirection(DcMotor.Direction.FORWARD);
    //         backRight.setDirection(DcMotor.Direction.REVERSE);
    //         frontRight.setDirection(DcMotor.Direction.FORWARD);
    //         backLeft.setDirection(DcMotor.Direction.REVERSE);

    //         power = -0.5;
    //     }

    //     //if cam sees the left and middle tags, move right
    //     if(tags[2] == false && tags[0] == true && tags[1] == true){
    //         frontLeft.setDirection(DcMotor.Direction.FORWARD);
    //         backRight.setDirection(DcMotor.Direction.REVERSE);
    //         frontRight.setDirection(DcMotor.Direction.FORWARD);
    //         backLeft.setDirection(DcMotor.Direction.REVERSE);

    //         power = -0.5;
    //     }

    //     //if the cam sees the middle tag...
    //     if(tags[2] == true){
    //         //if cam sees all 3, move forward
    //         if(tags[0] == true && tags[2] == true){
    //             frontLeft.setDirection(DcMotor.Direction.REVERSE);
    //             backRight.setDirection(DcMotor.Direction.FORWARD);
    //             frontRight.setDirection(DcMotor.Direction.FORWARD);
    //             backLeft.setDirection(DcMotor.Direction.REVERSE);

    //             power = 0.5;
    //         }else if (tags[1] == true){
    //             //if cam sees middle, move right
    //             frontLeft.setDirection(DcMotor.Direction.FORWARD);
    //             backRight.setDirection(DcMotor.Direction.REVERSE);
    //             frontRight.setDirection(DcMotor.Direction.FORWARD);
    //             backLeft.setDirection(DcMotor.Direction.REVERSE);

    //             power = -0.25;
    //         }

    //     }

    //     if(tags[1] == false && tags [0] == false && tags[2] == true){
    //             //if cam sees only middle, then it stops
    //             // frontLeft.setDirection(DcMotor.Direction.REVERSE);
    //             // backRight.setDirection(DcMotor.Direction.FORWARD);
    //             // frontRight.setDirection(DcMotor.Direction.FORWARD);
    //             // backLeft.setDirection(DcMotor.Direction.REVERSE);

    //             // backLeft.setPower(0.25);
    //             // backRight.setPower(0.25);
    //             // frontRight.setPower(0.25);
    //             // frontLeft.setPower(0.25);
    //             if(count != -1){
    //                 count += 1;
    //             }
    //             telemetry.addData("Count is: ", count);
    //             if(count > 30){

    //                 // frontLeft.setDirection(DcMotor.Direction.REVERSE);
    //                 // backRight.setDirection(DcMotor.Direction.FORWARD);
    //                 // frontRight.setDirection(DcMotor.Direction.FORWARD);
    //                 // backLeft.setDirection(DcMotor.Direction.REVERSE);

    //                 // backLeft.setPower(0.25);
    //                 // backRight.setPower(0.25);
    //                 // frontRight.setPower(0.25);
    //                 // frontLeft.setPower(0.25);
    //                 // sleep(1000);

    //                 frontLeft.setDirection(DcMotor.Direction.REVERSE);
    //                 backRight.setDirection(DcMotor.Direction.FORWARD);
    //                 frontRight.setDirection(DcMotor.Direction.FORWARD);
    //                 backLeft.setDirection(DcMotor.Direction.REVERSE);

    //                 backLeft.setPower(0.5);
    //                 backRight.setPower(0.5);
    //                 frontRight.setPower(0.5);
    //                 frontLeft.setPower(0.5);

    //                 sleep(150);

    //                 power = 0;

    //                 backLeft.setPower(0);
    //                 backRight.setPower(0);
    //                 frontRight.setPower(0);
    //                 frontLeft.setPower(0);

    //                 arm.setPower(0.5);
    //                 sleep(1800);

    //                 longClaw.setPosition(1);
    //                 shortClaw.setPosition(0.75);
    //                 count = -1;

    //                 arm.setPower(0);
    //                 sleep(600);

    //                 arm.setPower(-0.50);
    //                 sleep(400);

    //                 arm.setPower(0);


    //             }
    //         }
    // backLeft.setPower(power);
    // backRight.setPower(power);
    // frontRight.setPower(power);
    // frontLeft.setPower(power);
    // sleep(10);

    //     // if(tags[0] == true && tags[1] == true && tags[2] == true){
    //     //     frontLeft.setDirection(DcMotor.Direction.REVERSE);
    //     //     backRight.setDirection(DcMotor.Direction.FORWARD);
    //     //     frontRight.setDirection(DcMotor.Direction.REVERSE);
    //     //     backLeft.setDirection(DcMotor.Direction.FORWARD);

    //     //       backLeft.setPower(0.5);
    //     //       backRight.setPower(0.5);
    //     //       frontRight.setPower(0.5);
    //     //       frontLeft.setPower(0.5);

    //     // }
    // }

    // if(leftLine){
    //     //if cam sees the rightmost tag, move left
    //     if(tags[0] == false && tags[1] == false && tags[2] == true){
    //         frontLeft.setDirection(DcMotor.Direction.FORWARD);
    //         backRight.setDirection(DcMotor.Direction.REVERSE);
    //         frontRight.setDirection(DcMotor.Direction.FORWARD);
    //         backLeft.setDirection(DcMotor.Direction.REVERSE);

    //         power = 0.5;
    //     }

    //     //if cam sees the middle tag, move left
    //     if(tags[2] == false && tags[0] == false && tags[1] == true){
    //         frontLeft.setDirection(DcMotor.Direction.FORWARD);
    //         backRight.setDirection(DcMotor.Direction.REVERSE);
    //         frontRight.setDirection(DcMotor.Direction.FORWARD);
    //         backLeft.setDirection(DcMotor.Direction.REVERSE);

    //         power = 0.5;
    //     }

    //     //if cam sees the right and middle tags, move left
    //     if(tags[2] == true && tags[0] == false && tags[1] == true){
    //         frontLeft.setDirection(DcMotor.Direction.FORWARD);
    //         backRight.setDirection(DcMotor.Direction.REVERSE);
    //         frontRight.setDirection(DcMotor.Direction.FORWARD);
    //         backLeft.setDirection(DcMotor.Direction.REVERSE);

    //         power = 0.5;
    //     }

    //     //if the cam sees the middle tag...
    //     if(tags[0] == true){
    //         //if cam sees all 3, move forward
    //         if(tags[0] == true && tags[2] == true){
    //             frontLeft.setDirection(DcMotor.Direction.REVERSE);
    //             backRight.setDirection(DcMotor.Direction.FORWARD);
    //             frontRight.setDirection(DcMotor.Direction.FORWARD);
    //             backLeft.setDirection(DcMotor.Direction.REVERSE);

    //             power = 0.5;
    //         }else if (tags[1] == true){
    //             //if cam sees middle, move left
    //             frontLeft.setDirection(DcMotor.Direction.FORWARD);
    //             backRight.setDirection(DcMotor.Direction.REVERSE);
    //             frontRight.setDirection(DcMotor.Direction.FORWARD);
    //             backLeft.setDirection(DcMotor.Direction.REVERSE);

    //             power = 0.25;
    //         }

    //     }

    //     if(tags[1] == false && tags [0] == true && tags[2] == false){
    //             //if cam sees only middle, then it stops
    //             // frontLeft.setDirection(DcMotor.Direction.REVERSE);
    //             // backRight.setDirection(DcMotor.Direction.FORWARD);
    //             // frontRight.setDirection(DcMotor.Direction.FORWARD);
    //             // backLeft.setDirection(DcMotor.Direction.REVERSE);

    //             // backLeft.setPower(0.25);
    //             // backRight.setPower(0.25);
    //             // frontRight.setPower(0.25);
    //             // frontLeft.setPower(0.25);
    //             if(count != -1){
    //                 count += 1;
    //             }
    //             telemetry.addData("Count is: ", count);
    //             if(count > 30){

    //                 // frontLeft.setDirection(DcMotor.Direction.REVERSE);
    //                 // backRight.setDirection(DcMotor.Direction.FORWARD);
    //                 // frontRight.setDirection(DcMotor.Direction.FORWARD);
    //                 // backLeft.setDirection(DcMotor.Direction.REVERSE);

    //                 // backLeft.setPower(0.25);
    //                 // backRight.setPower(0.25);
    //                 // frontRight.setPower(0.25);
    //                 // frontLeft.setPower(0.25);
    //                 // sleep(1000);

    //                 frontLeft.setDirection(DcMotor.Direction.REVERSE);
    //                 backRight.setDirection(DcMotor.Direction.FORWARD);
    //                 frontRight.setDirection(DcMotor.Direction.FORWARD);
    //                 backLeft.setDirection(DcMotor.Direction.REVERSE);

    //                 backLeft.setPower(0.5);
    //                 backRight.setPower(0.5);
    //                 frontRight.setPower(0.5);
    //                 frontLeft.setPower(0.5);

    //                 sleep(150);

    //                 power = 0;

    //                 backLeft.setPower(0);
    //                 backRight.setPower(0);
    //                 frontRight.setPower(0);
    //                 frontLeft.setPower(0);

    //                 arm.setPower(0.5);
    //                 sleep(1800);

    //                 longClaw.setPosition(1);
    //                 shortClaw.setPosition(0.75);
    //                 count = -1;

    //                 arm.setPower(0);
    //                 sleep(600);

    //                 arm.setPower(-0.50);
    //                 sleep(400);

    //                 arm.setPower(0);


    //             }
    //         }
    // backLeft.setPower(power);
    // backRight.setPower(power);
    // frontRight.setPower(power);
    // frontLeft.setPower(power);
    // sleep(10);

    //     // if(tags[0] == true && tags[1] == true && tags[2] == true){
    //     //     frontLeft.setDirection(DcMotor.Direction.REVERSE);
    //     //     backRight.setDirection(DcMotor.Direction.FORWARD);
    //     //     frontRight.setDirection(DcMotor.Direction.REVERSE);
    //     //     backLeft.setDirection(DcMotor.Direction.FORWARD);

    //     //       backLeft.setPower(0.5);
    //     //       backRight.setPower(0.5);
    //     //       frontRight.setPower(0.5);
    //     //       frontLeft.setPower(0.5);

    //     // }
    // }

}
    
    
    
    