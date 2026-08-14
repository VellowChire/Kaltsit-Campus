package com.smartdigimkt.p1381p;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.smartdigimkt.p1363m.InterfaceC18194a;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.smartdigimkt.p.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18421b implements InterfaceC18194a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f68124a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f68125b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean[] f68126c;

    public C18421b(Context context, Object obj, boolean[] zArr) {
        this.f68124a = context;
        this.f68125b = obj;
        this.f68126c = zArr;
    }

    @Override // com.smartdigimkt.p1363m.InterfaceC18194a
    /* JADX INFO: renamed from: a */
    public final void mo77269a(String str) {
        this.f68126c[0] = true;
        try {
            synchronized (this.f68125b) {
                this.f68125b.notifyAll();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.p1363m.InterfaceC18194a
    /* JADX INFO: renamed from: a */
    public final void mo77270a(String str, boolean z) {
        if (!TextUtils.isEmpty(str) && !Pattern.matches("^[0-]+$", str)) {
            AbstractC18425f.m77408a(this.f68124a, str, true);
        }
        try {
            C19229g c19229gM78213f = C19229g.m78213f();
            if (!TextUtils.isEmpty(c19229gM78213f.f70855A)) {
                if (TextUtils.equals(str, c19229gM78213f.f70855A)) {
                    c19229gM78213f.f70857C = true;
                }
                if (c19229gM78213f.f70857C && c19229gM78213f.m78231k()) {
                    Log.i("sdm_context", "Update Setting Debugger's device success.");
                }
            }
            synchronized (this.f68125b) {
                this.f68125b.notifyAll();
            }
        } catch (Throwable unused) {
        }
        this.f68126c[0] = true;
    }
}
