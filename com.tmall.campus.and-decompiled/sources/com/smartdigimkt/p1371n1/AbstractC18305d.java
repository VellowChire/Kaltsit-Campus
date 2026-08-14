package com.smartdigimkt.p1371n1;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1377o1.C18393b;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.n1.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18305d {

    /* JADX INFO: renamed from: a */
    public final Context f67884a;

    /* JADX INFO: renamed from: b */
    public final C18016a f67885b;

    /* JADX INFO: renamed from: c */
    public final String f67886c;

    /* JADX INFO: renamed from: d */
    public final boolean f67887d;

    /* JADX INFO: renamed from: e */
    public C18190a f67888e;

    /* JADX INFO: renamed from: f */
    public Map f67889f;

    public AbstractC18305d(Context context, C18016a c18016a, String str, boolean z) {
        this.f67884a = context.getApplicationContext();
        this.f67885b = c18016a;
        this.f67886c = str;
        this.f67887d = z;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77336a() {
        if (this.f67884a == null || TextUtils.isEmpty(this.f67885b.f66588a) || TextUtils.isEmpty(this.f67886c)) {
            return false;
        }
        if (this.f67888e != null) {
            return true;
        }
        C18393b c18393bM77388a = C18393b.m77388a(this.f67884a);
        String str = this.f67885b.f66588a;
        String str2 = this.f67886c;
        c18393bM77388a.getClass();
        C18190a c18190aM77387a = C18393b.m77387a(str, str2);
        this.f67888e = c18190aM77387a;
        return c18190aM77387a != null;
    }

    /* JADX INFO: renamed from: b */
    public final C17633f m77337b() {
        if (TextUtils.isEmpty(this.f67886c) || TextUtils.isEmpty(this.f67885b.f66588a)) {
            return new C17633f(C4691b.f13854i, C4691b.f13813A);
        }
        C18393b c18393bM77388a = C18393b.m77388a(this.f67884a);
        String str = this.f67885b.f66588a;
        String str2 = this.f67886c;
        c18393bM77388a.getClass();
        C18190a c18190aM77387a = C18393b.m77387a(str, str2);
        this.f67888e = c18190aM77387a;
        if (c18190aM77387a == null) {
            return new C17633f(C4691b.f13854i, C4691b.f13816D);
        }
        if (this.f67885b.f66605r == null) {
            return new C17633f(C4691b.f13855j, C4691b.f13817E);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void mo77335c() {
    }

    /* JADX INFO: renamed from: d */
    public boolean mo77338d() {
        try {
            if (m77336a()) {
                return C18393b.m77388a(this.f67884a).m77390a(this.f67888e, this.f67885b, this.f67887d);
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
