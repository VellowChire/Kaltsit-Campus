package com.smartdigimkt.p1321f;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.smartdigimkt.p1327g.C17889o;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.EnumC17875c;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1339i.C18030i;
import com.smartdigimkt.p1339i.RunnableC18026e;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1345j.AbstractC18088b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.api.IExHandlerBaseAd;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.f.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C17840v extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC18074c baseAdContent;
        String action = intent.getAction();
        if (("android.intent.action.PACKAGE_ADDED".equals(action) || "android.intent.action.PACKAGE_REPLACED".equals(action)) && intent.getData() != null) {
            String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
            C17839u c17839uM76803a = C17839u.m76803a(context);
            ConcurrentHashMap concurrentHashMap = c17839uM76803a.f65993j;
            if (concurrentHashMap != null) {
                concurrentHashMap.size();
            }
            ConcurrentHashMap concurrentHashMap2 = c17839uM76803a.f65990g;
            if (concurrentHashMap2 != null) {
                concurrentHashMap2.size();
            }
            try {
                ConcurrentHashMap concurrentHashMap3 = c17839uM76803a.f65993j;
                if (concurrentHashMap3 != null && concurrentHashMap3.containsKey(schemeSpecificPart)) {
                    AbstractC18074c abstractC18074c = (AbstractC18074c) c17839uM76803a.f65993j.remove(schemeSpecificPart);
                    c17839uM76803a.m76805a();
                    if (abstractC18074c != null) {
                        String str = abstractC18074c.f66765a;
                        C17889o c17889o = c17839uM76803a.f65998o;
                        if (c17889o != null) {
                            c17889o.m76852a(str);
                        }
                        AbstractC19029h.m77934a(abstractC18074c.f66792x, abstractC18074c.f66765a, abstractC18074c.f66779k, 5, (String) null, 0L, 0L, abstractC18074c, 0, 0L);
                    }
                }
            } catch (Throwable unused) {
            }
            try {
                CopyOnWriteArrayList copyOnWriteArrayList = c17839uM76803a.f65994k;
                if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                    for (IExHandlerBaseAd.DataFetchListener dataFetchListener : c17839uM76803a.f65994k) {
                        if (dataFetchListener != null && (baseAdContent = dataFetchListener.getBaseAdContent()) != null && TextUtils.equals(baseAdContent.f66781m, schemeSpecificPart)) {
                            dataFetchListener.onStatusChanged(2, AbstractC18088b.m77171a(C19229g.m78213f().m78225d(), EnumC17875c.INSTALLED));
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
            try {
                if (c17839uM76803a.f65990g.containsKey(schemeSpecificPart)) {
                    C17892r c17892r = (C17892r) c17839uM76803a.f65990g.remove(schemeSpecificPart);
                    c17839uM76803a.m76805a();
                    if (c17892r == null) {
                        return;
                    }
                    AbstractC18074c abstractC18074c2 = c17892r.f66147j;
                    if (abstractC18074c2 != null) {
                        abstractC18074c2.f66746H = 2;
                    }
                    c17892r.f66156s = EnumC17875c.INSTALLED;
                    c17839uM76803a.m76816e(c17892r);
                    if (c17839uM76803a.f65991h == null) {
                        c17839uM76803a.f65991h = new ConcurrentHashMap();
                    }
                    c17839uM76803a.f65991h.put(c17892r.f66152o, c17892r);
                    ConcurrentHashMap concurrentHashMap4 = c17839uM76803a.f65989f;
                    if (concurrentHashMap4 != null) {
                        concurrentHashMap4.remove(c17892r.f66152o);
                    }
                    C18030i c18030iM77030a = C18030i.m77030a(c17839uM76803a.f65984a);
                    c18030iM77030a.getClass();
                    C19202e.m78157a().m78162a(new RunnableC18026e(c18030iM77030a, c17892r));
                    C17889o c17889o2 = c17839uM76803a.f65998o;
                    if (c17889o2 != null) {
                        c17889o2.m76851a(c17892r, "at_offer_action_4");
                    }
                    AbstractC19029h.m77934a(c17892r.f66138a, c17892r.f66143f, c17892r.f66139b, 5, (String) null, 0L, 0L, c17892r.f66147j, 0, 0L);
                    if (c17892r.f66137G != 1) {
                        String str2 = c17892r.f66138a;
                        C18016a c18016a = c17892r.f66148k;
                        String str3 = c17892r.f66157t;
                        String str4 = c17892r.f66159v;
                        String str5 = c17892r.f66158u;
                        AbstractC18074c abstractC18074c3 = c17892r.f66147j;
                        String str6 = abstractC18074c3 instanceof AbstractC18079h ? ((AbstractC18079h) abstractC18074c3).f67010o0 : "";
                        String str7 = c17892r.f66143f;
                        String str8 = c17892r.f66142e;
                        long jCurrentTimeMillis = c17892r.f66132B > 0 ? System.currentTimeMillis() - c17892r.f66132B : 0L;
                        C18240c c18240c = new C18240c(null, null);
                        c18240c.f67763a = "1004713";
                        c18240c.f67764b = str2;
                        c18240c.f67765c = str3;
                        c18240c.m77297a(c18016a);
                        c18240c.f67774l = str4;
                        c18240c.f67775m = str5;
                        c18240c.f67776n = str6;
                        c18240c.f67777o = str7;
                        c18240c.f67778p = str8;
                        c18240c.f67779q = String.valueOf(jCurrentTimeMillis);
                        c18240c.f67780r = String.valueOf(1);
                        c18240c.f67781s = String.valueOf(1);
                        AbstractC19029h.m77931a(c18240c);
                        c17892r.f66137G = 1;
                    }
                    c17839uM76803a.m76817f(c17892r);
                    c17839uM76803a.m76812b(c17892r, 1);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
