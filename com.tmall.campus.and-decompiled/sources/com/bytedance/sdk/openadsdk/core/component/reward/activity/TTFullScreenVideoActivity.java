package com.bytedance.sdk.openadsdk.core.component.reward.activity;

import android.os.Bundle;
import com.byazt.dif.C7519vf;
import com.byazt.kql.C8684a;
import com.byazt.mcc.C8906vf;
import com.byazt.p271az.C7116u;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p575oy.C9390c;

/* JADX INFO: loaded from: classes4.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: ww */
    public boolean mo35951ww() {
        return false;
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: oi */
    public void mo35914oi() {
        String str;
        super.mo35914oi();
        if (C7116u.m28873cz(this.f37357fj) || this.f34682r.m32474gn()) {
            return;
        }
        if (this.f34696xj.m32640n()) {
            this.f34672n.m32556vf(false, null, null, true, true);
            return;
        }
        int iM32637mg = ((int) this.f34696xj.m32637mg()) / 1000;
        String str2 = this.f34669mp.m30469w(false) + "s";
        boolean z = iM32637mg >= this.f34669mp.m30441em();
        if (z || !C9390c.m44357a().m52289i(String.valueOf(this.f34661k))) {
            str = null;
        } else {
            str = (this.f34669mp.m30441em() - iM32637mg) + "s后可跳过";
        }
        this.f34672n.m32556vf(false, str2, str, z, z);
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: td */
    public void mo35929td() {
        if (this.f34685t.getAndSet(true)) {
            return;
        }
        C8906vf c8906vf = this.f34634b;
        if (c8906vf == null || !c8906vf.m41581t()) {
            mo35944vf("onAdClose", (Bundle) null);
        }
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: t */
    public void mo35927t(boolean z) {
        byte b = -1;
        if (this.f34678p) {
            if (C9390c.m44357a().m52335ni() == 1) {
                b = 2000;
            }
        } else if (z) {
            b = 0;
        }
        if (b < 0 || this.f34636c.get()) {
            return;
        }
        if (b == 0) {
            if (this.f34636c.getAndSet(true)) {
                return;
            }
            C8684a.m40251vf().m40283vf(this.f37357fj, String.valueOf(this.f34661k));
            return;
        }
        this.f34631a.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTFullScreenVideoActivity.1
            @Override // java.lang.Runnable
            public void run() {
                if (TTFullScreenVideoActivity.this.f34636c.getAndSet(true)) {
                    return;
                }
                C8684a.m40251vf().m40283vf(TTFullScreenVideoActivity.this.f37357fj, String.valueOf(TTFullScreenVideoActivity.this.f34661k));
            }
        }, 2000L);
    }

    @Override // com.byazt.p393go.TTBaseVideoActivity
    /* JADX INFO: renamed from: vf */
    public void mo35944vf(String str, Bundle bundle) {
        C7519vf.m32175vf(1, this.f34635bp, str, bundle);
    }
}
