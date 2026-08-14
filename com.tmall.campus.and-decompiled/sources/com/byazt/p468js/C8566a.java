package com.byazt.p468js;

import com.byazt.p481ki.InterfaceC8616a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.js.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 700, 63})
public class C8566a implements InterfaceC8616a {

    /* JADX INFO: renamed from: vf */
    public static C8566a f37724vf;

    @Override // com.byazt.p481ki.InterfaceC8616a
    /* JADX INFO: renamed from: vf */
    public void mo32202vf(String str, String str2, String str3) {
    }

    private C8566a() {
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized C8566a m39445vf() {
        try {
            if (f37724vf == null) {
                f37724vf = new C8566a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f37724vf;
    }

    @Override // com.byazt.p481ki.InterfaceC8616a
    /* JADX INFO: renamed from: a */
    public String mo32200a() {
        return "AdEventCollector";
    }

    @Override // com.byazt.p481ki.InterfaceC8616a
    /* JADX INFO: renamed from: vf */
    public String mo32201vf(String str, String str2) {
        return "";
    }
}
