package employeeLeaveManagement;

public class InsufficientLeaveException extends Exception
{
	String msg;
	
	InsufficientLeaveException(String msg)
	{
		super(msg);
	}
	
}

//------------------------------------------------------------------------------------------------------------------------------------------------