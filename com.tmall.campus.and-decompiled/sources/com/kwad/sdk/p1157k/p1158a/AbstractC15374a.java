package com.kwad.sdk.p1157k.p1158a;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.k.a.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15374a implements InterfaceC15376c {
    protected List<InterfaceC15376c> bms;
    protected boolean enabled;

    /* JADX INFO: renamed from: cH */
    public boolean mo70167cH(Context context) {
        return false;
    }

    public AbstractC15374a(boolean z) {
        this.enabled = z;
    }

    public AbstractC15374a() {
        this.enabled = true;
    }

    @Override // com.kwad.sdk.p1157k.p1158a.InterfaceC15376c
    /* JADX INFO: renamed from: cG */
    public final boolean mo70166cG(Context context) {
        if (!this.enabled) {
            return false;
        }
        List<InterfaceC15376c> children = getChildren();
        if (children != null && children.size() > 0) {
            Iterator<InterfaceC15376c> it = children.iterator();
            while (it.hasNext()) {
                if (it.next().mo70166cG(context)) {
                    return true;
                }
            }
            return false;
        }
        try {
            return mo70167cH(context);
        } catch (Throwable unused) {
            return false;
        }
    }

    private List<InterfaceC15376c> getChildren() {
        return this.bms;
    }
}
