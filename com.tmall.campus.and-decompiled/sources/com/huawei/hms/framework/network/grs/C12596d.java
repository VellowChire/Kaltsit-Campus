package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.p849a.C12566a;
import com.huawei.hms.framework.network.grs.p849a.C12568c;
import com.huawei.hms.framework.network.grs.p851c.C12594m;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12596d {

    /* JADX INFO: renamed from: a */
    private static final String f53237a = "d";

    /* JADX INFO: renamed from: b */
    private static ExecutorService f53238b = ExecutorsUtils.newCachedThreadPool("GRS_GrsClient-Init");

    /* JADX INFO: renamed from: c */
    private GrsBaseInfo f53239c;

    /* JADX INFO: renamed from: d */
    private boolean f53240d;

    /* JADX INFO: renamed from: e */
    private final Object f53241e;

    /* JADX INFO: renamed from: f */
    private Context f53242f;

    /* JADX INFO: renamed from: g */
    private C12594m f53243g;

    /* JADX INFO: renamed from: h */
    private C12566a f53244h;

    /* JADX INFO: renamed from: i */
    private C12568c f53245i;

    /* JADX INFO: renamed from: j */
    private C12568c f53246j;

    /* JADX INFO: renamed from: k */
    private C12565a f53247k;

    /* JADX INFO: renamed from: l */
    private Future<Boolean> f53248l;

    public C12596d(Context context, GrsBaseInfo grsBaseInfo) {
        this.f53240d = false;
        Object obj = new Object();
        this.f53241e = obj;
        this.f53242f = context.getApplicationContext();
        m56617a(grsBaseInfo);
        if (this.f53240d) {
            return;
        }
        synchronized (obj) {
            try {
                if (!this.f53240d) {
                    GrsBaseInfo grsBaseInfo2 = this.f53239c;
                    this.f53248l = f53238b.submit(new CallableC12576c(this, this.f53242f, grsBaseInfo2, context));
                }
            } finally {
            }
        }
    }

    public C12596d(GrsBaseInfo grsBaseInfo) {
        this.f53240d = false;
        this.f53241e = new Object();
        m56617a(grsBaseInfo);
    }

    /* JADX INFO: renamed from: a */
    private void m56617a(GrsBaseInfo grsBaseInfo) {
        try {
            this.f53239c = grsBaseInfo.m87128clone();
        } catch (CloneNotSupportedException e) {
            Logger.m56462w(f53237a, "GrsClient catch CloneNotSupportedException", e);
            this.f53239c = grsBaseInfo.copy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m56619a(Map<String, ?> map) {
        if (map == null || map.isEmpty()) {
            Logger.m56459v(f53237a, "sp's content is empty.");
            return;
        }
        for (String str : map.keySet()) {
            if (str.endsWith("time")) {
                String strM56494a = this.f53245i.m56494a(str, "");
                long j = 0;
                if (!TextUtils.isEmpty(strM56494a) && strM56494a.matches("\\d+")) {
                    try {
                        j = Long.parseLong(strM56494a);
                    } catch (NumberFormatException e) {
                        Logger.m56462w(f53237a, "convert expire time from String to Long catch NumberFormatException.", e);
                    }
                }
                if (!m56620a(j)) {
                    Logger.m56457i(f53237a, "init interface auto clear some invalid sp's data.");
                    this.f53245i.m56496a(str.substring(0, str.length() - 4));
                    this.f53245i.m56496a(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m56620a(long j) {
        return System.currentTimeMillis() - j <= 604800000;
    }

    /* JADX INFO: renamed from: d */
    private boolean m56626d() {
        try {
            Future<Boolean> future = this.f53248l;
            if (future != null) {
                return future.get(10L, TimeUnit.SECONDS).booleanValue();
            }
            return false;
        } catch (InterruptedException e) {
            Logger.m56462w(f53237a, "init compute task interrupted.", e);
            return false;
        } catch (CancellationException unused) {
            Logger.m56457i(f53237a, "init compute task canceled.");
            return false;
        } catch (ExecutionException e2) {
            Logger.m56462w(f53237a, "init compute task failed.", e2);
            return false;
        } catch (TimeoutException unused2) {
            Logger.m56461w(f53237a, "init compute task timed out");
            return false;
        } catch (Exception e3) {
            Logger.m56462w(f53237a, "init compute task occur unknown Exception", e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m56628a(String str, String str2) {
        if (this.f53239c == null || str == null || str2 == null) {
            Logger.m56461w(f53237a, "invalid para!");
            return null;
        }
        if (m56626d()) {
            return this.f53247k.m56475a(str, str2, this.f53242f);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m56629a(String str) {
        if (this.f53239c != null && str != null) {
            return m56626d() ? this.f53247k.m56476a(str, this.f53242f) : new HashMap();
        }
        Logger.m56461w(f53237a, "invalid para!");
        return new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public void m56630a(String str, IQueryUrlsCallBack iQueryUrlsCallBack) {
        if (iQueryUrlsCallBack == null) {
            Logger.m56461w(f53237a, "IQueryUrlsCallBack is must not null for process continue.");
            return;
        }
        if (this.f53239c == null || str == null) {
            iQueryUrlsCallBack.onCallBackFail(-6);
        } else if (m56626d()) {
            this.f53247k.m56477a(str, iQueryUrlsCallBack, this.f53242f);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56631a(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack) {
        if (iQueryUrlCallBack == null) {
            Logger.m56461w(f53237a, "IQueryUrlCallBack is must not null for process continue.");
            return;
        }
        if (this.f53239c == null || str == null || str2 == null) {
            iQueryUrlCallBack.onCallBackFail(-6);
        } else if (m56626d()) {
            this.f53247k.m56478a(str, str2, iQueryUrlCallBack, this.f53242f);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m56632a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C12596d.class == obj.getClass() && (obj instanceof C12596d)) {
            return this.f53239c.compare(((C12596d) obj).f53239c);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m56633b() {
        if (m56626d()) {
            String grsParasKey = this.f53239c.getGrsParasKey(false, true, this.f53242f);
            this.f53245i.m56496a(grsParasKey);
            this.f53245i.m56496a(grsParasKey + "time");
            this.f53243g.m56608a(grsParasKey);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m56634c() {
        GrsBaseInfo grsBaseInfo;
        Context context;
        if (!m56626d() || (grsBaseInfo = this.f53239c) == null || (context = this.f53242f) == null) {
            return false;
        }
        this.f53244h.m56486a(grsBaseInfo, context);
        return true;
    }
}
