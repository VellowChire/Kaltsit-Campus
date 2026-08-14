package com.baidu.oauth.sdkbqt.auth;

import android.os.AsyncTask;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.b */
/* JADX INFO: loaded from: classes2.dex */
public class AsyncTaskC5842b extends AsyncTask<String, Void, Long> {

    /* JADX INFO: renamed from: a */
    public a f21951a;

    /* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo18767a(long j);
    }

    public AsyncTaskC5842b(a aVar) {
        this.f21951a = aVar;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long doInBackground(String... strArr) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(strArr[0]).openConnection();
            uRLConnectionOpenConnection.setConnectTimeout(3000);
            uRLConnectionOpenConnection.connect();
            return Long.valueOf(uRLConnectionOpenConnection.getDate() / 1000);
        } catch (Exception e) {
            C5832d.m18730a(e);
            return 0L;
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Long l) {
        a aVar = this.f21951a;
        if (aVar != null) {
            aVar.mo18767a(l.longValue());
        }
    }
}
