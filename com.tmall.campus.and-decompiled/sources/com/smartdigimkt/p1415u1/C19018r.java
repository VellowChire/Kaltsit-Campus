package com.smartdigimkt.p1415u1;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1448z4.AbstractC19311f;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.WebLandpagePlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.u1.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C19018r implements DownloadListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f70166a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WebLandpagePlayerView f70167b;

    public C19018r(WebLandpagePlayerView webLandpagePlayerView, Context context) {
        this.f70167b = webLandpagePlayerView;
        this.f70166a = context;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        C19229g.m78213f().getClass();
        WebLandpagePlayerView webLandpagePlayerView = this.f70167b;
        AbstractC18074c abstractC18074c = webLandpagePlayerView.f69523p;
        if (abstractC18074c == null || webLandpagePlayerView.f69524q == null || TextUtils.isEmpty(abstractC18074c.f66781m)) {
            this.f70167b.f69539G = 11;
            AbstractC19311f.m78416a(str);
        } else {
            WebLandpagePlayerView webLandpagePlayerView2 = this.f70167b;
            IOfferClickHandler iOfferClickHandler = webLandpagePlayerView2.f69541I;
            if (iOfferClickHandler == null || !iOfferClickHandler.startDataFetchApp(this.f70166a, webLandpagePlayerView2.f69523p, webLandpagePlayerView2.f69524q, str)) {
                this.f70167b.f69540H = 2;
                AbstractC19311f.m78416a(str);
                this.f70167b.f69539G = 7;
            } else {
                WebLandpagePlayerView webLandpagePlayerView3 = this.f70167b;
                webLandpagePlayerView3.f69539G = 6;
                webLandpagePlayerView3.f69540H = 1;
            }
        }
        this.f70167b.f69548P = 2;
    }
}
