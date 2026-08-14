package com.meishu.sdk.meishu_ad.nativ;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.meishu.sdk.meishu_ad.InterfaceC16223n0;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.recycler.C16487d;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.b */
/* JADX INFO: compiled from: NativeAdData.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16229b extends InterfaceC16465c {
    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    /* JADX INFO: renamed from: a */
    C16233f mo72070a();

    /* JADX INFO: renamed from: a */
    void mo72101a(Context context, ViewGroup viewGroup, List<View> list, C16487d c16487d);

    /* JADX INFO: renamed from: a */
    void mo72102a(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, InterfaceC16232e interfaceC16232e);

    int getAdPatternType();

    String getDesc();

    String getIconUrl();

    String[] getImgUrls();

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    int getInteractionType();

    InterfaceC16223n0 getMediaView();

    String getTitle();
}
