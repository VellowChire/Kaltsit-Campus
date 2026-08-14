package com.anythink.core.common.p157m.p161c;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4874f;
import com.anythink.core.common.p202v.C5173ad;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.m.c.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4881d implements InterfaceC4886i {

    /* JADX INFO: renamed from: a */
    public static final String f15011a = "anythink_app_pl_cl_retry";

    /* JADX INFO: renamed from: b */
    protected final Context f15012b;

    /* JADX INFO: renamed from: d */
    protected final Object f15014d = new Object();

    /* JADX INFO: renamed from: c */
    protected final Map<String, Long> f15013c = new ConcurrentHashMap(1);

    /* JADX INFO: renamed from: b */
    public boolean mo11707b(C4872d c4872d) {
        return false;
    }

    public AbstractC4881d(Context context) {
        this.f15012b = context;
    }

    @Override // com.anythink.core.common.p157m.p161c.InterfaceC4886i
    /* JADX INFO: renamed from: a */
    public C4874f mo11705a(C4872d c4872d) {
        String strMo11715c = mo11715c(c4872d);
        if (this.f15013c == null || TextUtils.isEmpty(strMo11715c)) {
            return null;
        }
        C4874f c4874fM11688a = C4874f.m11688a();
        synchronized (this.f15014d) {
            try {
                Long lValueOf = this.f15013c.get(strMo11715c);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(C5173ad.m14312b(this.f15012b, "anythink_app_pl_cl_retry", strMo11715c, 0L));
                    this.f15013c.put(strMo11715c, lValueOf);
                }
                if (lValueOf.longValue() == 0) {
                    c4874fM11688a.m11693a(false);
                } else if (lValueOf.longValue() == -1) {
                    c4874fM11688a.m11693a(true);
                    c4874fM11688a.m11695b(700);
                } else {
                    boolean z = System.currentTimeMillis() - lValueOf.longValue() < 0;
                    if (z) {
                        c4874fM11688a.m11695b(700);
                    }
                    c4874fM11688a.m11693a(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4874fM11688a;
    }

    /* JADX INFO: renamed from: c */
    public String mo11715c(C4872d c4872d) {
        return c4872d != null ? c4872d.m11686a() : "";
    }
}
