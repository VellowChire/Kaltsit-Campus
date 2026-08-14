package com.anythink.core.common.p145l.p152e.p153a;

import android.content.Context;
import android.view.View;
import com.anythink.core.api.ATNetworkConfirmInfo;

/* JADX INFO: renamed from: com.anythink.core.common.l.e.a.b */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4838b {
    void onAdClicked(View view);

    void onAdDislikeButtonClick();

    void onAdImpressed();

    void onAdVideoEnd();

    void onAdVideoProgress(int i);

    void onAdVideoStart();

    void onClose();

    void onDeeplinkCallback(boolean z);

    void onDownloadConfirmCallback(Context context, View view, ATNetworkConfirmInfo aTNetworkConfirmInfo);

    void onVideoError(String str, String str2);
}
