package com.smartdigimkt.p1359l1;

import android.text.TextUtils;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1417u3.C19022a;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.l1.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18167d implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Map f67552a;

    /* JADX INFO: renamed from: b */
    public int f67553b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f67554c = false;

    public AbstractC18167d() {
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo77010a();

    /* JADX INFO: renamed from: a */
    public abstract void mo77011a(C17633f c17633f);

    /* JADX INFO: renamed from: a */
    public abstract void mo77012a(C18183t c18183t);

    /* JADX INFO: renamed from: a */
    public abstract void mo77013a(boolean z);

    /* JADX INFO: renamed from: b */
    public abstract void mo77014b();

    /* JADX INFO: renamed from: b */
    public abstract void mo77015b(C18183t c18183t);

    /* JADX INFO: renamed from: c */
    public abstract void mo77016c();

    /* JADX INFO: renamed from: d */
    public abstract void mo77017d();

    public AbstractC18167d(String str, Map map) {
        this.f67552a = map;
        C19022a c19022aM77904a = C19022a.m77904a();
        C18166c c18166c = new C18166c(this, str);
        c19022aM77904a.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c19022aM77904a.f70171a.put(str, c18166c);
    }
}
