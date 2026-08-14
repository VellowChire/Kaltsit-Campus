package com.ali.user.mobile.security;

import android.os.AsyncTask;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.rpc.login.model.WUAData;

/* JADX INFO: loaded from: classes.dex */
public class WUATask extends AsyncTask<Object, Void, WUAData> {
    private DataCallback<WUAData> dataCallback;

    public WUATask(DataCallback<WUAData> dataCallback) {
        this.dataCallback = dataCallback;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.AsyncTask
    public WUAData doInBackground(Object... objArr) {
        TLogAdapter.m1844e(SSOSecurityService.TAG, "inWUATask");
        return SecurityGuardManagerWraper.getWUA();
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(WUAData wUAData) {
        DataCallback<WUAData> dataCallback = this.dataCallback;
        if (dataCallback != null) {
            dataCallback.result(wUAData);
        }
    }
}
