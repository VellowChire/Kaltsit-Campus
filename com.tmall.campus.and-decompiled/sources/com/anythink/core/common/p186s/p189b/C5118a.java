package com.anythink.core.common.p186s.p189b;

import com.anythink.core.common.p186s.C5117b;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.s.b.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5118a {

    /* JADX INFO: renamed from: a */
    private final C5120c f17171a;

    /* JADX INFO: renamed from: b */
    private final C5123f f17172b;

    /* JADX INFO: renamed from: c */
    private boolean f17173c;

    public C5118a(C5120c c5120c, C5123f c5123f) {
        this.f17171a = c5120c;
        this.f17172b = c5123f;
    }

    /* JADX INFO: renamed from: a */
    public final void m13833a() {
        if (this.f17173c) {
            return;
        }
        C5120c c5120c = this.f17171a;
        if (c5120c == null || !c5120c.m13836c()) {
            this.f17173c = true;
            C5123f c5123f = this.f17172b;
            if (c5123f == null || this.f17171a == null) {
                return;
            }
            Map<String, Object> mapMo13602a = c5123f.mo13602a();
            if (mapMo13602a == null || mapMo13602a.isEmpty()) {
                this.f17171a.m13837d();
                return;
            }
            for (String str : mapMo13602a.keySet()) {
                C5117b.m13825a();
                if ((!C5117b.m13827a(str)) && !this.f17171a.mo13607a(str)) {
                    this.f17171a.mo13603a(str, mapMo13602a.get(str));
                }
            }
            this.f17171a.m13837d();
            this.f17172b.mo13609b();
        }
    }
}
