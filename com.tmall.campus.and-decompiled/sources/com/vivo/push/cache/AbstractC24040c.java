package com.vivo.push.cache;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.util.C24069g;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24085w;
import com.vivo.push.util.C24087y;
import com.vivo.push.util.ContextDelegate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.vivo.push.cache.c */
/* JADX INFO: compiled from: ICacheSettings.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24040c<T> {

    /* JADX INFO: renamed from: a */
    protected static final Object f75713a = new Object();

    /* JADX INFO: renamed from: b */
    protected List<T> f75714b = new ArrayList();

    /* JADX INFO: renamed from: c */
    protected Context f75715c;

    /* JADX INFO: renamed from: d */
    private byte[] f75716d;

    /* JADX INFO: renamed from: e */
    private byte[] f75717e;

    /* JADX INFO: renamed from: a */
    public abstract String mo83478a();

    /* JADX INFO: renamed from: a */
    public abstract List<T> mo83479a(String str);

    /* JADX INFO: renamed from: b */
    public abstract String mo83481b(String str) throws Exception;

    public AbstractC24040c(Context context) {
        this.f75715c = ContextDelegate.getContext(context);
        C24085w c24085wM83669b = C24085w.m83669b();
        c24085wM83669b.m83671a(this.f75715c);
        this.f75716d = c24085wM83669b.m83672c();
        this.f75717e = c24085wM83669b.m83673d();
        m83488c();
    }

    /* JADX INFO: renamed from: c */
    public final void m83488c() {
        synchronized (f75713a) {
            C24069g.m83607a(mo83478a());
            this.f75714b.clear();
            m83486c(m83485b());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m83486c(String str) {
        if (TextUtils.isEmpty(str)) {
            C24077o.m83645d("CacheSettings", "ClientManager init " + mo83478a() + " strApps empty.");
            return;
        }
        if (str.length() > 10000) {
            C24077o.m83645d("CacheSettings", "sync " + mo83478a() + " strApps lenght too large");
            m83489d();
            return;
        }
        try {
            C24077o.m83645d("CacheSettings", "ClientManager init " + mo83478a() + " strApps : " + str);
            List<T> listMo83479a = mo83479a(mo83481b(str));
            if (listMo83479a != null) {
                this.f75714b.addAll(listMo83479a);
            }
        } catch (Exception e) {
            m83489d();
            C24077o.m83645d("CacheSettings", C24077o.m83635a(e));
        }
    }

    /* JADX INFO: renamed from: b */
    private String m83485b() {
        return C24087y.m83675b(this.f75715c).mo83600a(mo83478a(), null);
    }

    /* JADX INFO: renamed from: d */
    private void m83487d(String str) {
        C24087y.m83675b(this.f75715c).mo83602b(mo83478a(), str);
    }

    /* JADX INFO: renamed from: d */
    public final void m83489d() {
        synchronized (f75713a) {
            this.f75714b.clear();
            m83487d("");
            C24077o.m83645d("CacheSettings", "clear " + mo83478a() + " strApps");
        }
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m83490e() {
        byte[] bArr = this.f75716d;
        return (bArr == null || bArr.length <= 0) ? C24085w.m83669b().m83672c() : bArr;
    }

    /* JADX INFO: renamed from: f */
    public final byte[] m83491f() {
        byte[] bArr = this.f75717e;
        return (bArr == null || bArr.length <= 0) ? C24085w.m83669b().m83673d() : bArr;
    }
}
