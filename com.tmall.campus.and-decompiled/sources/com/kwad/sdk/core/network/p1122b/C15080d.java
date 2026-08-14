package com.kwad.sdk.core.network.p1122b;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.alibaba.p035ha.bizerrorreporter.BizErrorBuilder;
import com.kwad.sdk.core.network.C15089i;
import com.kwad.sdk.core.network.C15094j;
import com.kwad.sdk.core.network.InterfaceC15095k;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1155ip.direct.C15368a;
import com.kwad.sdk.service.ServiceProvider;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Random;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.b.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15080d implements InterfaceC15078b {
    private static String aUA = "";
    private static boolean aUu = true;
    public static double aUv = 1.0d;
    private static volatile boolean aUz = false;
    private long aUw = -1;
    private long aUx = -1;
    private long aUy = -1;
    private C15094j aUB = new C15094j();

    /* JADX INFO: renamed from: aF */
    private static boolean m68608aF(long j) {
        return j != -1;
    }

    /* JADX INFO: renamed from: aI */
    private static boolean m68611aI(long j) {
        return j >= 50;
    }

    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: ey */
    public final /* synthetic */ InterfaceC15078b mo68596ey(int i) {
        return m68615eC(1);
    }

    public C15080d() {
        aUv = new Random().nextDouble();
    }

    /* JADX INFO: renamed from: eY */
    private static void m68617eY(String str) {
        if (aUu) {
            C14994c.m68247d("NetworkMonitorRecorder", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: eZ, reason: merged with bridge method [inline-methods] */
    public C15080d mo68590eT(String str) {
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        this.aUB.url = str;
        if (str.contains("?")) {
            String[] strArrSplit = str.split("\\?");
            if (strArrSplit.length > 0) {
                str = strArrSplit[0];
            }
        }
        if (!TextUtils.isEmpty(str)) {
            m68617eY("url:" + str);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: fa, reason: merged with bridge method [inline-methods] */
    public C15080d mo68591eU(String str) {
        try {
            this.aUB.host = Uri.parse(str).getHost();
            m68617eY("host:" + this.aUB.host);
        } catch (Exception e) {
            C14994c.m68249e("NetworkMonitorRecorder", Log.getStackTraceString(e));
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: eB, reason: merged with bridge method [inline-methods] */
    public C15080d mo68595ex(int i) {
        this.aUB.httpCode = i;
        m68617eY("http_code:" + i);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: fb, reason: merged with bridge method [inline-methods] */
    public C15080d mo68592eV(String str) {
        this.aUB.errorMsg = str;
        m68617eY(str);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: fc, reason: merged with bridge method [inline-methods] */
    public C15080d mo68593eW(String str) {
        this.aUB.aTv = str;
        m68617eY("reqType:" + str);
        m68623fe(C15368a.m70057Rg());
        m68606ML();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: ME, reason: merged with bridge method [inline-methods] */
    public C15080d mo68584Mw() {
        this.aUB.aTF = SystemClock.elapsedRealtime();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: MF, reason: merged with bridge method [inline-methods] */
    public C15080d mo68585Mx() {
        this.aUx = SystemClock.elapsedRealtime();
        m68617eY("this.responseReceiveTime:" + this.aUx);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: aG, reason: merged with bridge method [inline-methods] */
    public C15080d mo68588aE(long j) {
        this.aUB.aTL = j;
        m68617eY("responseSize:" + j);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: MG, reason: merged with bridge method [inline-methods] */
    public C15080d mo68586My() {
        if (m68608aF(this.aUw) && m68608aF(this.aUx)) {
            this.aUB.aTM = this.aUx - this.aUw;
            m68617eY("info.waiting_response_cost:" + this.aUB.aTM);
        }
        return this;
    }

    /* JADX INFO: renamed from: aH */
    private C15080d m68610aH(long j) {
        this.aUB.aTN = j;
        m68617eY("totalCost:" + j);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: fd, reason: merged with bridge method [inline-methods] */
    public C15080d mo68594eX(String str) {
        this.aUB.aTP = str;
        m68617eY("requestId:" + str);
        return this;
    }

    /* JADX INFO: renamed from: eC */
    private C15080d m68615eC(int i) {
        this.aUB.aTQ = i;
        m68617eY("hasData:" + i);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: eD, reason: merged with bridge method [inline-methods] */
    public C15080d mo68597ez(int i) {
        this.aUB.result = i;
        m68617eY("result:" + i);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: MH, reason: merged with bridge method [inline-methods] */
    public C15080d mo68587Mz() {
        if (m68608aF(this.aUB.aTF)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.aUw = jElapsedRealtime;
            C15094j c15094j = this.aUB;
            c15094j.aTz = jElapsedRealtime - c15094j.aTF;
            if (m68608aF(c15094j.aTx)) {
                C15094j c15094j2 = this.aUB;
                c15094j2.aTy = c15094j2.aTz - c15094j2.aTx;
            }
            m68617eY("info.request_create_cost:" + this.aUB.aTz);
            m68617eY("info.requestAddParamsCost:" + this.aUB.aTy);
        }
        return this;
    }

    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: MA */
    public final InterfaceC15078b mo68581MA() {
        if (m68608aF(this.aUB.aTF)) {
            this.aUB.aTx = SystemClock.elapsedRealtime() - this.aUB.aTF;
            m68617eY("info.request_prepare_cost:" + this.aUB.aTx);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: MI, reason: merged with bridge method [inline-methods] */
    public C15080d mo68582MB() {
        if (m68608aF(this.aUx)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.aUy = jElapsedRealtime;
            this.aUB.aTK = jElapsedRealtime - this.aUx;
            m68617eY("info.response_parse_cost:" + this.aUB.aTK);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: MJ, reason: merged with bridge method [inline-methods] */
    public C15080d mo68583MC() {
        if (m68608aF(this.aUy)) {
            this.aUB.aTR = SystemClock.elapsedRealtime() - this.aUy;
            m68605MK();
            m68617eY("info.response_done_cost:" + this.aUB.aTR);
        }
        return this;
    }

    /* JADX INFO: renamed from: MK */
    private void m68605MK() {
        C15094j c15094j = this.aUB;
        if (c15094j == null || c15094j.aTQ != 1 || m68611aI(c15094j.aTR)) {
            return;
        }
        this.aUB.aTR = -1L;
    }

    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    /* JADX INFO: renamed from: eA */
    public final InterfaceC15078b mo68589eA(int i) {
        C15094j c15094j = this.aUB;
        c15094j.aTT = i;
        if (i != 0) {
            c15094j.aTw = 1;
        }
        return this;
    }

    /* JADX INFO: renamed from: fe */
    private C15080d m68623fe(String str) {
        this.aUB.aTS = str;
        return this;
    }

    /* JADX INFO: renamed from: ML */
    private C15080d m68606ML() {
        this.aUB.aTU = (int) C15368a.m70058Rh();
        this.aUB.aTV = (int) C15368a.m70059Ri();
        this.aUB.aTW = (int) C15368a.m70060Rj();
        return this;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m68613c(@NonNull C15089i c15089i) {
        if (TextUtils.isEmpty(c15089i.url)) {
            return true;
        }
        String lowerCase = c15089i.url.toLowerCase();
        return lowerCase.contains(BizErrorBuilder._TARGET) || lowerCase.contains(AtomString.ATOM_EXT_test) || lowerCase.contains("staging");
    }

    @Override // com.kwad.sdk.core.network.p1122b.InterfaceC15078b
    public final void report() {
        if (m68613c((C15089i) this.aUB)) {
            return;
        }
        if (this.aUB.httpCode != 200) {
            m68607MM();
            return;
        }
        long jElapsedRealtime = m68608aF(this.aUB.aTF) ? SystemClock.elapsedRealtime() - this.aUB.aTF : -1L;
        m68610aH(jElapsedRealtime);
        if (jElapsedRealtime > 30000 || jElapsedRealtime <= -1) {
            return;
        }
        InterfaceC15095k interfaceC15095k = (InterfaceC15095k) ServiceProvider.get(InterfaceC15095k.class);
        if (interfaceC15095k != null) {
            interfaceC15095k.mo68669a(this.aUB);
        }
        m68617eY("report normal" + this.aUB.toString());
    }

    /* JADX INFO: renamed from: MM */
    private void m68607MM() {
        C15089i c15089iM68612c = m68612c(this.aUB);
        InterfaceC15095k interfaceC15095k = (InterfaceC15095k) ServiceProvider.get(InterfaceC15095k.class);
        if (interfaceC15095k != null) {
            interfaceC15095k.mo68668a(c15089iM68612c);
        }
        C14994c.m68247d("NetworkMonitorRecorder", "reportError" + c15089iM68612c.toJson().toString());
    }

    /* JADX INFO: renamed from: c */
    private static C15089i m68612c(C15094j c15094j) {
        C15089i c15089i = new C15089i();
        c15089i.errorMsg = c15094j.errorMsg;
        c15089i.host = c15094j.host;
        c15089i.httpCode = c15094j.httpCode;
        c15089i.aTv = c15094j.aTv;
        c15089i.url = c15094j.url;
        c15089i.aTw = c15094j.aTw;
        return c15089i;
    }
}
