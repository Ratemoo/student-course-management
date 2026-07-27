package ke.co.tracom.StudentCourseManagement.exception;

public class ResourceNotFoundException extends RuntimeException{
    public  ResourceNotFoundException(String message){
        super(message);
    }
}
