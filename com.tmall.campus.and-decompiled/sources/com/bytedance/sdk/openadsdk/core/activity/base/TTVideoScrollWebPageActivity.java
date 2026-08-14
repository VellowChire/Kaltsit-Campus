package com.bytedance.sdk.openadsdk.core.activity.base;

import android.os.Bundle;
import android.view.View;
import com.byazt.ivl.C8460w;
import com.byazt.p440im.TTScrollView;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p749wp.C10493dt;
import com.byazt.p749wp.NativeVideoTsView;

/* JADX INFO: loaded from: classes4.dex */
public class TTVideoScrollWebPageActivity extends TTVideoWebPageActivity {

    /* JADX INFO: renamed from: mp */
    private TTScrollView f52200mp;

    @Override // com.byazt.p452iz.BaseLandingPageActivity, com.byazt.p452iz.BaseThemeActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TTScrollView tTScrollView = (TTScrollView) findViewById(2114387873);
        this.f52200mp = tTScrollView;
        tTScrollView.setListener(new TTScrollView.InterfaceC8377vf() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity.1
            @Override // com.byazt.p440im.TTScrollView.InterfaceC8377vf
            /* JADX INFO: renamed from: vf */
            public void mo38346vf(boolean z) {
                try {
                    InterfaceC8551t interfaceC8551t = ((TTVideoWebPageActivity) TTVideoScrollWebPageActivity.this).f52203ab;
                    if (interfaceC8551t != null && (interfaceC8551t instanceof C10493dt)) {
                        if (!z || interfaceC8551t.mo33182c()) {
                            ((TTVideoWebPageActivity) TTVideoScrollWebPageActivity.this).f52203ab.mo34045w();
                        } else {
                            ((C10493dt) ((TTVideoWebPageActivity) TTVideoScrollWebPageActivity.this).f52203ab).m51314w(false);
                        }
                    }
                } catch (Throwable th) {
                    C8826qa.m41128t("TTVideoScrollWebPageActivity", "onCreate isShow error", th);
                }
            }
        });
        InterfaceC8551t interfaceC8551t = ((TTVideoWebPageActivity) this).f52203ab;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo34008dt(false);
        }
        NativeVideoTsView nativeVideoTsView = ((TTVideoWebPageActivity) this).f52217po;
        if (nativeVideoTsView != null) {
            nativeVideoTsView.setVideoAdInteractionListener(new InterfaceC8551t.t() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity.2
                @Override // com.byazt.p465jp.InterfaceC8551t.t
                public void onProgressUpdate(long j, long j2) {
                }

                @Override // com.byazt.p465jp.InterfaceC8551t.t
                public void onVideoAdContinuePlay() {
                }

                @Override // com.byazt.p465jp.InterfaceC8551t.t
                public void onVideoAdPaused() {
                }

                @Override // com.byazt.p465jp.InterfaceC8551t.t
                public void onVideoComplete() {
                }

                @Override // com.byazt.p465jp.InterfaceC8551t.t
                public void onVideoAdStartPlay() {
                    InterfaceC8551t interfaceC8551t2;
                    if (TTVideoScrollWebPageActivity.this.f52200mp == null || TTVideoScrollWebPageActivity.this.f52200mp.m38345vf() || (interfaceC8551t2 = ((TTVideoWebPageActivity) TTVideoScrollWebPageActivity.this).f52203ab) == null) {
                        return;
                    }
                    interfaceC8551t2.mo34020mj();
                }
            });
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        super.setContentView(C8460w.m38685ab(this));
    }
}
