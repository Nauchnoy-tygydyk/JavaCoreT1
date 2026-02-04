package by.hlebko.task1.array.exception;

public class CustomArrayException extends Exception{

    public CustomArrayException(){
        super();
    }

    public CustomArrayException(String message){
        super(message);
    }

    public CustomArrayException(String message, Throwable cause){
        super(message, cause);
    }

}
