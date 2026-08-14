package com.kwad.components.core.proxy.launchdialog;

import android.app.Application;
import android.content.Context;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.components.core.proxy.C13912b;
import com.kwad.components.core.proxy.InterfaceC13908a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.launchdialog.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13927e {
    private static C13927e aji = new C13927e();
    private List<InterfaceC13924b> ajj = new CopyOnWriteArrayList();
    private C13923a ajk;
    private C13912b ajl;

    public C13927e() {
        C13923a c13923a = new C13923a();
        this.ajk = c13923a;
        this.ajl = new C13912b(c13923a);
    }

    /* JADX INFO: renamed from: vJ */
    public static C13927e m64580vJ() {
        return aji;
    }

    /* JADX INFO: renamed from: a */
    public final void m64581a(InterfaceC13924b interfaceC13924b) {
        if (interfaceC13924b != null) {
            this.ajj.add(interfaceC13924b);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m64582b(InterfaceC13924b interfaceC13924b) {
        if (interfaceC13924b != null) {
            this.ajj.remove(interfaceC13924b);
        }
    }

    public final void init(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this.ajl);
        }
    }

    /* JADX INFO: renamed from: ba */
    public final void m64583ba(final AdTemplate adTemplate) {
        m64584n(this.ajk.m64548vD());
        m64580vJ().m64575a(DetectEventType.USER_CANCEL, new InterfaceC13928f() { // from class: com.kwad.components.core.proxy.launchdialog.e.1
            @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13928f
            /* JADX INFO: renamed from: j */
            public final void mo64569j(InterfaceC13908a interfaceC13908a) {
                C14994c.m68247d("PageLaunchDialogManager", "USER_CANCEL PageLaunchDialogManager onContinue");
            }

            @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13928f
            /* JADX INFO: renamed from: k */
            public final void mo64570k(InterfaceC13908a interfaceC13908a) {
                C14994c.m68247d("PageLaunchDialogManager", "USER_CANCEL PageLaunchDialogManager onComplete");
                C13927e.this.m64579bc(adTemplate);
                C13927e.this.m64584n(interfaceC13908a);
            }

            @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13928f
            /* JADX INFO: renamed from: l */
            public final void mo64571l(InterfaceC13908a interfaceC13908a) {
                C13927e.this.m64584n(interfaceC13908a);
                C14994c.m68247d("PageLaunchDialogManager", "USER_CANCEL PageLaunchDialogManager onTimeout");
            }

            @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13928f
            /* JADX INFO: renamed from: m */
            public final void mo64572m(InterfaceC13908a interfaceC13908a) {
                C13927e.this.m64584n(interfaceC13908a);
                C14994c.m68247d("PageLaunchDialogManager", "USER_CANCEL PageLaunchDialogManager onNotMatch");
            }
        });
        m64580vJ().m64575a(DetectEventType.USER_CONFIRM, new InterfaceC13928f() { // from class: com.kwad.components.core.proxy.launchdialog.e.2
            @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13928f
            /* JADX INFO: renamed from: j */
            public final void mo64569j(InterfaceC13908a interfaceC13908a) {
                C14994c.m68247d("PageLaunchDialogManager", "USER_CONFIRM PageLaunchDialogManager onContinue");
            }

            @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13928f
            /* JADX INFO: renamed from: k */
            public final void mo64570k(InterfaceC13908a interfaceC13908a) {
                C14994c.m68247d("PageLaunchDialogManager", "USER_CONFIRM PageLaunchDialogManager onComplete");
                C13927e.this.m64578bb(adTemplate);
                C13927e.this.m64584n(interfaceC13908a);
            }

            @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13928f
            /* JADX INFO: renamed from: l */
            public final void mo64571l(InterfaceC13908a interfaceC13908a) {
                C13927e.this.m64584n(interfaceC13908a);
                C14994c.m68247d("PageLaunchDialogManager", "USER_CONFIRM PageLaunchDialogManager onTimeout");
            }

            @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13928f
            /* JADX INFO: renamed from: m */
            public final void mo64572m(InterfaceC13908a interfaceC13908a) {
                C13927e.this.m64584n(interfaceC13908a);
                C14994c.m68247d("PageLaunchDialogManager", "USER_CONFIRM PageLaunchDialogManager onNotMatch");
            }
        });
        long jM69178eY = C15136e.m69178eY(adTemplate);
        Iterator<InterfaceC13924b> it = this.ajj.iterator();
        while (it.hasNext()) {
            it.next().mo64555b(jM69178eY, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m64575a(DetectEventType detectEventType, InterfaceC13928f interfaceC13928f) {
        C13925c c13925cM64545a = this.ajk.m64545a(detectEventType);
        if (c13925cM64545a != null) {
            c13925cM64545a.m64563a(interfaceC13928f);
            c13925cM64545a.start();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m64584n(InterfaceC13908a interfaceC13908a) {
        this.ajk.m64547i(interfaceC13908a);
        this.ajk.m64546h(interfaceC13908a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bb */
    public void m64578bb(AdTemplate adTemplate) {
        C14552c.m67173e(adTemplate, null, new C14554b().m67229ee(MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT).m67238el(25));
        long jM69178eY = C15136e.m69178eY(adTemplate);
        Iterator<InterfaceC13924b> it = this.ajj.iterator();
        while (it.hasNext()) {
            it.next().mo64555b(jM69178eY, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bc */
    public void m64579bc(AdTemplate adTemplate) {
        C14552c.m67173e(adTemplate, null, new C14554b().m67229ee(MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR).m67238el(25));
        long jM69178eY = C15136e.m69178eY(adTemplate);
        Iterator<InterfaceC13924b> it = this.ajj.iterator();
        while (it.hasNext()) {
            it.next().mo64555b(jM69178eY, 3);
        }
    }
}
