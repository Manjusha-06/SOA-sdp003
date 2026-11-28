package com.klef.soa.sdp.exception;


//this is used for unauthorized access 401 status code
public class UnauthorizedException extends RuntimeException
{
private static final long serialVersionUID = 1L;

public UnauthorizedException(String message)
{
super(message);
}

}