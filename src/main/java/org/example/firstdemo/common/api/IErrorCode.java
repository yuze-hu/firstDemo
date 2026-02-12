package org.example.firstdemo.common.api;

/**
 * API返回码接口
 */
public interface IErrorCode {

    /**
     * 返回码
     */
    Integer getCode();

    /**
     * 返回信息
     */
    String getMessage();

}
