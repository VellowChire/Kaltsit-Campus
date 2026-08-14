package com.meishu.sdk.meishu_ad.nativ;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.meishu.sdk.core.bquery.C15945d;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.bquery.InterfaceC15951j;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16091j0;
import com.meishu.sdk.meishu_ad.InterfaceC16223n0;
import com.meishu.sdk.platform.p1179ms.recycler.C16487d;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.d */
/* JADX INFO: compiled from: NativeAdDataImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16231d extends AbstractC15902a implements InterfaceC16229b {

    /* JADX INFO: renamed from: a */
    public int f60669a;

    /* JADX INFO: renamed from: b */
    public int f60670b;

    /* JADX INFO: renamed from: c */
    public String f60671c;

    /* JADX INFO: renamed from: d */
    public String[] f60672d;

    /* JADX INFO: renamed from: e */
    public String f60673e;

    /* JADX INFO: renamed from: f */
    public String f60674f;

    /* JADX INFO: renamed from: g */
    public boolean f60675g;

    /* JADX INFO: renamed from: h */
    public InterfaceC16223n0 f60676h;

    /* JADX INFO: renamed from: i */
    public C16233f f60677i;

    /* JADX INFO: renamed from: j */
    public Context f60678j;

    /* JADX INFO: renamed from: k */
    public boolean f60679k;

    /* JADX INFO: renamed from: l */
    public volatile boolean f60680l;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.d$a */
    /* JADX INFO: compiled from: NativeAdDataImpl.java */
    public class a implements InterfaceC15951j<File> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16223n0 f60681a;

        public a(InterfaceC16223n0 interfaceC16223n0) {
            this.f60681a = interfaceC16223n0;
        }

        @Override // com.meishu.sdk.core.bquery.InterfaceC15951j
        public void onFail(int i, String str) {
        }

        @Override // com.meishu.sdk.core.bquery.InterfaceC15951j
        public void onSuccess(String str, File file) {
            File file2 = file;
            try {
                if (file2.length() >= C16091j0.m71921a()) {
                    return;
                }
                C16231d.this.f60677i.f60686D = System.currentTimeMillis();
                C16233f c16233f = C16231d.this.f60677i;
                String[] monitorUrl = c16233f.getMonitorUrl();
                StringBuilder sb = new StringBuilder();
                sb.append(C16231d.this.f60677i.f60685C);
                sb.append(".");
                C16231d.this.f60677i.getClass();
                sb.append(0L);
                sb.append(".");
                sb.append(C16231d.this.f60677i.f60686D);
                c16233f.setMonitorUrl(C16088i0.m71916b(monitorUrl, sb.toString()));
                this.f60681a.setVideoPath(file2.getAbsolutePath());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public C16231d(C16233f c16233f) {
        super(null, "MS");
        this.f60680l = false;
        this.f60677i = c16233f;
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b
    public int getAdPatternType() {
        return this.f60670b;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public View getAdView() {
        return this.f60676h.getVideoView();
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    public Context getContext() {
        Context context = this.f60678j;
        return context != null ? context : this.f60676h.getVideoView().getContext();
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b
    public String getDesc() {
        return this.f60674f;
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b
    public String getIconUrl() {
        return this.f60671c;
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b
    public String[] getImgUrls() {
        return this.f60672d;
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b, com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    public int getInteractionType() {
        return this.f60677i.getInteractionType();
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b
    public InterfaceC16223n0 getMediaView() {
        return this.f60676h;
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b
    public String getTitle() {
        return this.f60673e;
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b
    /* JADX INFO: renamed from: a */
    public void mo72101a(Context context, ViewGroup viewGroup, List<View> list, C16487d c16487d) {
        if (context instanceof Activity) {
            this.f60678j = context;
        } else {
            this.f60678j = viewGroup.getContext();
        }
        if (list != null) {
            Iterator<View> it = list.iterator();
            while (it.hasNext()) {
                it.next().setOnClickListener(new C16230c(this, viewGroup, c16487d));
            }
        }
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    /* JADX INFO: renamed from: b */
    public AdType mo72072b() {
        return AdType.FEED;
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    /* JADX INFO: renamed from: a */
    public AdSlot mo72070a() {
        return this.f60677i;
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b, com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    /* JADX INFO: renamed from: a */
    public C16233f mo72070a() {
        return this.f60677i;
    }

    @Override // com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b
    /* JADX INFO: renamed from: a */
    public void mo72102a(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, InterfaceC16232e interfaceC16232e) {
        InterfaceC16223n0 interfaceC16223n0 = this.f60676h;
        C15950i c15950i = new C15950i(viewGroup);
        c15950i.m71669a(this.f60677i.f60693g, 86400000, true, new C15945d(c15950i, new a(interfaceC16223n0)));
        if (interfaceC16223n0 != null) {
            interfaceC16223n0.setNativeAdMediaListener(interfaceC16232e);
            ViewGroup viewGroup2 = (ViewGroup) interfaceC16223n0.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            if (viewGroup != null) {
                if (layoutParams != null) {
                    viewGroup.addView(this.f60676h.getVideoView(), layoutParams);
                } else {
                    viewGroup.addView(this.f60676h.getVideoView());
                }
            }
        }
    }
}
