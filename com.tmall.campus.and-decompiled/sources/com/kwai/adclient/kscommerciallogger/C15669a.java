package com.kwai.adclient.kscommerciallogger;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.adclient.kscommerciallogger.model.C15675c;
import com.kwai.adclient.kscommerciallogger.p1174a.InterfaceC15670a;
import com.kwai.adclient.kscommerciallogger.p1174a.InterfaceC15671b;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwai.adclient.kscommerciallogger.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15669a {
    private InterfaceC15670a buk;
    private InterfaceC15671b bul;
    private JSONObject bum;
    private boolean bun;
    private boolean isDebug;

    public /* synthetic */ C15669a(byte b) {
        this();
    }

    private C15669a() {
        this.isDebug = false;
        this.bun = false;
    }

    /* JADX INFO: renamed from: Yf */
    public static C15669a m71603Yf() {
        return a.m71609Yf();
    }

    /* JADX INFO: renamed from: a */
    public final void m71607a(@NonNull InterfaceC15670a interfaceC15670a, @NonNull InterfaceC15671b interfaceC15671b, @Nullable JSONObject jSONObject, boolean z, boolean z2) {
        this.buk = interfaceC15670a;
        this.bul = interfaceC15671b;
        this.bum = jSONObject;
        this.isDebug = z;
        this.bun = z2;
    }

    /* JADX INFO: renamed from: Yg */
    public final JSONObject m71605Yg() {
        return this.bum;
    }

    public final boolean isDebug() {
        return this.isDebug;
    }

    /* JADX INFO: renamed from: Yh */
    public final boolean m71606Yh() {
        return this.bun;
    }

    /* JADX INFO: renamed from: a */
    public final void m71608a(C15675c c15675c) {
        if (c15675c == null) {
            return;
        }
        m71604b(c15675c);
        InterfaceC15671b interfaceC15671b = this.bul;
        if (interfaceC15671b != null) {
            interfaceC15671b.mo66833O(c15675c.m71612Yi(), c15675c.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m71604b(@NonNull C15675c c15675c) {
        if (this.buk != null) {
            if (c15675c.m71613Yj() != null) {
                String str = c15675c.m71613Yj().value;
            }
            if (c15675c.m71614Yk() != null) {
                c15675c.m71614Yk().getValue();
            }
            c15675c.m71617Yn();
            C15672b.m71610A(c15675c.m71615Yl());
            C15672b.m71610A(c15675c.m71616Ym());
        }
    }

    /* JADX INFO: renamed from: com.kwai.adclient.kscommerciallogger.a$a */
    public static final class a {
        private static C15669a buo;

        /* JADX INFO: renamed from: Yf */
        public static C15669a m71609Yf() {
            if (buo == null) {
                buo = new C15669a((byte) 0);
            }
            return buo;
        }
    }
}
