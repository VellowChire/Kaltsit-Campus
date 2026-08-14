package com.meishu.sdk.platform.p1179ms.splash;

import com.meishu.sdk.core.safe.RunnableC16036l;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.f */
/* JADX INFO: compiled from: ShakeUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16515f extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ShakeUtil f61473a;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.f$a */
    /* JADX INFO: compiled from: ShakeUtil.java */
    public class a implements Comparator<C16512c> {
        public a(C16515f c16515f) {
        }

        @Override // java.util.Comparator
        public int compare(C16512c c16512c, C16512c c16512c2) {
            return c16512c2.f61449c - c16512c.f61449c;
        }
    }

    public C16515f(ShakeUtil shakeUtil) {
        this.f61473a = shakeUtil;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        List<C16512c> list = this.f61473a.f61413g;
        if (list == null || list.size() <= 0) {
            this.f61473a.m72279a();
            return;
        }
        Collections.sort(this.f61473a.f61413g, new a(this));
        for (int i = 0; i < this.f61473a.f61413g.size(); i++) {
            C16512c c16512c = this.f61473a.f61413g.get(i);
            if (c16512c != null && c16512c.f61453g) {
                c16512c.f61454h = 1;
                this.f61473a.f61410d = true;
            } else if (c16512c != null) {
                c16512c.f61454h = 2;
            }
        }
    }
}
