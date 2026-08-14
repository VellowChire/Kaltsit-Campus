package com.ali.user.open.core.task;

import android.app.Activity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TaskWithDialog<Params, Progress, Result> extends AbsAsyncTask<Params, Progress, Result> {
    protected Activity activity;

    @Override // com.ali.user.open.core.task.AbsAsyncTask
    public void doFinally() {
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
    }

    public TaskWithDialog(Activity activity) {
        this.activity = activity;
    }
}
