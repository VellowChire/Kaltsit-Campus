package com.autonavi.aps.amapapi.restruct;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.amap.api.col.p0933l.C3949fk;
import com.autonavi.aps.amapapi.security.C5617a;
import com.autonavi.aps.amapapi.utils.C5635i;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.restruct.a */
/* JADX INFO: compiled from: AgeEstimator.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5608a<T> {

    /* JADX INFO: renamed from: a */
    public String f20584a;

    /* JADX INFO: renamed from: b */
    private File f20585b;

    /* JADX INFO: renamed from: e */
    private Handler f20588e;

    /* JADX INFO: renamed from: f */
    private String f20589f;

    /* JADX INFO: renamed from: g */
    private boolean f20590g;

    /* JADX INFO: renamed from: c */
    private boolean f20586c = false;

    /* JADX INFO: renamed from: d */
    private Map<String, a> f20587d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: h */
    private Runnable f20591h = new Runnable() { // from class: com.autonavi.aps.amapapi.restruct.a.2
        @Override // java.lang.Runnable
        public final void run() {
            if (AbstractC5608a.this.f20586c) {
                if (AbstractC5608a.this.f20590g) {
                    AbstractC5608a.this.m17364e();
                    AbstractC5608a.m17365e(AbstractC5608a.this);
                }
                if (AbstractC5608a.this.f20588e != null) {
                    AbstractC5608a.this.f20588e.postDelayed(AbstractC5608a.this.f20591h, 60000L);
                }
            }
        }
    };

    /* JADX INFO: renamed from: a */
    public static int m17357a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo17370a(T t, long j);

    /* JADX INFO: renamed from: b */
    public abstract long mo17373b();

    /* JADX INFO: renamed from: b */
    public abstract String mo17374b(T t);

    /* JADX INFO: renamed from: c */
    public abstract int mo17375c(T t);

    /* JADX INFO: renamed from: c */
    public abstract long mo17376c();

    /* JADX INFO: renamed from: d */
    public abstract long mo17377d(T t);

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m17365e(AbstractC5608a abstractC5608a) {
        abstractC5608a.f20590g = false;
        return false;
    }

    public AbstractC5608a(Context context, String str, Handler handler) {
        this.f20589f = null;
        if (context == null) {
            return;
        }
        this.f20588e = handler;
        this.f20584a = TextUtils.isEmpty(str) ? "unknow" : str;
        this.f20589f = C5635i.m17791l(context);
        try {
            this.f20585b = new File(context.getFilesDir().getPath(), this.f20584a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        m17362d();
    }

    /* JADX INFO: renamed from: a */
    public final void m17368a() {
        Handler handler;
        if (!this.f20586c && (handler = this.f20588e) != null) {
            handler.removeCallbacks(this.f20591h);
            this.f20588e.postDelayed(this.f20591h, 60000L);
        }
        this.f20586c = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m17372a(boolean z) {
        Handler handler = this.f20588e;
        if (handler != null) {
            handler.removeCallbacks(this.f20591h);
        }
        if (!z) {
            this.f20591h.run();
        }
        this.f20586c = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m17369a(T t) {
        m17359b(t, C5635i.m17762b());
    }

    /* JADX INFO: renamed from: a */
    public final void m17371a(List<T> list) {
        long jM17762b = C5635i.m17762b();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m17359b(it.next(), jM17762b);
        }
        if (this.f20587d.size() >= list.size()) {
            this.f20590g = true;
        }
        if (this.f20587d.size() > 16384 || mo17376c() <= 0) {
            this.f20587d.clear();
            for (T t : list) {
                this.f20587d.put(mo17374b(t), new a(mo17375c(t), mo17377d(t), jM17762b));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m17359b(T t, long j) {
        if (t == null || mo17377d(t) < 0) {
            return;
        }
        String strMo17374b = mo17374b(t);
        a aVar = this.f20587d.get(strMo17374b);
        if (aVar == null) {
            mo17370a(t, j);
            this.f20587d.put(strMo17374b, new a(mo17375c(t), mo17377d(t), j));
            this.f20590g = true;
            return;
        }
        aVar.f20596c = j;
        if (aVar.f20594a != mo17375c(t)) {
            mo17370a(t, j);
            aVar.f20594a = mo17375c(t);
            aVar.f20595b = mo17377d(t);
            this.f20590g = true;
            return;
        }
        mo17370a(t, aVar.f20595b);
    }

    /* JADX INFO: renamed from: d */
    private void m17362d() {
        long jM17762b;
        try {
            Iterator<String> it = C5635i.m17746a(this.f20585b).iterator();
            while (it.hasNext()) {
                try {
                    String[] strArrSplit = new String(C5617a.m17512b(C3949fk.m4447b(it.next()), this.f20589f), "UTF-8").split(SymbolExpUtil.SYMBOL_COMMA);
                    if (strArrSplit.length >= 4) {
                        jM17762b = Long.parseLong(strArrSplit[3]);
                    } else {
                        jM17762b = C5635i.m17762b();
                    }
                    this.f20587d.put(strArrSplit[0], new a(Integer.parseInt(strArrSplit[1]), Long.parseLong(strArrSplit[2]), jM17762b));
                } catch (Throwable th) {
                    if (this.f20585b.exists()) {
                        this.f20585b.delete();
                    }
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m17364e() {
        if (mo17376c() > 0) {
            this.f20587d.size();
            if (mo17373b() > 0) {
                long jM17762b = C5635i.m17762b();
                Iterator<Map.Entry<String, a>> it = this.f20587d.entrySet().iterator();
                while (it.hasNext()) {
                    if (jM17762b - this.f20587d.get(it.next().getKey()).f20596c > mo17373b()) {
                        it.remove();
                    }
                }
            }
            if (this.f20587d.size() > mo17376c()) {
                ArrayList arrayList = new ArrayList(this.f20587d.keySet());
                Collections.sort(arrayList, new Comparator<String>() { // from class: com.autonavi.aps.amapapi.restruct.a.1
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(String str, String str2) {
                        return AbstractC5608a.m17357a(((a) AbstractC5608a.this.f20587d.get(str2)).f20596c, ((a) AbstractC5608a.this.f20587d.get(str)).f20596c);
                    }
                });
                for (int iMo17376c = (int) mo17376c(); iMo17376c < arrayList.size(); iMo17376c++) {
                    this.f20587d.remove(arrayList.get(iMo17376c));
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, a> entry : this.f20587d.entrySet()) {
            try {
                sb.append(C3949fk.m4446b(C5617a.m17509a((entry.getKey() + SymbolExpUtil.SYMBOL_COMMA + entry.getValue().f20594a + SymbolExpUtil.SYMBOL_COMMA + entry.getValue().f20595b + SymbolExpUtil.SYMBOL_COMMA + entry.getValue().f20596c).getBytes("UTF-8"), this.f20589f)) + "\n");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        C5635i.m17747a(this.f20585b, string);
    }

    /* JADX INFO: renamed from: com.autonavi.aps.amapapi.restruct.a$a */
    /* JADX INFO: compiled from: AgeEstimator.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        int f20594a;

        /* JADX INFO: renamed from: b */
        long f20595b;

        /* JADX INFO: renamed from: c */
        long f20596c;

        public a(int i, long j, long j2) {
            this.f20594a = i;
            this.f20595b = j;
            this.f20596c = j2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final long m17378e(T t) {
        return (C5635i.m17762b() - mo17377d(t)) / 1000;
    }
}
