package first.robot.Commands;

import java.util.function.DoubleSupplier;

import org.wpilib.command2.Command;

import first.robot.Subsystems.DriveSubsystem;
    

public class DriveCommand extends Command{
    private DriveSubsystem drive = new DriveSubsystem();

    private DoubleSupplier leftSupplier;
    private DoubleSupplier rightSupplier;




    public DriveCommand(DriveSubsystem drive, DoubleSupplier leftSupplier, DoubleSupplier rightSupplier){
        this.drive = drive;
        this.leftSupplier = leftSupplier;
        this.rightSupplier = rightSupplier;

        addRequirements(drive);
    }


    @Override
    public void execute(){
        drive.drive(leftSupplier.getAsDouble(), rightSupplier.getAsDouble());
    }





}


