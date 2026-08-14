package com.smartdigimkt.p1396r1;

import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.r1.u0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18728u0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseScreenATView f68721a;

    public C18728u0(BaseScreenATView baseScreenATView) {
        this.f68721a = baseScreenATView;
    }

    /* JADX INFO: renamed from: a */
    public final void m77571a(List list) {
        C19221d c19221d;
        C19221d c19221d2;
        if (this.f68721a.f69096O == 5 && (list == null || list.size() == 0)) {
            this.f68721a.f69096O = 1;
        }
        if (this.f68721a.f69096O == 2 && !C18444d.m77410a().m77416c(C4522b.d.f10995i)) {
            this.f68721a.f69096O = 1;
        }
        this.f68721a.mo77754a(list);
        BaseScreenATView baseScreenATView = this.f68721a;
        if (!baseScreenATView.f69101T || (c19221d = baseScreenATView.f69050n) == null) {
            return;
        }
        BasePlayerView basePlayerView = c19221d.f70819h;
        if ((basePlayerView == null || !basePlayerView.isPlaying()) && (c19221d2 = this.f68721a.f69050n) != null) {
            c19221d2.m78205c();
        }
    }
}
