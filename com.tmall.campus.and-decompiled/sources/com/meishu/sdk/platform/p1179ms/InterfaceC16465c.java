package com.meishu.sdk.platform.p1179ms;

import android.content.Context;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.IAd;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.c */
/* JADX INFO: compiled from: IMsAd.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16465c<T extends InteractionListener> extends IAd<T> {
    /* JADX INFO: renamed from: a */
    AdSlot mo72070a();

    /* JADX INFO: renamed from: b */
    AdType mo72072b();

    Context getContext();

    int getInteractionType();
}
