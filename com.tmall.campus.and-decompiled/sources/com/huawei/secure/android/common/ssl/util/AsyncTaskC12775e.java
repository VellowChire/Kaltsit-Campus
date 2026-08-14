package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.os.AsyncTask;
import java.io.InputStream;

/* JADX INFO: renamed from: com.huawei.secure.android.common.ssl.util.e */
/* JADX INFO: loaded from: classes5.dex */
public class AsyncTaskC12775e extends AsyncTask<Context, Integer, Boolean> {

    /* JADX INFO: renamed from: a */
    private static final String f53913a = "e";

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean doInBackground(Context... contextArr) {
        InputStream bksFromTss;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            bksFromTss = BksUtil.getBksFromTss(contextArr[0]);
        } catch (Exception e) {
            C12777g.m57539b(f53913a, "doInBackground: exception : " + e.getMessage());
            bksFromTss = null;
        }
        C12777g.m57537a(f53913a, "doInBackground: get bks from hms tss cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        if (bksFromTss == null) {
            return Boolean.FALSE;
        }
        AbstractC12776f.m57530a(bksFromTss);
        return Boolean.TRUE;
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        C12777g.m57537a(f53913a, "onPreExecute");
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Boolean bool) {
        if (bool.booleanValue()) {
            C12777g.m57540c(f53913a, "onPostExecute: upate done");
        } else {
            C12777g.m57539b(f53913a, "onPostExecute: upate failed");
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(Integer... numArr) {
        C12777g.m57540c(f53913a, "onProgressUpdate");
    }
}
