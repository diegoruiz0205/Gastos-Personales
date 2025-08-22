package Control.Gastos.Personales.Exceptions;

import Control.Gastos.Personales.Utils.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

@RestControllerAdvice
public class GlobalExeptionHandler {

    @ExceptionHandler(ResourceNotFoundExceptions.class)
    public ResponseEntity<ApiResponse<String>> managementNotFound(ResourceNotFoundExceptions ex) {
        return new ResponseEntity<>(new ApiResponse<>(false, ex.getMessage(), null), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InternalServerErrorException.class)
    public ResponseEntity<ApiResponse<String>> managementGeneral(InternalServerErrorException ex) {
        return new ResponseEntity<>(new ApiResponse<>(false, "Error interno en el servidor: " + ex.getMessage(), null), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(GenericException.class)
    public ResponseEntity<ApiResponse<String>> handleGenericException(GenericException ex) {
        return new ResponseEntity<>(new ApiResponse<>(false, ex.getMessage(), null), HttpStatus.BAD_REQUEST);
    }

    // Captura rutas inexistentes y convierte en HandleNotFound
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleNoHandlerFound(NoHandlerFoundException ex) {
        HandleNotFound notFound = new HandleNotFound("Ruta no encontrada: " + ex.getRequestURL());
        return handleNotFoundCustom(notFound);
    }

    @ExceptionHandler(HandleNotFound.class)
    public ResponseEntity<ApiResponse<String>> handleNotFoundCustom(HandleNotFound ex) {
        return new ResponseEntity<>(new ApiResponse<>(false, ex.getMessage(), null), HttpStatus.NOT_FOUND);
    }
}
