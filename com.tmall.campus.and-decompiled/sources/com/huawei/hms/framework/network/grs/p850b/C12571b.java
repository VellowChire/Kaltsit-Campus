package com.huawei.hms.framework.network.grs.p850b;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.local.model.C12606a;
import com.huawei.hms.framework.network.grs.p849a.C12566a;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.b.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12571b {

    /* JADX INFO: renamed from: a */
    private static Map<String, C12571b> f53150a = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: b */
    private AbstractC12570a f53151b;

    public C12571b(Context context, GrsBaseInfo grsBaseInfo, boolean z) {
        m56524a(context, z);
        f53150a.put(context.getPackageName() + grsBaseInfo.uniqueCode(), this);
    }

    /* JADX INFO: renamed from: a */
    public static C12571b m56519a(String str, GrsBaseInfo grsBaseInfo) {
        return f53150a.get(str + grsBaseInfo.uniqueCode());
    }

    /* JADX INFO: renamed from: a */
    public static void m56520a(Context context, GrsBaseInfo grsBaseInfo) {
        C12606a c12606aM56521a;
        C12571b c12571bM56519a = m56519a(context.getPackageName(), grsBaseInfo);
        if (c12571bM56519a == null || (c12606aM56521a = c12571bM56519a.m56521a()) == null) {
            return;
        }
        Logger.m56457i("LocalManagerProxy", "appGrs is not null and clear services.");
        c12606aM56521a.m56654a();
    }

    /* JADX INFO: renamed from: a */
    public C12606a m56521a() {
        return this.f53151b.m56507a();
    }

    /* JADX INFO: renamed from: a */
    public String m56522a(Context context, C12566a c12566a, GrsBaseInfo grsBaseInfo, String str, String str2, boolean z) {
        return this.f53151b.m56508a(context, c12566a, grsBaseInfo, str, str2, z);
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m56523a(Context context, C12566a c12566a, GrsBaseInfo grsBaseInfo, String str, boolean z) {
        return this.f53151b.m56510a(context, c12566a, grsBaseInfo, str, z);
    }

    /* JADX INFO: renamed from: a */
    public void m56524a(Context context, boolean z) {
        C12573d c12573d = new C12573d(context, z);
        this.f53151b = c12573d;
        if (c12573d.m56516c()) {
            return;
        }
        this.f53151b = new C12572c(context, z);
    }

    /* JADX INFO: renamed from: a */
    public void m56525a(GrsBaseInfo grsBaseInfo) {
        this.f53151b.m56511a(grsBaseInfo);
    }

    /* JADX INFO: renamed from: b */
    public Set<String> m56526b() {
        return this.f53151b.m56513b();
    }
}
