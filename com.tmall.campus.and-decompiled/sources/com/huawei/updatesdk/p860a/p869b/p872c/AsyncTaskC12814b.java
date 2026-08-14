package com.huawei.updatesdk.p860a.p869b.p872c;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.huawei.updatesdk.p860a.p861a.C12793a;
import com.huawei.updatesdk.p860a.p861a.p862b.C12795b;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p861a.p866d.AbstractC12803g;
import com.huawei.updatesdk.p860a.p861a.p866d.p868i.C12809a;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.C12817c;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.C12818d;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.InterfaceC12815a;
import com.huawei.updatesdk.p874b.p883g.C12848a;
import com.huawei.updatesdk.p874b.p883g.C12849b;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.concurrent.Executor;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.b.c.b */
/* JADX INFO: loaded from: classes5.dex */
public class AsyncTaskC12814b extends AsyncTask<C12817c, Void, C12818d> {

    /* JADX INFO: renamed from: a */
    protected C12817c f54002a;

    /* JADX INFO: renamed from: c */
    private InterfaceC12815a f54004c;

    /* JADX INFO: renamed from: b */
    private C12818d f54003b = null;

    /* JADX INFO: renamed from: d */
    private C12795b f54005d = null;

    /* JADX INFO: renamed from: e */
    private int f54006e = 0;

    public AsyncTaskC12814b(C12817c c12817c, InterfaceC12815a interfaceC12815a) {
        this.f54002a = c12817c;
        this.f54004c = interfaceC12815a;
    }

    /* JADX INFO: renamed from: a */
    private C12818d m57731a(String str, C12818d c12818d) {
        try {
            c12818d.fromJson(new JSONObject(str));
            c12818d.m57763b(0);
        } catch (Exception e) {
            C12796a.m57641a("StoreTask", "parse json error", e);
        }
        return c12818d;
    }

    /* JADX INFO: renamed from: a */
    private void m57732a(C12818d c12818d, int i, C12818d.a aVar, Throwable th) {
        if (c12818d != null) {
            c12818d.m57763b(i);
            c12818d.m57760a(aVar);
            c12818d.m57761a(th.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m57733a(C12818d c12818d, Throwable th, String str) {
        C12818d.a aVar;
        int i = 1;
        if (th instanceof ConnectException) {
            aVar = C12818d.a.CONNECT_EXCEPTION;
        } else if ((th instanceof SocketTimeoutException) || (th instanceof ConnectTimeoutException)) {
            aVar = C12818d.a.CONNECT_EXCEPTION;
            i = 2;
        } else if (th instanceof IllegalArgumentException) {
            aVar = C12818d.a.PARAM_ERROR;
            i = 5;
        } else if (th instanceof IllegalAccessException) {
            aVar = C12818d.a.UNKNOWN_EXCEPTION;
        } else {
            if (!(th instanceof ArrayIndexOutOfBoundsException)) {
                if ((th instanceof InterruptedException) || (th instanceof InterruptedIOException)) {
                    m57732a(c12818d, 0, C12818d.a.NORMAL, th);
                    C12793a.m57626a("StoreTask", "UpdateSDK task is canceled");
                } else if (th instanceof IOException) {
                    aVar = C12818d.a.IO_EXCEPTION;
                } else if (c12818d != null) {
                    c12818d.m57761a(th.toString());
                }
                m57734a(str, th);
            }
            aVar = C12818d.a.NO_PROGUARD;
            i = 6;
        }
        m57732a(c12818d, i, aVar, th);
        m57734a(str, th);
    }

    /* JADX INFO: renamed from: a */
    private void m57734a(String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("invoke store error");
        sb.append(", exceptionType:");
        sb.append(th.getClass().getName());
        sb.append(", url:");
        sb.append(str);
        sb.append(", method:");
        sb.append(this.f54002a.m57753b());
        sb.append(", retryTimes:" + this.f54006e);
        String string = sb.toString();
        C12796a.m57641a("StoreTask", string, th);
        C12793a.m57626a("StoreTask", "UpdateSDK call store error: " + string);
    }

    /* JADX INFO: renamed from: a */
    private boolean m57735a(String str) {
        return TextUtils.isEmpty(str) || !AbstractC12803g.m57666d(str);
    }

    /* JADX INFO: renamed from: b */
    private void m57736b(C12818d c12818d) {
        StringBuilder sb;
        C12818d.a aVar;
        if (isCancelled() || this.f54004c == null) {
            return;
        }
        if (c12818d == null) {
            C12796a.m57642b("StoreTask", "notifyResult, response is null");
            try {
                c12818d = C12813a.m57730a(this.f54002a.m57753b());
            } catch (IllegalAccessException e) {
                e = e;
                sb = new StringBuilder();
                sb.append("notifyResult, create response error, method:");
                sb.append(this.f54002a.m57753b());
                C12796a.m57641a("StoreTask", sb.toString(), e);
            } catch (InstantiationException e2) {
                e = e2;
                sb = new StringBuilder();
                sb.append("notifyResult, create response error, method:");
                sb.append(this.f54002a.m57753b());
                C12796a.m57641a("StoreTask", sb.toString(), e);
            }
            if (c12818d == null) {
                c12818d = new C12818d();
                aVar = C12818d.a.PARAM_ERROR;
            } else {
                aVar = C12818d.a.UNKNOWN_EXCEPTION;
            }
            c12818d.m57760a(aVar);
            c12818d.m57763b(1);
        }
        this.f54004c.mo57748b(this.f54002a, c12818d);
    }

    /* JADX INFO: renamed from: b */
    private void m57737b(String str) {
        C12793a.m57626a("StoreTask", TextUtils.isEmpty(str) ? "UpdateSDK response error, resData == null" : "UpdateSDK response error, resData is not json string");
    }

    /* JADX INFO: renamed from: c */
    private boolean m57738c(C12818d c12818d) {
        if (isCancelled()) {
            return false;
        }
        if (c12818d.m57765d() != 1 && c12818d.m57765d() != 2) {
            return false;
        }
        int i = this.f54006e;
        this.f54006e = i + 1;
        if (i >= 3) {
            C12796a.m57640a("StoreTask", "retry completed total times = " + this.f54006e + ",response.responseCode = " + c12818d.m57765d());
            return false;
        }
        C12796a.m57640a("StoreTask", "retry times = " + this.f54006e + ",response.responseCode = " + c12818d.m57765d());
        return true;
    }

    /* JADX INFO: renamed from: d */
    private String m57739d() {
        String strM57874a = C12848a.m57874a();
        return TextUtils.isEmpty(strM57874a) ? "Android/1.0" : strM57874a;
    }

    /* JADX INFO: renamed from: e */
    private void m57740e() {
        m57736b(this.f54003b);
    }

    /* JADX INFO: renamed from: a */
    public C12818d m57741a() {
        String str;
        C12818d c12818dM57730a;
        C12818d c12818d = null;
        try {
            c12818dM57730a = C12813a.m57730a(this.f54002a.m57753b());
        } catch (Throwable th) {
            th = th;
            str = null;
        }
        try {
            if (C12809a.m57715d(C12810a.m57717c().m57718a())) {
                String strM57751a = this.f54002a.m57751a();
                String strM57756d = this.f54002a.m57756d();
                C12796a.m57640a("StoreTask", "callStore, method:" + this.f54002a.m57753b() + ", url:" + strM57756d + ", body:" + strM57751a);
                C12795b c12795b = new C12795b();
                this.f54005d = c12795b;
                C12795b.a aVarM57634a = c12795b.m57634a(strM57756d, strM57751a, "UTF-8", m57739d(), C12810a.m57717c().m57718a());
                String strM57639b = aVarM57634a.m57639b();
                c12818dM57730a.m57759a(aVarM57634a.m57638a());
                C12793a.m57627b("StoreTask", "UpdateSDK call store responsecode: " + c12818dM57730a.m57762b());
                if (aVarM57634a.m57638a() / 100 == 5) {
                    c12818dM57730a.m57763b(0);
                    return c12818dM57730a;
                }
                if (m57735a(strM57639b)) {
                    c12818dM57730a.m57763b(1);
                    c12818dM57730a.m57760a(C12818d.a.JSON_ERROR);
                    m57737b(strM57639b);
                } else {
                    c12818dM57730a = m57731a(strM57639b, c12818dM57730a);
                    C12796a.m57640a("StoreTask", "callStore response, method:" + this.f54002a.m57753b() + ", url:" + strM57756d + ", body:" + strM57751a + ", Receive Json msg:" + c12818dM57730a.toJson());
                }
            } else {
                c12818dM57730a.m57763b(3);
                c12818dM57730a.m57760a(C12818d.a.NO_NETWORK);
            }
        } catch (Throwable th2) {
            th = th2;
            str = null;
            c12818d = c12818dM57730a;
            m57733a(c12818d, th, str);
            c12818dM57730a = c12818d;
        }
        if (c12818dM57730a != null) {
            return c12818dM57730a;
        }
        C12818d c12818d2 = new C12818d();
        c12818d2.m57763b(5);
        c12818d2.m57760a(C12818d.a.PARAM_ERROR);
        return c12818d2;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C12818d doInBackground(C12817c... c12817cArr) {
        C12796a.m57640a("StoreTask", "doInBackground, method:" + this.f54002a.m57753b());
        C12849b.m57877a(this);
        C12818d c12818dM57746c = m57746c();
        InterfaceC12815a interfaceC12815a = this.f54004c;
        if (interfaceC12815a != null) {
            interfaceC12815a.mo57747a(this.f54002a, c12818dM57746c);
        }
        return c12818dM57746c;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(C12818d c12818d) {
        C12796a.m57640a("StoreTask", "onPostExecute, method:" + this.f54002a.m57753b());
        C12849b.m57876a().remove(this);
        m57740e();
    }

    /* JADX INFO: renamed from: a */
    public final void m57744a(Executor executor) {
        executeOnExecutor(executor, this.f54002a);
    }

    /* JADX INFO: renamed from: b */
    public void m57745b() {
        C12795b c12795b = this.f54005d;
        if (c12795b != null) {
            c12795b.m57635a();
            this.f54005d = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C12818d m57746c() {
        C12818d c12818dM57741a = null;
        do {
            if (this.f54006e > 0 && c12818dM57741a != null) {
                C12796a.m57640a("StoreTask", "call store error! responseCode:" + c12818dM57741a.m57765d() + ", retryTimes:" + this.f54006e);
            }
            c12818dM57741a = m57741a();
        } while (m57738c(c12818dM57741a));
        this.f54003b = c12818dM57741a;
        return c12818dM57741a;
    }
}
