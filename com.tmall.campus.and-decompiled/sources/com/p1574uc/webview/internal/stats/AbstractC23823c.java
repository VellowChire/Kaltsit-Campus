package com.p1574uc.webview.internal.stats;

import com.alipay.sdk.p048m.p087u.C3781i;
import com.p1574uc.webview.base.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.uc.webview.internal.stats.c */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC23823c {

    /* JADX INFO: renamed from: b */
    private static final Random f74838b = new Random();

    /* JADX INFO: renamed from: a */
    protected int f74839a;

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.c$a */
    /* JADX INFO: compiled from: U4Source */
    public interface a {
        /* JADX INFO: renamed from: a */
        AbstractC23823c mo82339a(Map<String, String> map);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo82326a(AbstractC23823c abstractC23823c) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public abstract C23828h mo82327b();

    /* JADX INFO: renamed from: b */
    public void mo82328b(AbstractC23823c abstractC23823c) {
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo82329c();

    /* JADX INFO: renamed from: d */
    public abstract int mo82330d();

    /* JADX INFO: renamed from: e */
    public abstract Map<String, String> mo82331e();

    /* JADX INFO: renamed from: f */
    public abstract AbstractC23823c mo82332f();

    /* JADX INFO: renamed from: h */
    public boolean mo82334h() {
        return true;
    }

    /* JADX INFO: renamed from: j */
    public abstract String mo82336j();

    /* JADX INFO: renamed from: k */
    public abstract void mo82337k();

    /* JADX INFO: renamed from: g */
    public final String m82333g() {
        return mo82327b().f74846a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        if (r2 > 50000) goto L18;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m82335i() {
        C23828h c23828hMo82327b = mo82327b();
        if (mo82334h()) {
            C23828h c23828hMo82327b2 = mo82327b();
            if (c23828hMo82327b2.size() <= 50 && c23828hMo82327b2.size() * mo82330d() <= 10000) {
                if (c23828hMo82327b2.size() > 7) {
                    Iterator<AbstractC23823c> it = c23828hMo82327b2.iterator();
                    int iMo82329c = 0;
                    while (it.hasNext()) {
                        iMo82329c += it.next().mo82329c();
                    }
                }
            }
            mo82336j();
            Log.m81514b();
            return;
        }
        if (!c23828hMo82327b.isEmpty()) {
            for (AbstractC23823c abstractC23823c : c23828hMo82327b) {
                if (abstractC23823c.mo82326a(this)) {
                    abstractC23823c.mo82328b(this);
                    toString();
                    Log.m81514b();
                    return;
                }
            }
        }
        c23828hMo82327b.add(this);
    }

    /* JADX INFO: renamed from: l */
    public final void m82338l() {
        StatsManager.m82297a(mo82332f());
        mo82337k();
    }

    /* JADX INFO: renamed from: a */
    public static String m82325a(String str, Map map) {
        if (map == null || map.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(map.size() * 16);
        if (str.isEmpty()) {
            sb.append(str);
            sb.append(ResponseProtocolType.COMMENT);
        }
        sb.append("{");
        for (Object obj : map.keySet()) {
            sb.append(obj);
            sb.append(ResponseProtocolType.COMMENT);
            sb.append(map.get(obj));
            sb.append(", ");
        }
        sb.setLength(sb.length() - 2);
        sb.append(C3781i.f5608d);
        return sb.toString();
    }
}
