package com.smartdigimkt.p1424v4;

import com.anythink.core.common.inner.p124b.C4691b;
import com.anythink.core.p215e.C5273l;
import com.smartdigimkt.p1326f4.C17870b;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1411t3.C18968f;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.sdk.api.AdError;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.v4.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C19122o implements InterfaceC18021b, InterfaceC19119l {

    /* JADX INFO: renamed from: a */
    public final C19120m f70431a;

    /* JADX INFO: renamed from: b */
    public final C17870b f70432b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC19119l f70433c;

    /* JADX INFO: renamed from: d */
    public C18968f f70434d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f70435e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f70436f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public C19121n f70437g;

    public C19122o(C19120m c19120m, C17870b c17870b) {
        this.f70431a = c19120m;
        this.f70432b = c17870b;
        this.f70433c = c17870b.f66082c;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
        mo76790a();
    }

    @Override // com.smartdigimkt.p1424v4.InterfaceC19119l
    /* JADX INFO: renamed from: b */
    public final void mo76793b() {
        InterfaceC19119l interfaceC19119l = this.f70433c;
        if (interfaceC19119l != null) {
            interfaceC19119l.mo76793b();
        }
    }

    @Override // com.smartdigimkt.p1424v4.InterfaceC19119l
    /* JADX INFO: renamed from: a */
    public final void mo76790a() {
        InterfaceC19119l interfaceC19119l = this.f70433c;
        if (interfaceC19119l != null) {
            interfaceC19119l.mo76790a();
        }
    }

    @Override // com.smartdigimkt.p1424v4.InterfaceC19119l
    /* JADX INFO: renamed from: b */
    public final void mo76794b(C19185e c19185e) {
        InterfaceC19119l interfaceC19119l = this.f70433c;
        if (interfaceC19119l != null) {
            interfaceC19119l.mo76794b(c19185e);
        }
    }

    @Override // com.smartdigimkt.p1424v4.InterfaceC19119l
    /* JADX INFO: renamed from: a */
    public final void mo76792a(C19185e c19185e) {
        InterfaceC19119l interfaceC19119l;
        if (this.f70436f.getAndSet(true) || (interfaceC19119l = this.f70433c) == null) {
            return;
        }
        interfaceC19119l.mo76792a(c19185e);
    }

    @Override // com.smartdigimkt.p1424v4.InterfaceC19119l
    /* JADX INFO: renamed from: a */
    public final void mo76791a(AdError adError) {
        InterfaceC19119l interfaceC19119l;
        if (this.f70436f.getAndSet(true) || (interfaceC19119l = this.f70433c) == null) {
            return;
        }
        interfaceC19119l.mo76791a(adError);
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        String str2;
        C19185e c19185e;
        C19121n c19121n;
        C18968f c18968f = this.f70434d;
        if (c18968f != null && (c19121n = this.f70437g) != null) {
            c18968f.mo77881a(c19121n);
        }
        C17870b c17870b = this.f70432b;
        if (c17870b == null) {
            c19185e = null;
            str2 = "";
        } else {
            try {
                str2 = c17870b.f66080a;
                c19185e = c17870b.f66081b;
            } catch (Throwable th) {
                mo76791a(AbstractC17996b.m77003a(C4691b.f13854i, th + ""));
                return;
            }
        }
        if (String.valueOf(699).equals(adError.getCode())) {
            this.f70431a.m78072a(str2, c19185e);
            mo76791a(adError);
            return;
        }
        if (c19185e != null && !c19185e.m78145b()) {
            mo76792a(c19185e);
            return;
        }
        mo76791a(adError);
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        C19121n c19121n;
        C18968f c18968f = this.f70434d;
        if (c18968f != null && (c19121n = this.f70437g) != null) {
            c18968f.mo77881a(c19121n);
        }
        mo76793b();
        C17870b c17870b = this.f70432b;
        boolean z = this.f70435e.get();
        if (c17870b == null || obj == null) {
            return;
        }
        String str = c17870b.f66080a;
        C19185e c19185e = c17870b.f66081b;
        try {
            JSONObject jSONObject = (JSONObject) obj;
            jSONObject.put(C5273l.a.f18687ac, System.currentTimeMillis());
            jSONObject.optInt(C5273l.a.f18706av, 0);
            C19185e c19185eM78071a = this.f70431a.m78071a(c17870b.f66080a);
            if (c19185eM78071a != null) {
                c19185eM78071a.m78141a(str, jSONObject);
            }
            C19185e c19185eM78144b = C19185e.m78144b(str, jSONObject);
            this.f70431a.m78073a(str, c19185eM78144b, jSONObject);
            if (z) {
                mo76794b(c19185eM78144b);
            } else {
                mo76792a(c19185eM78144b);
            }
        } catch (Throwable th) {
            if (c19185e != null && !c19185e.m78145b()) {
                mo76792a(c19185e);
                return;
            }
            mo76791a(AbstractC17996b.m77003a(C4691b.f13854i, th + ""));
        }
    }
}
