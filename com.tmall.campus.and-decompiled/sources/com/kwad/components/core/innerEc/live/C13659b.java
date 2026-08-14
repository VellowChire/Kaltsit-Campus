package com.kwad.components.core.innerEc.live;

import android.app.Application;
import android.content.Context;
import androidx.annotation.Nullable;
import com.kwad.components.core.emotion.C13619a;
import com.kwad.components.core.innerEc.C13636e;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.live.slide.LiveDetailActivity;
import com.kwad.components.core.innerEc.logger.C13753a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveInfo;
import com.kwad.sdk.utils.C15547ab;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13659b {

    /* JADX INFO: renamed from: Tr */
    @Nullable
    public static InterfaceC13642a f58877Tr;

    /* JADX INFO: renamed from: Ts */
    private static AtomicBoolean f58878Ts = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public static void m63495c(Application application) {
        if (f58878Ts.get()) {
            return;
        }
        C13619a.m63366a(application);
        f58878Ts.set(true);
    }

    /* JADX INFO: renamed from: ru */
    public static boolean m63496ru() {
        boolean z = false;
        try {
            if (C15547ab.m70797a("java.lang.String", AtomString.ATOM_join, new Class[]{CharSequence.class, Iterable.class}) != null) {
                z = true;
            }
        } catch (Throwable unused) {
        }
        C14994c.m68247d("FullLiveModule", "checkEnv envEnable" + z);
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static void m63494b(Context context, final AdTemplate adTemplate, final C13606a.a aVar) {
        C13753a.m63908aS(adTemplate);
        f58877Tr = new InterfaceC13642a() { // from class: com.kwad.components.core.innerEc.live.b.1
            @Override // com.kwad.components.core.innerEc.live.InterfaceC13642a
            /* JADX INFO: renamed from: rs */
            public final void mo63482rs() {
                C14994c.m68247d("FullLiveModule", "FullLiveModule onLaunchSuccess");
            }

            @Override // com.kwad.components.core.innerEc.live.InterfaceC13642a
            /* JADX INFO: renamed from: rt */
            public final void mo63483rt() {
                C14994c.m68247d("FullLiveModule", "FullLiveModule onLaunchFail");
                adTemplate.setHasInnerEcFailed(true);
                C13753a.m63923l(adTemplate, "onLaunchFail");
                C13606a.a aVar2 = aVar;
                if (aVar2 != null) {
                    C13637f.m63446G(aVar2);
                }
                C13659b.f58877Tr = null;
            }
        };
        StringBuilder sb = new StringBuilder();
        sb.append(C13636e.m63439rf().getUserId());
        String string = sb.toString();
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        LiveInfo liveInfo = adTemplate.liveInfo;
        liveInfo.kwaiUserId = string;
        liveInfo.deeplink = C15132a.m68961da(adInfoM69168eO);
        long jM69191fl = C15136e.m69191fl(adTemplate);
        if (C15136e.m69162eI(adTemplate) == 2 && aVar != null && aVar.m63233eg() == 115 && jM69191fl != 0) {
            adTemplate.liveInfo.shopItemId = String.valueOf(jM69191fl);
        } else {
            adTemplate.liveInfo.shopItemId = "";
        }
        LiveDetailActivity.launch(context, adTemplate.createAdResultData());
    }
}
