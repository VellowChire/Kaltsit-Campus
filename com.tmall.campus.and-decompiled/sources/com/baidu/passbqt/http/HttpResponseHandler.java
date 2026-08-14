package com.baidu.passbqt.http;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class HttpResponseHandler extends Handler {

    /* JADX INFO: renamed from: n */
    public String f22036n;

    /* JADX INFO: renamed from: o */
    public boolean f22037o;

    /* JADX INFO: renamed from: a */
    public void mo18712a() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void mo18713a(int i, String str, HashMap<String, String> map) {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void mo18714a(Throwable th, String str) {
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public void mo18715b() {
        throw null;
    }

    public HttpResponseHandler(Looper looper, boolean z) {
        super(looper);
        this.f22037o = z;
        this.f22036n = "UTF-8";
    }

    /* JADX INFO: renamed from: c */
    public void m18858c() {
        if (this.f22037o) {
            mo18712a();
        } else {
            sendMessage(obtainMessage(2));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m18861d() {
        if (this.f22037o) {
            mo18715b();
        } else {
            sendMessage(obtainMessage(3));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18857b(Throwable th, String str) {
        if (this.f22037o) {
            mo18714a(th, str);
        } else {
            sendMessage(obtainMessage(1, new Object[]{th, str}));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18855a(int i, HashMap<String, String> map, byte[] bArr) {
        if (this.f22037o) {
            mo18713a(i, bArr == null ? null : new String(bArr), map);
        } else {
            sendMessage(obtainMessage(0, new Object[]{Integer.valueOf(i), map, bArr}));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18859c(int i, HashMap<String, String> map, byte[] bArr) {
        if (i == 200) {
            m18855a(i, map, bArr);
        } else {
            String str = bArr == null ? null : new String(bArr);
            m18857b(new HttpErrorException(i, str), str);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18856b(int i, HashMap<String, String> map, byte[] bArr) {
        mo18713a(i, bArr == null ? null : new String(bArr), map);
    }

    /* JADX INFO: renamed from: c */
    public void m18860c(Throwable th, String str) {
        mo18714a(th, str);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            Object[] objArr = (Object[]) message.obj;
            m18856b(((Integer) objArr[0]).intValue(), (HashMap) objArr[1], (byte[]) objArr[2]);
        } else if (i == 1) {
            Object[] objArr2 = (Object[]) message.obj;
            m18860c((Throwable) objArr2[0], (String) objArr2[1]);
        } else if (i == 2) {
            mo18712a();
        } else {
            if (i != 3) {
                return;
            }
            mo18715b();
        }
    }
}
