package com.bykv.p828vk.component.ttvideo.log;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.p545nl.C9151a;
import com.bykv.p828vk.component.ttvideo.utils.EngineThreadPool;
import com.bykv.p828vk.component.ttvideo.utils.Error;
import com.bykv.p828vk.component.ttvideo.utils.TTVideoEngineLog;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.log.d */
/* JADX INFO: loaded from: classes4.dex */
public class C11342d implements InterfaceC11340b {

    /* JADX INFO: renamed from: a */
    private InterfaceC11339a f51840a;

    /* JADX INFO: renamed from: c */
    private C11341c f51842c;

    /* JADX INFO: renamed from: e */
    private String f51844e;

    /* JADX INFO: renamed from: f */
    private String f51845f;

    /* JADX INFO: renamed from: j */
    private Context f51849j;

    /* JADX INFO: renamed from: g */
    private int f51846g = 0;

    /* JADX INFO: renamed from: h */
    public int f51847h = 0;

    /* JADX INFO: renamed from: i */
    private int f51848i = 0;

    /* JADX INFO: renamed from: k */
    private long f51850k = -2147483648L;

    /* JADX INFO: renamed from: b */
    private C11344f f51841b = new C11344f();

    /* JADX INFO: renamed from: d */
    private boolean f51843d = true;

    /* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.log.d$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private C11344f f51851a;

        /* JADX INFO: renamed from: b */
        private Handler f51852b = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: c */
        C11341c f51853c;

        /* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.log.d$a$a, reason: collision with other inner class name */
        public class RunnableC26077a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ JSONObject f51854a;

            public RunnableC26077a(a aVar, JSONObject jSONObject) {
                this.f51854a = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                EnumC11343e.instance.m55268a(false, this.f51854a);
            }
        }

        public a(C11344f c11344f, C11342d c11342d, C11341c c11341c) {
            this.f51851a = c11344f;
            this.f51853c = c11341c;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTVideoEngineLog.m55290i("VideoEventLoggerV2", "AyncGetLogDataRunnable enter");
            C11344f c11344f = this.f51851a;
            if (c11344f == null) {
                TTVideoEngineLog.m55289e("VideoEventLoggerV2", "rEvent is null, return.");
                return;
            }
            JSONObject jSONObjectM55272a = c11344f.m55272a(this.f51853c);
            Handler handler = this.f51852b;
            if (handler == null || handler.getLooper() == null) {
                TTVideoEngineLog.m55290i("VideoEventLoggerV2", "report in child thread");
                EnumC11343e.instance.m55268a(false, jSONObjectM55272a);
            } else {
                TTVideoEngineLog.m55290i("VideoEventLoggerV2", "report in main looper");
                this.f51852b.post(new RunnableC26077a(this, jSONObjectM55272a));
            }
        }
    }

    public C11342d(Context context, InterfaceC11339a interfaceC11339a) {
        this.f51840a = interfaceC11339a;
        this.f51842c = new C11341c(interfaceC11339a, context);
        this.f51849j = context;
    }

    /* JADX INFO: renamed from: b */
    private void m55261b() {
        this.f51848i = 0;
        this.f51843d = true;
        this.f51847h = 0;
        this.f51850k = -2147483648L;
    }

    /* JADX INFO: renamed from: c */
    private void m55262c() {
        String strDecode;
        StringBuilder sb;
        if (!TextUtils.isEmpty(this.f51844e)) {
            strDecode = this.f51844e;
        } else if (TextUtils.isEmpty(this.f51845f)) {
            return;
        } else {
            strDecode = this.f51845f;
        }
        try {
            strDecode = URLDecoder.decode(strDecode, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e = e;
            sb = new StringBuilder("exception:");
            sb.append(e.toString());
            TTVideoEngineLog.m55289e("VideoEventLoggerV2", sb.toString());
        } catch (IllegalArgumentException e2) {
            e = e2;
            sb = new StringBuilder("exception:");
            sb.append(e.toString());
            TTVideoEngineLog.m55289e("VideoEventLoggerV2", sb.toString());
        }
        int iIndexOf = strDecode.indexOf("&l=");
        if (iIndexOf > 0) {
            int iIndexOf2 = strDecode.indexOf("&", iIndexOf + 1);
            int i = iIndexOf + 3;
            this.f51841b.f51873o = iIndexOf2 > 0 ? strDecode.substring(i, iIndexOf2) : strDecode.substring(i);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m55263d() {
        if (this.f51841b == null) {
            return;
        }
        TTVideoEngineLog.m55290i("VideoEventLoggerV2", "sendEvent pt_new:" + this.f51841b.f51860b + ", mEvent:" + this.f51841b + ", eventBase:" + this.f51842c);
        if (this.f51841b.f51860b > 0 || this.f51850k > 0) {
            int i = this.f51846g;
            if (i > 0) {
                this.f51842c.f51839h = i;
            }
            SharedPreferences sharedPreferencesM42942a = C9151a.m42942a(this.f51849j, "VideoEventLogger", 0);
            this.f51841b.f51874p = sharedPreferencesM42942a.getString("playersessionid", "");
            SharedPreferences.Editor editorEdit = sharedPreferencesM42942a.edit();
            editorEdit.putString("playersessionid", this.f51842c.f51837f);
            editorEdit.apply();
            C11344f c11344f = this.f51841b;
            c11344f.f51872n = this.f51842c.f51837f;
            c11344f.f51866h = this.f51847h;
            String str = this.f51844e;
            if (str != null) {
                c11344f.f51869k = str;
            }
            String str2 = this.f51845f;
            if (str2 != null) {
                c11344f.f51870l = str2;
            }
            c11344f.f51861c = c11344f.f51860b;
            c11344f.f51859a = this.f51850k;
            if (c11344f.f51863e <= 0 && c11344f.f51862d > 0) {
                c11344f.f51863e = System.currentTimeMillis();
            }
            if (TextUtils.isEmpty(this.f51841b.f51873o)) {
                m55262c();
            }
            EngineThreadPool.m55285a().execute(new a(this.f51841b, this, this.f51842c));
            m55261b();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m55264f(int i) {
        m55263d();
        this.f51841b = new C11344f();
    }

    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b
    /* JADX INFO: renamed from: a */
    public void mo55246a() {
        if (this.f51848i != 4) {
            this.f51848i = 2;
            this.f51843d = false;
            C11344f c11344f = this.f51841b;
            if (c11344f.f51862d <= 0) {
                c11344f.f51862d = System.currentTimeMillis();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo55247a(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != 5) {
            int i2 = this.f51848i;
            boolean z = i2 != 4;
            if (i2 != 3 && z) {
                this.f51842c.m55257a();
            }
        }
        if (this.f51843d) {
            C11344f c11344f = this.f51841b;
            if (c11344f.f51862d <= 0) {
                c11344f.f51864f = jCurrentTimeMillis;
            } else {
                this.f51841b.f51863e = jCurrentTimeMillis;
            }
        }
        m55264f(i);
    }

    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b
    /* JADX INFO: renamed from: a */
    public void mo55248a(long j, String str) {
        this.f51848i = 1;
        this.f51842c.m55258a(str);
        if (this.f51850k <= 0) {
            this.f51850k = j;
        }
        this.f51843d = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo55249a(Error error, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = this.f51848i;
        boolean z = i2 != 3 ? i2 != 4 : false;
        this.f51848i = 5;
        if (this.f51843d) {
            C11344f c11344f = this.f51841b;
            if (c11344f.f51862d <= 0) {
                c11344f.f51864f = jCurrentTimeMillis;
            } else {
                if (error.f51886c.equals(Error.VideoOwnPlayer) || error.f51886c.equals(Error.VideoOSPlayer)) {
                    this.f51847h++;
                }
                this.f51841b.f51863e = jCurrentTimeMillis;
            }
        }
        if (z) {
            this.f51842c.m55257a();
        }
        this.f51841b.f51867i = error.getType();
        this.f51841b.f51868j = error.f51884a;
        m55264f(4);
    }

    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b
    /* JADX INFO: renamed from: a */
    public void mo55250a(Error error, int i, int i2) {
        if (error.f51886c.equals(Error.VideoOwnPlayer) || error.f51886c.equals(Error.VideoOSPlayer)) {
            this.f51847h++;
        }
    }

    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b
    /* JADX INFO: renamed from: a */
    public void mo55251a(String str) {
        if (this.f51842c == null || str == null || str.isEmpty()) {
            return;
        }
        this.f51842c.m55260b(str);
    }

    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b
    /* JADX INFO: renamed from: a */
    public void mo55252a(String str, String str2) {
        this.f51844e = str;
        C11341c c11341c = this.f51842c;
        if (c11341c != null) {
            c11341c.f51838g = str;
        }
        this.f51845f = str2;
    }

    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b
    /* JADX INFO: renamed from: b */
    public void mo55253b(int i) {
        this.f51841b.f51871m = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo55254c(int i) {
        if (this.f51848i == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = this.f51848i;
        boolean z = i2 != 4;
        if (i2 == 3) {
            z = false;
        }
        this.f51848i = 0;
        if (this.f51843d) {
            C11344f c11344f = this.f51841b;
            if (c11344f.f51860b <= 0 || c11344f.f51862d > 0) {
                this.f51841b.f51863e = jCurrentTimeMillis;
            } else if (c11344f.f51864f <= 0) {
                c11344f.f51864f = jCurrentTimeMillis;
            }
        }
        if (z) {
            this.f51842c.m55257a();
        }
        m55264f(i);
    }

    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b
    /* JADX INFO: renamed from: d */
    public void mo55255d(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i == 10) {
            C11344f c11344f = this.f51841b;
            if (c11344f.f51860b <= 0) {
                c11344f.f51860b = jCurrentTimeMillis;
            }
        }
    }

    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b
    /* JADX INFO: renamed from: e */
    public void mo55256e(int i) {
        this.f51846g = i;
        this.f51842c.f51839h = i;
    }

    @Override // com.bykv.p828vk.component.ttvideo.log.InterfaceC11340b
    public void reset() {
        this.f51843d = true;
        this.f51844e = null;
        this.f51845f = null;
        this.f51846g = 0;
        this.f51847h = 0;
        this.f51842c = new C11341c(this.f51840a, this.f51849j);
    }
}
