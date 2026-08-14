package com.meishu.sdk.platform.p1179ms.splash;

import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.utils.C16114r;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.platform.p1179ms.splash.ShakeUtil;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.c */
/* JADX INFO: compiled from: ShakeBean.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16512c {

    /* JADX INFO: renamed from: a */
    public int f61447a;

    /* JADX INFO: renamed from: b */
    public ShakeUtil.InterfaceC16509c f61448b;

    /* JADX INFO: renamed from: c */
    public int f61449c;

    /* JADX INFO: renamed from: d */
    public int f61450d;

    /* JADX INFO: renamed from: e */
    public int f61451e;

    /* JADX INFO: renamed from: f */
    public int f61452f;

    /* JADX INFO: renamed from: g */
    public boolean f61453g;

    /* JADX INFO: renamed from: i */
    public String f61455i;

    /* JADX INFO: renamed from: j */
    public long f61456j;

    /* JADX INFO: renamed from: k */
    public MeishuAdInfo.DClickData f61457k;

    /* JADX INFO: renamed from: l */
    public int f61458l;

    /* JADX INFO: renamed from: o */
    public int f61461o;

    /* JADX INFO: renamed from: p */
    public double f61462p;

    /* JADX INFO: renamed from: q */
    public double f61463q;

    /* JADX INFO: renamed from: r */
    public boolean f61464r;

    /* JADX INFO: renamed from: s */
    public boolean f61465s;

    /* JADX INFO: renamed from: t */
    public boolean f61466t;

    /* JADX INFO: renamed from: u */
    public long f61467u;

    /* JADX INFO: renamed from: h */
    public int f61454h = 1;

    /* JADX INFO: renamed from: m */
    public int f61459m = 1;

    /* JADX INFO: renamed from: n */
    public int f61460n = 1;

    /* JADX INFO: renamed from: a */
    public boolean m72297a() {
        if (this.f61464r) {
            return System.currentTimeMillis() - C16114r.m71956a().m71958a("last_dynamic_time", 0L) > ((long) (this.f61458l * 1000));
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m72298b() {
        MeishuAdInfo.DClickData dClickData;
        try {
            C16127v0.a aVar = C16127v0.f60328a.get(this.f61455i + this.f61456j);
            if ((aVar == null || !aVar.f60332b) && (dClickData = this.f61457k) != null) {
                int power = dClickData.getPower();
                int ptime = this.f61457k.getPtime();
                if (ptime <= 0 || power >= this.f61450d) {
                    return;
                }
                this.f61458l = ptime;
                this.f61464r = true;
                if (power < 1 || power > 100) {
                    return;
                }
                this.f61461o = power;
                double d = (((double) power) * 45.0d) / 100.0d;
                this.f61462p = d;
                if (d < 2.0d) {
                    this.f61462p = 2.0d;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m72299c() {
        this.f61460n++;
    }
}
