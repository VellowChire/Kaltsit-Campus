package com.p1265qm.advlib.trdparty.identifier.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.anythink.core.common.p117d.C4559i;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.b */
/* JADX INFO: loaded from: classes6.dex */
public class C17356b {

    /* JADX INFO: renamed from: a */
    public static int f64484a = 0;

    /* JADX INFO: renamed from: b */
    private static volatile C17356b f64485b = null;

    /* JADX INFO: renamed from: c */
    private static long f64486c = 0;

    /* JADX INFO: renamed from: d */
    private static String f64487d = "";

    /* JADX INFO: renamed from: e */
    private Timer f64488e;

    /* JADX INFO: renamed from: f */
    private Map<String, Long> f64489f;

    /* JADX INFO: renamed from: g */
    private Map<String, Integer> f64490g;

    /* JADX INFO: renamed from: h */
    private Map<String, Integer> f64491h;

    /* JADX INFO: renamed from: i */
    private Map<String, Long> f64492i;

    /* JADX INFO: renamed from: j */
    private Map<String, String> f64493j;

    /* JADX INFO: renamed from: k */
    private long f64494k = 0;

    /* JADX INFO: renamed from: l */
    private RelativeLayout f64495l;

    /* JADX INFO: renamed from: m */
    private Activity f64496m;

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f64497a;

        public a(String str) {
            this.f64497a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C17356b.this.f64490g.put(this.f64497a, 0);
            if (C17355a.f64479b.get() == null) {
                return;
            }
            C17356b.this.m75948a(C17355a.f64479b.get());
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.b$b */
    public class b extends TimerTask {

        /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.b$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C17356b.this.m75958d();
            }
        }

        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                if (C17355a.f64479b.get() == null) {
                    return;
                }
                new Handler(C17355a.f64479b.get().getMainLooper()).post(new a());
                C17356b.this.f64488e.cancel();
                C17356b.this.f64488e = null;
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }
    }

    private C17356b() {
        m75957c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"AddJavascriptInterface", "SetJavaScriptEnabled", "SdCardPath"})
    /* JADX INFO: renamed from: a */
    public void m75948a(Activity activity) {
    }

    /* JADX INFO: renamed from: c */
    public void m75957c() {
        this.f64489f = new HashMap(16);
        this.f64490g = new HashMap(16);
        this.f64491h = new HashMap(16);
        this.f64492i = new HashMap(16);
        this.f64493j = new HashMap(16);
        this.f64491h.put(AtomString.ATOM__star_, 100);
        this.f64492i.put(AtomString.ATOM__star_, 30L);
        this.f64493j.put(AtomString.ATOM__star_, "1");
    }

    /* JADX INFO: renamed from: d */
    public void m75958d() {
        Activity activity;
        if (this.f64495l == null || (activity = this.f64496m) == null) {
            return;
        }
        ((ViewGroup) activity.getWindow().getDecorView()).removeView(this.f64495l);
        this.f64496m = null;
        this.f64495l = null;
    }

    /* JADX INFO: renamed from: e */
    public void m75959e() {
        try {
            Timer timer = this.f64488e;
            if (timer != null) {
                timer.cancel();
                this.f64488e = null;
            }
            Timer timer2 = new Timer();
            this.f64488e = timer2;
            timer2.schedule(new b(), C4559i.l.f11441c);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized String m75956b(String str) {
        try {
            String strM76039a = C17369o.m76039a(str);
            long jM75951b = m75951b();
            String strM76036a = C17369o.m76036a();
            String strM75953c = m75953c(strM76039a);
            m75950a(strM75953c, strM76039a);
            byte[] bArrM75931a = NativeUtils.m75931a(jM75951b, strM76036a, strM75953c, f64486c, strM76039a);
            if (bArrM75931a != null && bArrM75931a.length != 0) {
                String strEncodeToString = Base64.encodeToString(bArrM75931a, 2);
                if (!TextUtils.isEmpty(strEncodeToString)) {
                    if (strEncodeToString.length() >= 10) {
                        return strEncodeToString;
                    }
                }
                return BiddingConst.ADN_ID.OTHER;
            }
            return "unknown";
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "-2";
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17356b m75945a() {
        if (f64485b == null) {
            synchronized (C17356b.class) {
                try {
                    if (f64485b == null) {
                        f64485b = new C17356b();
                    }
                } finally {
                }
            }
        }
        return f64485b;
    }

    /* JADX INFO: renamed from: c */
    private String m75953c(String str) {
        long jLongValue;
        String str2;
        if (f64484a == 0) {
            return "0";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (this.f64489f.get(str) == null) {
            this.f64489f.put(str, Long.valueOf(jCurrentTimeMillis));
            jLongValue = 0;
        } else {
            jLongValue = this.f64489f.get(str).longValue();
        }
        long jIntValue = this.f64491h.get(str) != null ? this.f64491h.get(str).intValue() : 0L;
        if (jIntValue == 0) {
            jIntValue = this.f64491h.get(AtomString.ATOM__star_).intValue();
        }
        long jLongValue2 = this.f64492i.get(str) != null ? this.f64492i.get(str).longValue() : 0L;
        if (jLongValue2 == 0) {
            jLongValue2 = this.f64492i.get(AtomString.ATOM__star_).longValue();
        }
        if (this.f64493j.get(str) == null) {
            str2 = "";
        } else {
            str2 = this.f64493j.get(str);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = this.f64493j.get(AtomString.ATOM__star_);
        }
        int iIntValue = 0;
        if (this.f64490g.get(str) == null) {
            this.f64490g.put(str, 0);
        }
        if (jCurrentTimeMillis - jLongValue > jLongValue2) {
            this.f64489f.put(str, Long.valueOf(jCurrentTimeMillis));
            this.f64490g.put(str, 0);
        } else {
            iIntValue = this.f64490g.get(str).intValue() + 1;
            this.f64490g.put(str, Integer.valueOf(iIntValue));
        }
        f64486c++;
        return ((long) iIntValue) > jIntValue ? str2 : "0";
    }

    /* JADX INFO: renamed from: a */
    public void m75955a(String str, long j, String str2) {
        this.f64494k = j;
        f64487d = str2;
        String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_VERTICALBAR);
        if (strArrSplit.length > 0) {
            for (String str3 : strArrSplit) {
                String[] strArrSplit2 = str3.split(SymbolExpUtil.SYMBOL_COMMA);
                if (strArrSplit2.length == 4) {
                    this.f64491h.put(strArrSplit2[0], Integer.valueOf(Integer.parseInt(strArrSplit2[2])));
                    this.f64492i.put(strArrSplit2[0], Long.valueOf(Long.parseLong(strArrSplit2[1])));
                    this.f64493j.put(strArrSplit2[0], strArrSplit2[3]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private long m75951b() {
        return (System.currentTimeMillis() / 1000) + this.f64494k;
    }

    /* JADX INFO: renamed from: a */
    public String m75954a(String str) {
        try {
            String strM76039a = C17369o.m76039a(str);
            long jM75951b = m75951b();
            String strM76036a = C17369o.m76036a();
            String strM75953c = m75953c(strM76039a);
            m75950a(strM75953c, strM76039a);
            byte[] bArrM75931a = NativeUtils.m75931a(jM75951b, strM76036a, strM75953c, f64486c, strM76039a);
            if (bArrM75931a != null && bArrM75931a.length != 0) {
                String strEncodeToString = Base64.encodeToString(bArrM75931a, 2);
                return !TextUtils.isEmpty(strEncodeToString) ? strEncodeToString.length() < 10 ? BiddingConst.ADN_ID.OTHER : strEncodeToString : BiddingConst.ADN_ID.OTHER;
            }
            return "unknown";
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "-2";
        }
    }

    /* JADX INFO: renamed from: a */
    private void m75950a(String str, String str2) {
        try {
            if (C17355a.f64479b == null || TextUtils.isEmpty(f64487d)) {
                return;
            }
            if (!AtomString.ATOM__star_.equals(f64487d) && !f64487d.equals(str)) {
                return;
            }
            if (C17355a.f64479b.get() == null) {
                return;
            }
            new Handler(C17355a.f64479b.get().getMainLooper()).post(new a(str2));
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }
}
