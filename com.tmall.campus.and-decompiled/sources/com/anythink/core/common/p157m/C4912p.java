package com.anythink.core.common.p157m;

import android.text.TextUtils;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.m.p */
/* JADX INFO: loaded from: classes2.dex */
public class C4912p extends AbstractC4877c {

    /* JADX INFO: renamed from: a */
    private static final String f15284a = "p";

    /* JADX INFO: renamed from: c */
    private final InterfaceC4915s f15286c;

    /* JADX INFO: renamed from: g */
    private volatile boolean f15290g;

    /* JADX INFO: renamed from: h */
    private volatile boolean f15291h;

    /* JADX INFO: renamed from: b */
    private final Object f15285b = new Object();

    /* JADX INFO: renamed from: d */
    private final AtomicInteger f15287d = new AtomicInteger(0);

    /* JADX INFO: renamed from: e */
    private final List<a> f15288e = new ArrayList();

    /* JADX INFO: renamed from: f */
    private final int f15289f = 2;

    /* JADX INFO: renamed from: a */
    public void mo11790a(int i) {
    }

    /* JADX INFO: renamed from: a */
    public void mo11791a(int i, Object obj) {
    }

    public C4912p(InterfaceC4915s interfaceC4915s) {
        this.f15286c = interfaceC4915s;
    }

    @Override // com.anythink.core.common.p157m.InterfaceC4915s
    public void onLoadFinish(int i, Object obj) {
        mo11791a(i, obj);
        synchronized (this.f15285b) {
            try {
                this.f15291h = true;
                if (this.f15286c != null && !this.f15290g) {
                    this.f15290g = true;
                    this.f15286c.onLoadFinish(i, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.anythink.core.common.p157m.InterfaceC4915s
    public void onLoadError(int i, String str, AdError adError) {
        mo11790a(i);
        synchronized (this.f15285b) {
            try {
                this.f15288e.add(new a(i, str, adError));
                if (this.f15287d.incrementAndGet() == this.f15289f && this.f15286c != null && !this.f15290g) {
                    this.f15290g = true;
                    StringBuilder sb = new StringBuilder();
                    AdError errorCode = null;
                    for (a aVar : new ArrayList(this.f15288e)) {
                        if (aVar != null) {
                            if (TextUtils.isEmpty(sb.toString())) {
                                sb.append(aVar.f15293b);
                            } else {
                                sb.append(SymbolExpUtil.SYMBOL_COMMA);
                                sb.append(aVar.f15293b);
                            }
                            errorCode = aVar.f15294c;
                        }
                    }
                    this.f15288e.clear();
                    if (errorCode == null) {
                        errorCode = ErrorCode.getErrorCode("9999", "", "");
                    }
                    this.f15286c.onLoadError(0, sb.toString(), errorCode);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m11789b(int i, Object obj) {
        this.f15291h = true;
        if (this.f15286c == null || this.f15290g) {
            return;
        }
        this.f15290g = true;
        this.f15286c.onLoadFinish(i, obj);
    }

    /* JADX INFO: renamed from: b */
    private void m11788b() {
        if (this.f15286c == null || this.f15290g) {
            return;
        }
        this.f15290g = true;
        StringBuilder sb = new StringBuilder();
        AdError errorCode = null;
        for (a aVar : new ArrayList(this.f15288e)) {
            if (aVar != null) {
                if (TextUtils.isEmpty(sb.toString())) {
                    sb.append(aVar.f15293b);
                } else {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    sb.append(aVar.f15293b);
                }
                errorCode = aVar.f15294c;
            }
        }
        this.f15288e.clear();
        if (errorCode == null) {
            errorCode = ErrorCode.getErrorCode("9999", "", "");
        }
        this.f15286c.onLoadError(0, sb.toString(), errorCode);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11792a() {
        boolean z;
        synchronized (this.f15285b) {
            z = this.f15291h;
        }
        return z;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.m.p$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        int f15292a;

        /* JADX INFO: renamed from: b */
        String f15293b;

        /* JADX INFO: renamed from: c */
        AdError f15294c;

        public a(int i, String str, AdError adError) {
            this.f15292a = i;
            this.f15293b = str;
            this.f15294c = adError;
        }
    }
}
