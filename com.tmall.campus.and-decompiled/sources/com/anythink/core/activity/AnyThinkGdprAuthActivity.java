package com.anythink.core.activity;

import android.app.Activity;
import android.os.Bundle;
import com.anythink.core.activity.component.PrivacyPolicyView;
import com.anythink.core.api.ATGDPRAuthCallback;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: loaded from: classes2.dex */
public class AnyThinkGdprAuthActivity extends Activity {
    public static ATGDPRAuthCallback mCallback;

    /* JADX INFO: renamed from: a */
    String f10351a;

    /* JADX INFO: renamed from: b */
    PrivacyPolicyView f10352b;

    /* JADX INFO: renamed from: c */
    boolean f10353c = false;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C4685i.m10824a();
        this.f10351a = C4685i.m10836f();
        if (getResources().getConfiguration().orientation == 2) {
            C5202p.m14649a((Activity) this, 6);
        } else {
            C5202p.m14649a((Activity) this, 7);
        }
        try {
            PrivacyPolicyView privacyPolicyView = new PrivacyPolicyView(this);
            this.f10352b = privacyPolicyView;
            privacyPolicyView.setResultCallbackListener(new PrivacyPolicyView.InterfaceC4448a() { // from class: com.anythink.core.activity.AnyThinkGdprAuthActivity.1
                @Override // com.anythink.core.activity.component.PrivacyPolicyView.InterfaceC4448a
                public final void onLevelSelect(int i) {
                    ATGDPRAuthCallback aTGDPRAuthCallback = AnyThinkGdprAuthActivity.mCallback;
                    if (aTGDPRAuthCallback != null) {
                        aTGDPRAuthCallback.onAuthResult(i);
                        AnyThinkGdprAuthActivity.mCallback = null;
                    }
                    AnyThinkGdprAuthActivity.this.finish();
                }

                @Override // com.anythink.core.activity.component.PrivacyPolicyView.InterfaceC4448a
                public final void onPageLoadFail() {
                    AnyThinkGdprAuthActivity.this.f10353c = true;
                    ATGDPRAuthCallback aTGDPRAuthCallback = AnyThinkGdprAuthActivity.mCallback;
                    if (aTGDPRAuthCallback != null) {
                        aTGDPRAuthCallback.onPageLoadFail();
                    }
                }

                @Override // com.anythink.core.activity.component.PrivacyPolicyView.InterfaceC4448a
                public final void onPageLoadSuccess() {
                    AnyThinkGdprAuthActivity.this.f10353c = false;
                }
            });
            setContentView(this.f10352b);
            this.f10352b.loadPolicyUrl(this.f10351a);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f10353c) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        PrivacyPolicyView privacyPolicyView = this.f10352b;
        if (privacyPolicyView != null) {
            privacyPolicyView.destory();
        }
        mCallback = null;
        super.onDestroy();
    }
}
