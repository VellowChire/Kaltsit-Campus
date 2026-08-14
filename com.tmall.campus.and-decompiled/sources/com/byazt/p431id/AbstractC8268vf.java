package com.byazt.p431id;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p768xi.AbstractC10730vf;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.id.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1458, 16})
public abstract class AbstractC8268vf {

    /* JADX INFO: renamed from: a */
    public AbstractC10730vf f36295a;

    /* JADX INFO: renamed from: vf */
    public boolean f36298vf = false;

    /* JADX INFO: renamed from: t */
    public int f36297t = 0;

    /* JADX INFO: renamed from: dt */
    public int f36296dt = 0;

    /* JADX INFO: renamed from: com.byazt.id.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo37711vf();
    }

    /* JADX INFO: renamed from: t */
    public final Integer m37709t() {
        try {
            return m37708dt();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return 1;
        }
    }

    /* JADX INFO: renamed from: dt */
    public Integer m37708dt() {
        return 1;
    }

    /* JADX INFO: renamed from: vf */
    public final void m37710vf(AbstractC10288t abstractC10288t, String str) {
        AbstractC10730vf abstractC10730vf = this.f36295a;
        if (abstractC10730vf != null) {
            abstractC10730vf.m52719vf(abstractC10288t, str, (Map<String, Object>) null);
        }
    }
}
