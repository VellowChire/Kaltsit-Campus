package com.smartdigimkt.dlpd;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.smartdigimkt.dlopt.activity.ApkConfirmDialogActivity;
import com.smartdigimkt.p1314e.RunnableC17730b;
import com.smartdigimkt.p1321f.C17839u;
import com.smartdigimkt.p1321f.C17842x;
import com.smartdigimkt.p1321f.RunnableC17827i;
import com.smartdigimkt.p1321f.RunnableC17828j;
import com.smartdigimkt.p1321f.RunnableC17832n;
import com.smartdigimkt.p1327g.C17889o;
import com.smartdigimkt.p1327g.C17890p;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.RunnableC17881g;
import com.smartdigimkt.p1327g.RunnableC17882h;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1345j.AbstractC18088b;
import com.smartdigimkt.p1345j.AbstractC18089c;
import com.smartdigimkt.p1345j.RunnableC18087a;
import com.smartdigimkt.p1379o3.InterfaceC18411a;
import com.smartdigimkt.p1379o3.InterfaceC18412b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.sdk.api.IDlHandler;
import com.smartdigimkt.sdk.api.IExHandlerBaseAd;
import com.smartdigimkt.sdk.api.SDMEventInterface;
import java.io.File;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class DlHandler implements IDlHandler {
    private ExHandlerBaseAd exHandlerBaseAd;

    private C17839u getApkDownloadManager() {
        return C17839u.m76803a(C19229g.m78213f().m78225d());
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public int checkDataFetchType(AbstractC18074c abstractC18074c, C18016a c18016a) {
        C17839u apkDownloadManager = getApkDownloadManager();
        apkDownloadManager.getClass();
        String strM78317a = AbstractC19246j.m78317a(abstractC18074c);
        synchronized (apkDownloadManager.f65985b) {
            for (int i = 0; i < apkDownloadManager.f65985b.size(); i++) {
                try {
                    C17892r c17892r = (C17892r) apkDownloadManager.f65985b.get(i);
                    if (c17892r != null && c17892r.f66152o.equals(strM78317a)) {
                        return 0;
                    }
                } finally {
                }
            }
            ConcurrentHashMap concurrentHashMap = apkDownloadManager.f65986c;
            if (concurrentHashMap != null && concurrentHashMap.containsKey(strM78317a)) {
                return 0;
            }
            ConcurrentHashMap concurrentHashMap2 = apkDownloadManager.f65987d;
            if (concurrentHashMap2 != null && concurrentHashMap2.containsKey(strM78317a)) {
                return 6;
            }
            ConcurrentHashMap concurrentHashMap3 = apkDownloadManager.f65989f;
            if ((concurrentHashMap3 == null || !concurrentHashMap3.containsKey(strM78317a)) && !apkDownloadManager.m76809a(strM78317a)) {
                return AbstractC18088b.m77173b(apkDownloadManager.f65984a, abstractC18074c.f66781m) ? 5 : 1;
            }
            return 4;
        }
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public void cleanExpiredInfo() {
        C17839u apkDownloadManager = getApkDownloadManager();
        C17889o c17889o = apkDownloadManager.f65998o;
        if (c17889o != null) {
            c17889o.f66123c.m78164b(new RunnableC17881g(c17889o, null));
            C17889o c17889o2 = apkDownloadManager.f65998o;
            c17889o2.getClass();
            c17889o2.f66123c.m78163a(new RunnableC17882h(c17889o2), (new Random().nextInt(SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH) + 60) * 1000, 13);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public SDMEventInterface createDataFetchListener(SDMEventInterface sDMEventInterface) {
        return new C17842x(sDMEventInterface);
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public void fillDataFetchStatus(Context context, AbstractC18074c abstractC18074c, C18016a c18016a) {
        if (TextUtils.equals(String.valueOf(c18016a.f66589b), "0") && !c18016a.f66608u) {
            if (!(abstractC18074c instanceof C18073b) || TextUtils.isEmpty(((C18073b) abstractC18074c).f66736u0)) {
                String strM78317a = AbstractC19246j.m78317a(abstractC18074c);
                String str = abstractC18074c.f66781m;
                if (!TextUtils.isEmpty(str) && AbstractC18088b.m77173b(context, str)) {
                    abstractC18074c.f66746H = 2;
                } else if (new File(AbstractC18089c.m77178a(strM78317a)).exists()) {
                    abstractC18074c.f66746H = 5;
                } else {
                    C19202e.m78157a().m78164b(new RunnableC18087a(context, strM78317a, abstractC18074c));
                }
            }
        }
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public void fillRequestDataForDl(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("apk_plugin", 1);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public IExHandlerBaseAd getBaseAdHandler() {
        if (this.exHandlerBaseAd == null) {
            this.exHandlerBaseAd = new ExHandlerBaseAd(getApkDownloadManager());
        }
        return this.exHandlerBaseAd;
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public void handleOfferClick(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, String str, String str2, Runnable runnable, InterfaceC18412b interfaceC18412b) {
        C17839u c17839uM76803a = C17839u.m76803a(context);
        c17839uM76803a.getClass();
        if (AbstractC18088b.m77173b(context, abstractC18074c.f66781m)) {
            AbstractC18088b.m77174c(context, abstractC18074c.f66781m);
            return;
        }
        C17889o c17889o = c17839uM76803a.f65998o;
        if (c17889o != null) {
            c17889o.f66123c.m78164b(new RunnableC17881g(c17889o, new RunnableC17832n(c17839uM76803a, context, c18016a, abstractC18074c, str, str2, runnable, interfaceC18412b)));
        }
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public void onAppForegroundStatusChanged(boolean z) {
        Handler handler;
        C17839u apkDownloadManager = getApkDownloadManager();
        ConcurrentHashMap concurrentHashMap = apkDownloadManager.f65991h;
        if (apkDownloadManager.f65998o == null || concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            return;
        }
        if (z) {
            C19202e.m78157a().m78165c(new RunnableC17827i(apkDownloadManager));
            return;
        }
        C17890p c17890p = apkDownloadManager.f66000q;
        if (c17890p == null || (handler = c17890p.f66127c) == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public void onApplicationBoot() {
        getApkDownloadManager().getClass();
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public void openDataConfirmDialog(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC18411a interfaceC18411a) {
        AbstractC18074c abstractC18074c2 = ApkConfirmDialogActivity.f65615c;
        C19202e.m78157a().m78165c(new RunnableC17730b(interfaceC18411a, abstractC18074c, context));
    }

    @Override // com.smartdigimkt.sdk.api.IDlHandler
    public void registerMarketReceiver(AbstractC18074c abstractC18074c) {
        C17839u c17839uM76803a = C17839u.m76803a(C19229g.m78213f().m78225d());
        c17839uM76803a.getClass();
        if (abstractC18074c == null || TextUtils.isEmpty(abstractC18074c.f66781m)) {
            return;
        }
        C19202e.m78157a().m78162a(new RunnableC17828j(c17839uM76803a, abstractC18074c));
    }
}
