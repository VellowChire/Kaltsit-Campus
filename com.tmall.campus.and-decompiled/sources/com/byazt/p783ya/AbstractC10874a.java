package com.byazt.p783ya;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.byazt.p291bw.C7303vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p540nf.InterfaceC9135t;
import com.byazt.p551nt.C9223cp;
import com.byazt.p551nt.C9248ww;
import com.byazt.p567om.C9313a;
import com.byazt.p567om.C9318vf;
import com.byazt.p622rc.C9716vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.AbstractC10174z;
import com.byazt.vog.C10348a;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.byazt.ya.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 189, 63})
public abstract class AbstractC10874a {

    /* JADX INFO: renamed from: a */
    public final Set<String> f49449a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: dt */
    public boolean f49450dt = false;

    /* JADX INFO: renamed from: t */
    public boolean f49451t = false;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9135t f49452vf;

    /* JADX INFO: renamed from: a */
    public abstract String mo53051a();

    /* JADX INFO: renamed from: t */
    public abstract String mo53053t();

    /* JADX INFO: renamed from: vf */
    public abstract Map<String, Object> mo53054vf();

    /* JADX INFO: renamed from: dt */
    public void m53052dt() {
        m53047a((AbstractC10174z) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m53055vf(AbstractC10174z abstractC10174z) {
        this.f49450dt = true;
        m53047a(abstractC10174z);
    }

    /* JADX INFO: renamed from: vf */
    public void m53056vf(AbstractC10174z abstractC10174z, InterfaceC9135t interfaceC9135t) {
        this.f49452vf = interfaceC9135t;
        this.f49450dt = true;
        m53047a(abstractC10174z);
    }

    /* JADX INFO: renamed from: a */
    private void m53047a(AbstractC10174z abstractC10174z) {
        C9716vf c9716vfM41519vf = C8155a.m36855a().m41519vf(mo53051a());
        if (abstractC10174z == null && c9716vfM41519vf == null && !MediationConstant.ADN_PANGLE.equals(mo53051a())) {
            return;
        }
        m53048t(abstractC10174z);
    }

    /* JADX INFO: renamed from: t */
    private synchronized void m53048t(AbstractC10174z abstractC10174z) {
        try {
            if (this.f49450dt || !C9318vf.m44024t(mo53051a(), this.f49451t)) {
                String strMo53053t = mo53053t();
                if (!TextUtils.isEmpty(strMo53053t)) {
                    throw new Exception("adn init ".concat(String.valueOf(strMo53053t)));
                }
                Map<String, Object> mapMo53054vf = mo53054vf();
                if (mapMo53054vf == null) {
                    throw new Exception("adn init getConfig() is null");
                }
                mapMo53054vf.put(MediationConstant.EXTRA_ADN_NAME, mo53051a());
                mapMo53054vf.put("q_x_c", Integer.valueOf(C10348a.m50529vf().m50532dt()));
                mapMo53054vf.put("wf_q_x_c", Integer.valueOf(C10348a.m50529vf().m50533i()));
                InterfaceC9133dt interfaceC9133dtM44001vf = C9313a.m43996vf().m44001vf(mo53051a(), abstractC10174z);
                if (interfaceC9133dtM44001vf == null) {
                    throw new Exception("configuration is null");
                }
                m53050vf(interfaceC9133dtM44001vf, mapMo53054vf);
                if (!this.f49450dt) {
                    C9318vf.m44020a(mo53051a(), this.f49451t);
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            C9318vf.m44028vf(mo53051a(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, th.toString()));
        }
    }

    /* JADX INFO: renamed from: vf */
    private synchronized void m53050vf(InterfaceC9133dt interfaceC9133dt, Map<String, Object> map) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        C8651a.m40009vf("TMe", "--==--time: start " + mo53051a());
        interfaceC9133dt.initAdn(C8155a.getContext(), map, new InterfaceC9135t() { // from class: com.byazt.ya.a.1
            @Override // com.byazt.p540nf.InterfaceC9135t
            /* JADX INFO: renamed from: vf */
            public void mo35061vf() {
                if (AbstractC10874a.this.f49452vf != null) {
                    AbstractC10874a.this.f49452vf.mo35061vf();
                }
                if (TextUtils.equals(AbstractC10874a.this.mo53051a(), MediationConstant.ADN_PANGLE)) {
                    C9223cp.m43490vf();
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                C8651a.m40009vf("TMe", "--==--time: " + AbstractC10874a.this.mo53051a() + ", ----==----- " + jElapsedRealtime2);
                if (!AbstractC10874a.this.f49449a.contains(AbstractC10874a.this.mo53051a())) {
                    AbstractC10874a.this.f49449a.add(AbstractC10874a.this.mo53051a());
                    C9248ww.m43634vf(AbstractC10874a.this.mo53051a(), jElapsedRealtime2);
                }
                C9318vf.m44028vf(AbstractC10874a.this.mo53051a(), (Pair<Boolean, String>) new Pair(Boolean.TRUE, ""));
            }

            @Override // com.byazt.p540nf.InterfaceC9135t
            /* JADX INFO: renamed from: vf */
            public void mo35062vf(@NonNull C7303vf c7303vf) {
                if (AbstractC10874a.this.f49452vf != null) {
                    AbstractC10874a.this.f49452vf.mo35062vf(c7303vf);
                }
                if (c7303vf != null) {
                    C9318vf.m44028vf(AbstractC10874a.this.mo53051a(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, "errorCode = " + c7303vf.f30746vf + " errorMessage = " + c7303vf.f30742a));
                }
            }
        });
    }
}
