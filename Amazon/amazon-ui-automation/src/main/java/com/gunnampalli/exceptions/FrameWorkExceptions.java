package com.gunnampalli.exceptions;

@SuppressWarnings("serial")
public class FrameWorkExceptions extends RuntimeException {

	public FrameWorkExceptions()
	{
		
	}
	
	public FrameWorkExceptions(String message)
	{
		super(message);
	}
	
	public FrameWorkExceptions(String message,Throwable cause)
	{
		super(message,cause);
	}
}
