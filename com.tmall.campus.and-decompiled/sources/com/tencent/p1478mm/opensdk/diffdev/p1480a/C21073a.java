package com.tencent.p1478mm.opensdk.diffdev.p1480a;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import com.tencent.p1478mm.opensdk.diffdev.IDiffDevOAuth;
import com.tencent.p1478mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.p1478mm.opensdk.diffdev.OAuthListener;
import com.tencent.p1478mm.opensdk.utils.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.tencent.mm.opensdk.diffdev.a.a */
/* JADX INFO: loaded from: classes7.dex */
public class C21073a implements IDiffDevOAuth {

    /* JADX INFO: renamed from: c */
    private AsyncTaskC21074b f71360c;

    /* JADX INFO: renamed from: a */
    private Handler f71358a = null;

    /* JADX INFO: renamed from: b */
    private List<OAuthListener> f71359b = new ArrayList();

    /* JADX INFO: renamed from: d */
    private OAuthListener f71361d = new a();

    /* JADX INFO: renamed from: com.tencent.mm.opensdk.diffdev.a.a$a */
    public class a implements OAuthListener {

        /* JADX INFO: renamed from: com.tencent.mm.opensdk.diffdev.a.a$a$a, reason: collision with other inner class name */
        public class RunnableC26283a implements Runnable {
            public RunnableC26283a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(C21073a.this.f71359b);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((OAuthListener) it.next()).onQrcodeScanned();
                }
            }
        }

        public a() {
        }

        @Override // com.tencent.p1478mm.opensdk.diffdev.OAuthListener
        public void onAuthFinish(OAuthErrCode oAuthErrCode, String str) {
            Log.m78638d("MicroMsg.SDK.ListenerWrapper", String.format("onAuthFinish, errCode = %s, authCode = %s", oAuthErrCode.toString(), str));
            C21073a.this.f71360c = null;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(C21073a.this.f71359b);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((OAuthListener) it.next()).onAuthFinish(oAuthErrCode, str);
            }
        }

        @Override // com.tencent.p1478mm.opensdk.diffdev.OAuthListener
        public void onAuthGotQrcode(String str, byte[] bArr) {
            Log.m78638d("MicroMsg.SDK.ListenerWrapper", "onAuthGotQrcode, qrcodeImgPath = " + str);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(C21073a.this.f71359b);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((OAuthListener) it.next()).onAuthGotQrcode(str, bArr);
            }
        }

        @Override // com.tencent.p1478mm.opensdk.diffdev.OAuthListener
        public void onQrcodeScanned() {
            Log.m78638d("MicroMsg.SDK.ListenerWrapper", "onQrcodeScanned");
            if (C21073a.this.f71358a != null) {
                C21073a.this.f71358a.post(new RunnableC26283a());
            }
        }
    }

    @Override // com.tencent.p1478mm.opensdk.diffdev.IDiffDevOAuth
    public void addListener(OAuthListener oAuthListener) {
        if (this.f71359b.contains(oAuthListener)) {
            return;
        }
        this.f71359b.add(oAuthListener);
    }

    @Override // com.tencent.p1478mm.opensdk.diffdev.IDiffDevOAuth
    public boolean auth(String str, String str2, String str3, String str4, String str5, OAuthListener oAuthListener) {
        Log.m78640i("MicroMsg.SDK.DiffDevOAuth", "start auth, appId = " + str);
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            Log.m78638d("MicroMsg.SDK.DiffDevOAuth", String.format("auth fail, invalid argument, appId = %s, scope = %s", str, str2));
            return false;
        }
        if (this.f71358a == null) {
            this.f71358a = new Handler(Looper.getMainLooper());
        }
        if (!this.f71359b.contains(oAuthListener)) {
            this.f71359b.add(oAuthListener);
        }
        if (this.f71360c != null) {
            Log.m78638d("MicroMsg.SDK.DiffDevOAuth", "auth, already running, no need to start auth again");
            return true;
        }
        AsyncTaskC21074b asyncTaskC21074b = new AsyncTaskC21074b(str, str2, str3, str4, str5, this.f71361d);
        this.f71360c = asyncTaskC21074b;
        asyncTaskC21074b.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return true;
    }

    @Override // com.tencent.p1478mm.opensdk.diffdev.IDiffDevOAuth
    public void detach() {
        Log.m78640i("MicroMsg.SDK.DiffDevOAuth", "detach");
        this.f71359b.clear();
        stopAuth();
    }

    @Override // com.tencent.p1478mm.opensdk.diffdev.IDiffDevOAuth
    public void removeAllListeners() {
        this.f71359b.clear();
    }

    @Override // com.tencent.p1478mm.opensdk.diffdev.IDiffDevOAuth
    public void removeListener(OAuthListener oAuthListener) {
        this.f71359b.remove(oAuthListener);
    }

    @Override // com.tencent.p1478mm.opensdk.diffdev.IDiffDevOAuth
    public boolean stopAuth() {
        boolean zM78635a;
        Log.m78640i("MicroMsg.SDK.DiffDevOAuth", "stopAuth");
        try {
            AsyncTaskC21074b asyncTaskC21074b = this.f71360c;
            zM78635a = asyncTaskC21074b == null ? true : asyncTaskC21074b.m78635a();
        } catch (Exception e) {
            Log.m78642w("MicroMsg.SDK.DiffDevOAuth", "stopAuth fail, ex = " + e.getMessage());
            zM78635a = false;
        }
        this.f71360c = null;
        return zM78635a;
    }
}
