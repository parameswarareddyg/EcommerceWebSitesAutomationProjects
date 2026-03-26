package com.gunnampalli.exceptions;

@SuppressWarnings("serial")
public final class FileNotFoundException extends FrameWorkExceptions{
	public FileNotFoundException()
	{
		
	}
	
	public FileNotFoundException(String message)
	{
		super(message);
	}
	
	public FileNotFoundException(String message,Throwable cause)
	{
		super(message,cause);
	}
}
