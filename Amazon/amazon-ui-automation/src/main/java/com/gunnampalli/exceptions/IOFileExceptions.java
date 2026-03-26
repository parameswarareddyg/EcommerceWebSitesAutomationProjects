package com.gunnampalli.exceptions;

@SuppressWarnings("serial")
public final class IOFileExceptions extends FrameWorkExceptions{
	
	public  IOFileExceptions() {}
	public  IOFileExceptions(String message) {
		super(message);
	}
	public  IOFileExceptions(String message,Throwable cache) {
		super(message,cache);
	}
}
