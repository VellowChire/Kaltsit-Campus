package com.kwad.components.p890ad.splashscreen.p970e;

import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1106c.C14962b;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.e.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13498d extends C14205c {
    public C13498d(@NonNull View view, int i) {
        super(view, i);
    }

    @Override // com.kwad.components.core.widget.p1048a.AbstractC14203a, com.kwad.sdk.utils.HandlerC15610cc.a
    /* JADX INFO: renamed from: a */
    public final void mo59165a(Message message) {
        long jM68160KL = C14969e.m68160KL();
        if (message.what == 666) {
            m65468zZ();
            this.f59527ca.sendEmptyMessageDelayed(TTAdConstant.STYLE_SIZE_RADIO_2_3, jM68160KL);
        }
    }

    @Override // com.kwad.components.core.widget.p1048a.C14205c, com.kwad.components.core.widget.p1048a.AbstractC14203a
    /* JADX INFO: renamed from: ah */
    public final boolean mo59205ah() {
        C14962b.m68046LW();
        if (C14962b.isEnable()) {
            C14962b.m68046LW();
            return C14962b.isAppOnForeground() && super.mo59205ah();
        }
        return super.mo59205ah();
    }
}
