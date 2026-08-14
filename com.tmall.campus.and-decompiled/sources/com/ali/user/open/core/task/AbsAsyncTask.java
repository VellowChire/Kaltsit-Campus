package com.ali.user.open.core.task;

import android.os.AsyncTask;
import com.ali.user.open.core.trace.SDKLogger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbsAsyncTask<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    private static final String TAG = "kernel";

    public abstract Result asyncExecute(Params... paramsArr);

    public abstract void doFinally();

    public abstract void doWhenException(Throwable th);

    @Override // android.os.AsyncTask
    public Result doInBackground(Params... paramsArr) {
        try {
            return asyncExecute(paramsArr);
        } catch (Throwable th) {
            try {
                SDKLogger.m1853e("kernel", th.getMessage(), th);
                doWhenException(th);
                doFinally();
                return null;
            } finally {
                doFinally();
            }
        }
    }
}
