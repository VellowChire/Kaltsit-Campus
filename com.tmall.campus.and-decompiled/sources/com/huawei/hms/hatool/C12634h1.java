package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.huawei.hms.hatool.h1 */
/* JADX INFO: loaded from: classes5.dex */
public class C12634h1 {

    /* JADX INFO: renamed from: a */
    public String f53306a;

    /* JADX INFO: renamed from: b */
    public C12647m f53307b;

    public C12634h1(String str) {
        this.f53306a = str;
        this.f53307b = new C12647m(str);
        C12635i.m56831c().m56835a(this.f53306a, this.f53307b);
    }

    /* JADX INFO: renamed from: a */
    public void m56824a(int i) {
        C12672y.m57050a("hmsSdk", "HiAnalyticsInstance.onReport() is execute.TAG: %s,TYPE: %d", this.f53306a, Integer.valueOf(i));
        C12631g1.m56807a().m56811a(this.f53306a, i);
    }

    /* JADX INFO: renamed from: a */
    public void m56825a(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        C12672y.m57050a("hmsSdk", "HiAnalyticsInstance.onEvent(int type, String eventId, Map<String, String> mapValue) is execute.TAG: %s,TYPE: %d", this.f53306a, Integer.valueOf(i));
        if (C12657q0.m56973a(str) || !m56830c(i)) {
            C12672y.m57059e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f53306a + ", TYPE: " + i);
            return;
        }
        if (!C12657q0.m56976a(linkedHashMap)) {
            C12672y.m57059e("hmsSdk", "onEvent() parameter mapValue will be cleared.TAG: " + this.f53306a + ", TYPE: " + i);
            linkedHashMap = null;
        }
        C12631g1.m56807a().m56812a(this.f53306a, i, str, linkedHashMap);
    }

    /* JADX INFO: renamed from: a */
    public void m56826a(Context context, String str, String str2) {
        C12672y.m57055c("hmsSdk", "HiAnalyticsInstance.onEvent(eventId, mapValue) is execute.TAG : " + this.f53306a);
        if (context == null) {
            C12672y.m57059e("hmsSdk", "context is null in onevent ");
            return;
        }
        if (C12657q0.m56973a(str) || !m56830c(0)) {
            C12672y.m57059e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f53306a);
            return;
        }
        if (!C12657q0.m56974a("value", str2, 65536)) {
            C12672y.m57059e("hmsSdk", "onEvent() parameter VALUE is overlong, content will be cleared.TAG: " + this.f53306a);
            str2 = "";
        }
        C12631g1.m56807a().m56813a(this.f53306a, context, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m56827a(C12641k c12641k) {
        C12672y.m57055c("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf() is executed.TAG : " + this.f53306a);
        if (c12641k != null) {
            this.f53307b.m56931a(c12641k);
        } else {
            C12672y.m57059e("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf(): config for maint is null!");
            this.f53307b.m56931a((C12641k) null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C12641k m56828b(int i) {
        if (i == 0) {
            return this.f53307b.m56934c();
        }
        if (i == 1) {
            return this.f53307b.m56932b();
        }
        if (i == 2) {
            return this.f53307b.m56935d();
        }
        if (i != 3) {
            return null;
        }
        return this.f53307b.m56929a();
    }

    /* JADX INFO: renamed from: b */
    public void m56829b(C12641k c12641k) {
        C12672y.m57055c("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf() is executed.TAG: " + this.f53306a);
        if (c12641k != null) {
            this.f53307b.m56933b(c12641k);
        } else {
            this.f53307b.m56933b(null);
            C12672y.m57059e("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf(): config for oper is null!");
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m56830c(int i) {
        String str;
        if (i != 2) {
            C12641k c12641kM56828b = m56828b(i);
            if (c12641kM56828b != null && !TextUtils.isEmpty(c12641kM56828b.m56880h())) {
                return true;
            }
            str = "verifyURL(): URL check failed. type: " + i;
        } else {
            if ("_default_config_tag".equals(this.f53306a)) {
                return true;
            }
            str = "verifyURL(): type: preins. Only default config can report Pre-install data.";
        }
        C12672y.m57059e("hmsSdk", str);
        return false;
    }
}
