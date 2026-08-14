package com.taobao.update.adapter.impl;

import android.os.AsyncTask;
import com.taobao.update.adapter.ThreadExecutor;

/* JADX INFO: loaded from: classes7.dex */
public class ThreadExecutorImpl implements ThreadExecutor {
    @Override // com.taobao.update.adapter.ThreadExecutor
    public void execute(final Runnable runnable) {
        new AsyncTask<Void, Void, Void>() { // from class: com.taobao.update.adapter.impl.ThreadExecutorImpl.1
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                runnable.run();
                return null;
            }
        }.execute(new Void[0]);
    }
}
