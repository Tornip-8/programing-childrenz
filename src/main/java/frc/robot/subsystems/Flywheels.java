package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Flywheels extends SubsystemBase {
    final VelocityVoltage v_request = new VelocityVoltage(0).withSlot(0);
    private final TalonFX rightFlywheelMotor = new TalonFX(Constants.CanIDs.rightFlywheelMotorID);
    private final TalonFX leftFlywheelMotor = new TalonFX(Constants.CanIDs.leftFlywheelMotorID);
    public Flywheels(){
        var configs = new TalonFXConfiguration();
        configs.Slot0.kP = 12;
        configs.Slot0.kI = 0;
        configs.Slot0.kD = 0;
        
        //inverts the flywheels so they spin in the same direction
        configs.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
        leftFlywheelMotor.getConfigurator().apply(configs);
        configs.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
        rightFlywheelMotor.getConfigurator().apply(configs);
    }   
    public double get_VelocityL(){
        return leftFlywheelMotor.getVelocity().getValueAsDouble();
    }
    public double get_VelocityR(){
        return rightFlywheelMotor.getVelocity().getValueAsDouble();
    }
    public void set_Velocity(double vel){
        leftFlywheelMotor.setControl(v_request.withVelocity(vel/60.0));
        rightFlywheelMotor.setControl(v_request.withVelocity(vel/60.0));
    }
   
    
    public void stop_fly(){
        rightFlywheelMotor.setVoltage(0);
        leftFlywheelMotor.setVoltage(0);
    }
}