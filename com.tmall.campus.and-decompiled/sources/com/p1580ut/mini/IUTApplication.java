package com.p1580ut.mini;

import com.p1580ut.mini.core.sign.IUTRequestAuthentication;
import com.p1580ut.mini.crashhandler.IUTCrashCaughtListner;

/* JADX INFO: loaded from: classes8.dex */
public interface IUTApplication {
    String getUTAppVersion();

    String getUTChannel();

    IUTCrashCaughtListner getUTCrashCraughtListener();

    IUTRequestAuthentication getUTRequestAuthInstance();

    boolean isAliyunOsSystem();

    boolean isUTCrashHandlerDisable();

    boolean isUTLogEnable();
}
