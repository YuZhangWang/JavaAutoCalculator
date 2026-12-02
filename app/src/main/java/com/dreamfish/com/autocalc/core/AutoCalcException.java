/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:38
 * @link: https://yuzhang.wang/
 */

package com.dreamfish.com.autocalc.core;

/**
 * AutoCalc 在计算中发生的异常
 */
public class AutoCalcException extends Exception
{
    public AutoCalcException(String message)
    {
        super(message);
    }
}