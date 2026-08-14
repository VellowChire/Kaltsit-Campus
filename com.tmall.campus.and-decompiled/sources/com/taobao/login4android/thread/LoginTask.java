package com.taobao.login4android.thread;

import com.taobao.login4android.constants.LoginStatus;
import com.taobao.login4android.log.LoginTLogAdapter;

/* JADX INFO: loaded from: classes6.dex */
public abstract class LoginTask implements Runnable {
    public static final String TAG = "logni.LoginTask";

    public abstract void excuteTask();

    @Override // java.lang.Runnable
    public void run() {
        try {
            excuteTask();
        } catch (Exception e) {
            LoginStatus.resetLoginFlag();
            LoginTLogAdapter.m78557w(TAG, "LoginTask excute failed, reset login status", e);
            e.printStackTrace();
        }
    }
}
