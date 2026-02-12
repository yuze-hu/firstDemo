package org.example.firstdemo.common.exception;

import org.example.firstdemo.common.api.IErrorCode;

/**
 * 自定义API异常
 */
public class ApiException extends RuntimeException {

    private IErrorCode errorCode;

    public ApiException(IErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    public ApiException(String msg) {
        super(msg);
    }

    public ApiException(Throwable cause) {
        super(cause);
    }

    public ApiException(String msg, Throwable cause) {
        super(msg, cause);
    }

    public IErrorCode getErrorCode() {
        return errorCode;
    }

}
