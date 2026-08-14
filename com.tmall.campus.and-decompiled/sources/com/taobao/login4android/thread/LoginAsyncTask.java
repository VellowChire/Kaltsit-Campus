package com.taobao.login4android.thread;

import android.os.AsyncTask;
import com.taobao.login4android.log.LoginTLogAdapter;

/* JADX INFO: loaded from: classes6.dex */
public abstract class LoginAsyncTask<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    public static final String TAG = "login.LoginAsyncTask";

    public void doFinally() {
    }

    public abstract Result excuteTask(Params... paramsArr) throws Exception;

    @Override // android.os.AsyncTask
    public Result doInBackground(Params... paramsArr) {
        try {
            return excuteTask(paramsArr);
        } catch (Throwable th) {
            try {
                handleException(th);
                doFinally();
                return null;
            } finally {
                doFinally();
            }
        }
    }

    public void handleException(Throwable th) {
        th.printStackTrace();
        LoginTLogAdapter.m78557w(TAG, "LoginAsyncTask excute failed", th);
    }
}
