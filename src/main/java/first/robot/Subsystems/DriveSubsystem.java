package first.robot.Subsystems;

import org.wpilib.command2.SubsystemBase;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VoltageOut;

public class DriveSubsystem extends SubsystemBase {
    private final TalonFX leftFrontMotor  = new TalonFX(0, null);
    private final TalonFX leftBackMotor = new TalonFX(0, null);
    private final TalonFX rightFrontMotor  = new TalonFX(0, null);
    private final TalonFX rightBackMotor = new TalonFX(0, null);

    private final VoltageOut openLoop = new VoltageOut(0.0d).withEnableFOC(false);



public DriveSubsystem(){
    TalonFXConfiguration leftBackConfig = new TalonFXConfiguration();
    leftBackConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    leftBackConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    this.leftBackMotor.getConfigurator().apply(leftBackConfig);

    TalonFXConfiguration leftFrontConfig = new TalonFXConfiguration();
    leftFrontConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    leftFrontConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    this.leftFrontMotor.getConfigurator().apply(leftFrontConfig);

    TalonFXConfiguration rightBackConfig = new TalonFXConfiguration();
    rightBackConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    rightBackConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    this.rightBackMotor.getConfigurator().apply(rightBackConfig);

    TalonFXConfiguration rightFrontConfig = new TalonFXConfiguration();
    rightFrontConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    rightFrontConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    this.rightFrontMotor.getConfigurator().apply(rightFrontConfig);
}

public void setLeftSide(double speed){
    leftBackMotor.setControl(openLoop.withOutput(speed));
    leftFrontMotor.setControl(openLoop.withOutput(speed));
}

public void setRightSide(double speed){
    rightBackMotor.setControl(openLoop.withOutput(speed));
    rightFrontMotor.setControl(openLoop.withOutput(speed));
}

public void drive(double leftSpeed, double rightSpeed){
    setRightSide(rightSpeed);
    setLeftSide(leftSpeed);
}

}