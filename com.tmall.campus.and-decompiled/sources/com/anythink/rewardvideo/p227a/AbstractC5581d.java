package com.anythink.rewardvideo.p227a;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.anythink.core.api.ATCommonImpressionListener;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: renamed from: com.anythink.rewardvideo.a.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5581d implements ATCommonImpressionListener {

    /* JADX INFO: renamed from: a */
    private final boolean f20390a;

    /* JADX INFO: renamed from: b */
    private final int f20391b;

    /* JADX INFO: renamed from: c */
    protected final C5583f f20392c;

    /* JADX INFO: renamed from: d */
    private volatile boolean f20393d = false;

    /* JADX INFO: renamed from: e */
    private volatile boolean f20394e = false;

    /* JADX INFO: renamed from: f */
    private int f20395f = -1;

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdVideoPlayStart() {
    }

    public AbstractC5581d(C5583f c5583f, boolean z, int i) {
        this.f20392c = c5583f;
        this.f20390a = z;
        this.f20391b = i;
    }

    /* JADX INFO: renamed from: a */
    private boolean m17192a() {
        return this.f20391b == 1;
    }

    /* JADX INFO: renamed from: b */
    private boolean m17193b() {
        return this.f20395f == 0;
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdImpression() {
        C5583f c5583f;
        if (!this.f20390a || (c5583f = this.f20392c) == null) {
            return;
        }
        c5583f.onRewardedVideoAdPlayStart();
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdShowFail(String str, String str2) {
        C5583f c5583f;
        if (!this.f20390a || (c5583f = this.f20392c) == null) {
            return;
        }
        c5583f.onRewardedVideoAdPlayFailed(str, str2);
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdClick() {
        if (!this.f20390a || this.f20392c == null) {
            return;
        }
        if (!m17192a()) {
            onAdReward();
        }
        this.f20392c.onRewardedVideoAdPlayClicked();
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdDismiss() {
        if (this.f20390a) {
            if (!this.f20393d) {
                this.f20393d = true;
                C5583f c5583f = this.f20392c;
                if (c5583f != null) {
                    c5583f.onRewardedVideoAdPlayEnd();
                }
            }
            if (!m17193b() || m17192a()) {
                onAdReward();
            } else if (!this.f20394e) {
                m17191a("reward_none_for_click");
            }
            C5583f c5583f2 = this.f20392c;
            if (c5583f2 != null) {
                c5583f2.onRewardedVideoAdClosed();
            }
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdVideoPlayEnd() {
        if (!this.f20390a || this.f20392c == null || this.f20393d) {
            return;
        }
        this.f20393d = true;
        this.f20392c.onRewardedVideoAdPlayEnd();
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdReward() {
        if (this.f20394e) {
            return;
        }
        this.f20394e = true;
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onReward();
        }
        if (m17193b()) {
            m17191a("reward_in_close");
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onAdRewardFailed() {
        if (this.f20392c == null || this.f20394e) {
            return;
        }
        this.f20394e = true;
        this.f20392c.onRewardFailed();
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onDeeplinkCallback(boolean z) {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onDeeplinkCallback(z);
        }
    }

    @Override // com.anythink.core.api.ATCommonImpressionListener
    public void onDownloadConfirm(Context context, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
        C5583f c5583f = this.f20392c;
        if (c5583f != null) {
            c5583f.onDownloadConfirm(context, aTNetworkConfirmInfo);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17194a(int i) {
        this.f20395f = i;
    }

    /* JADX INFO: renamed from: a */
    private static void m17191a(String str) {
        final String string;
        final Context contextM8317g = C4569s.m8182b().m8317g();
        if (contextM8317g == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            string = contextM8317g.getString(C5202p.m14641a(contextM8317g, str, "string"));
        } catch (Throwable unused) {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.rewardvideo.a.d$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC5581d.m17190a(contextM8317g, string);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m17190a(Context context, String str) {
        try {
            Toast.makeText(context, str, 1).show();
        } catch (Throwable unused) {
        }
    }
}
