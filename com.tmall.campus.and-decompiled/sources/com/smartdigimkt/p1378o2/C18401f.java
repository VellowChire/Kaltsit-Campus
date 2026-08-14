package com.smartdigimkt.p1378o2;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1448z4.AbstractC19311f;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebLandPageActivity;

/* JADX INFO: renamed from: com.smartdigimkt.o2.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18401f implements DownloadListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebLandPageActivity f68098a;

    public C18401f(WebLandPageActivity webLandPageActivity) {
        this.f68098a = webLandPageActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    @Override // android.webkit.DownloadListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        C19229g.m78213f().getClass();
        WebLandPageActivity webLandPageActivity = this.f68098a;
        AbstractC18074c abstractC18074c = webLandPageActivity.f69878s;
        if (abstractC18074c == null || webLandPageActivity.f69879t == null || TextUtils.isEmpty(abstractC18074c.f66781m)) {
            WebLandPageActivity webLandPageActivity2 = this.f68098a;
            webLandPageActivity2.getClass();
            if (System.currentTimeMillis() - webLandPageActivity2.f69859D > 2500) {
                WebLandPageActivity.m77851a(11, this.f68098a, str);
                return;
            }
            WebLandPageActivity webLandPageActivity3 = this.f68098a;
            webLandPageActivity3.getClass();
            if (!TextUtils.isEmpty(str)) {
                AbstractC19311f.m78416a(str);
                webLandPageActivity3.f69865f = 11;
            }
        } else {
            WebLandPageActivity webLandPageActivity4 = this.f68098a;
            IOfferClickHandler iOfferClickHandler = webLandPageActivity4.f69881v;
            if (iOfferClickHandler != null) {
                Context applicationContext = webLandPageActivity4.getApplicationContext();
                WebLandPageActivity webLandPageActivity5 = this.f68098a;
                if (iOfferClickHandler.startDataFetchApp(applicationContext, webLandPageActivity5.f69878s, webLandPageActivity5.f69879t, str)) {
                    WebLandPageActivity webLandPageActivity6 = this.f68098a;
                    webLandPageActivity6.f69865f = 6;
                    webLandPageActivity6.f69858C = 1;
                } else {
                    WebLandPageActivity webLandPageActivity7 = this.f68098a;
                    webLandPageActivity7.getClass();
                    if (System.currentTimeMillis() - webLandPageActivity7.f69859D > 2500) {
                        WebLandPageActivity.m77851a(7, this.f68098a, str);
                        return;
                    }
                    WebLandPageActivity webLandPageActivity8 = this.f68098a;
                    webLandPageActivity8.f69858C = 2;
                    if (!TextUtils.isEmpty(str)) {
                        AbstractC19311f.m78416a(str);
                        webLandPageActivity8.f69865f = 7;
                    }
                }
            }
        }
        WebLandPageActivity webLandPageActivity9 = this.f68098a;
        webLandPageActivity9.f69872m = 2;
        webLandPageActivity9.m77854a();
    }
}
