package com.byazt.p658so;

import android.content.Context;
import android.view.View;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.p271az.C7088k;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p698uh.AbstractC10217vf;
import com.byazt.p698uh.C10216t;
import com.byazt.p759wz.AbstractC10633vf;
import com.byazt.p817zn.C11136po;
import com.byazt.swg.C10068vf;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.so.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1071, 16})
public class C9957vf extends AbstractC10217vf {

    /* JADX INFO: renamed from: i */
    public C9955a f44836i = new C9955a();

    /* JADX INFO: renamed from: com.byazt.so.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo29626vf(View view, int i);
    }

    @Override // com.byazt.p698uh.AbstractC10217vf
    /* JADX INFO: renamed from: vf */
    public int mo36836vf(Map<String, Object> map, C10216t c10216t) {
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public void m48082vf(int i) {
        this.f44836i.m48037a(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m48092vf(Map<String, Object> map) {
        this.f44836i.m48060vf(map);
    }

    /* JADX INFO: renamed from: vf */
    public void m48091vf(String str) {
        this.f44836i.m48059vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m48093vf(boolean z) {
        this.f44836i.m48061vf(z);
    }

    /* JADX INFO: renamed from: vf */
    public void m48085vf(C7088k c7088k) {
        this.f46204vf = c7088k;
        this.f44836i.m48053vf(c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public void m48084vf(Context context) {
        this.f46201a = context;
        this.f44836i.m48052vf(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m48087vf(InterfaceC8941t interfaceC8941t) {
        this.f44836i.m48055vf(interfaceC8941t);
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC8941t m48081vf() {
        return this.f44836i.m48062w();
    }

    /* JADX INFO: renamed from: a */
    public void m48076a(boolean z) {
        this.f44836i.m48040dt(z);
    }

    /* JADX INFO: renamed from: vf */
    public void m48090vf(Object obj) {
        this.f44836i.m48058vf(obj);
    }

    /* JADX INFO: renamed from: t */
    public void m48080t(boolean z) {
        this.f44836i.m48048t(z);
    }

    /* JADX INFO: renamed from: vf */
    public void m48089vf(C10068vf c10068vf) {
        this.f44836i.m48057vf(c10068vf);
    }

    /* JADX INFO: renamed from: dt */
    public void m48078dt(boolean z) {
        this.f44836i.m48038a(z);
    }

    /* JADX INFO: renamed from: vf */
    public void m48088vf(vf vfVar) {
        this.f44836i.m48056vf(vfVar);
    }

    /* JADX INFO: renamed from: a */
    public void m48075a(int i) {
        if (this.f44836i.m48041dt()) {
            this.f44836i.m48050vf(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48083vf(long j) {
        this.f44836i.m48051vf(j);
    }

    /* JADX INFO: renamed from: vf */
    public void m48086vf(InterfaceC7747a interfaceC7747a) {
        this.f44836i.m48054vf(interfaceC7747a);
    }

    /* JADX INFO: renamed from: a */
    public C9955a m48074a() {
        return this.f44836i;
    }

    /* JADX INFO: renamed from: t */
    public void m48079t() {
        if (this.f44836i.m48039a() && this.f44836i.m48041dt()) {
            InterfaceC8941t interfaceC8941tM48062w = this.f44836i.m48062w();
            if (interfaceC8941tM48062w instanceof AbstractC10633vf) {
                ((AbstractC10633vf) interfaceC8941tM48062w).mo51826w(true);
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m48077dt() {
        if (this.f44836i.m48041dt()) {
            C10068vf c10068vfM48044i = this.f44836i.m48044i();
            if (!C11136po.m54540t(this.f46204vf) || c10068vfM48044i == null) {
                return;
            }
            c10068vfM48044i.m49039a();
        }
    }
}
