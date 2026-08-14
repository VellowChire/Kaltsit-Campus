package com.kwad.sdk.p1079a.p1080a;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.C15003a;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1079a.p1080a.C14390b;
import com.kwad.sdk.p1079a.p1080a.p1081a.C14389b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15566au;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15637y;
import com.kwad.sdk.wrapper.C15668m;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.a.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14391c {
    private ViewOnClickListenerC14393e aHc;
    private final Map<String, Integer> aHd;
    private final Map<String, Integer> aHe;
    private final Stack<AdTemplate> aHf;
    private volatile boolean aHg;
    public volatile boolean aHh;
    public volatile boolean aHi;

    /* JADX INFO: renamed from: com.kwad.sdk.a.a.c$a */
    public static final class a {
        static final C14391c aHn = new C14391c(0);
    }

    public /* synthetic */ C14391c(byte b) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ ViewOnClickListenerC14393e m66334a(C14391c c14391c, ViewOnClickListenerC14393e viewOnClickListenerC14393e) {
        c14391c.aHc = null;
        return null;
    }

    private C14391c() {
        this.aHd = new HashMap();
        this.aHe = new HashMap();
        this.aHf = new Stack<>();
        this.aHg = false;
        this.aHh = false;
        this.aHi = false;
    }

    /* JADX INFO: renamed from: Hl */
    public static C14391c m66332Hl() {
        return a.aHn;
    }

    /* JADX INFO: renamed from: bB */
    public final void m66356bB(boolean z) {
        this.aHg = z;
    }

    @Nullable
    /* JADX INFO: renamed from: Hm */
    public final AdTemplate m66352Hm() {
        AdTemplate adTemplate = null;
        while (!this.aHf.isEmpty()) {
            AdTemplate adTemplatePop = this.aHf.pop();
            if (m66347bu(adTemplatePop)) {
                adTemplate = adTemplatePop;
            }
        }
        if (adTemplate != null) {
            this.aHf.add(0, adTemplate);
        }
        return adTemplate;
    }

    /* JADX INFO: renamed from: bu */
    private static boolean m66347bu(AdTemplate adTemplate) {
        String strM68340J;
        if (adTemplate == null) {
            return false;
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (C15566au.m71036ax(ServiceProvider.getContext(), C15132a.m68795aE(adInfoM69168eO)) || (strM68340J = C15003a.m68340J(adInfoM69168eO)) == null || TextUtils.isEmpty(strM68340J)) {
            return false;
        }
        return new File(strM68340J).exists();
    }

    /* JADX INFO: renamed from: bv */
    public final void m66357bv(AdTemplate adTemplate) {
        if (m66347bu(adTemplate)) {
            this.aHf.add(adTemplate);
        }
    }

    /* JADX INFO: renamed from: bw */
    public final void m66358bw(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return;
        }
        this.aHf.remove(adTemplate);
    }

    /* JADX INFO: renamed from: bx */
    public final void m66359bx(final AdTemplate adTemplate) {
        int iM68110JE = C14969e.m68110JE();
        if (adTemplate == null || iM68110JE <= 0) {
            return;
        }
        final AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (adTemplate.mAdScene.getAdStyle() == 0) {
            return;
        }
        String strValueOf = String.valueOf(C15136e.m69178eY(adTemplate));
        if (this.aHd.containsKey(strValueOf)) {
            Integer num = this.aHd.get(strValueOf);
            int iIntValue = num.intValue();
            this.aHd.put(strValueOf, num);
            if (iIntValue > 0) {
                return;
            }
        }
        C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.a.a.c.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                int i = adInfoM69168eO.status;
                if (i == 12 || i == 10 || !C15637y.m71473hG(C15003a.m68340J(C15136e.m69168eO(adTemplate)))) {
                    return;
                }
                C14391c.this.m66350f(adTemplate, true);
            }
        }, iM68110JE, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: by */
    public final void m66360by(final AdTemplate adTemplate) {
        int iM68123JR = C14969e.m68123JR();
        if (iM68123JR < 0) {
            return;
        }
        final AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        String strValueOf = String.valueOf(adInfoM69168eO.adBaseInfo.creativeId);
        if (this.aHe.containsKey(strValueOf)) {
            Integer num = this.aHe.get(strValueOf);
            int iIntValue = num.intValue();
            this.aHe.put(strValueOf, num);
            if (iIntValue > 0) {
                return;
            }
        }
        C15621i.schedule(new Runnable() { // from class: com.kwad.sdk.a.a.c.2
            @Override // java.lang.Runnable
            public final void run() {
                if (C15566au.m71037ay(ServiceProvider.getContext(), C15132a.m68795aE(adInfoM69168eO)) == 1) {
                    return;
                }
                C14391c.this.m66350f(adTemplate, false);
            }
        }, iM68123JR, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m66350f(final AdTemplate adTemplate, final boolean z) {
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.a.a.c.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                int iM68111JF = C14969e.m68111JF();
                boolean z2 = z;
                if (!z2 || iM68111JF != 2) {
                    C14391c.this.m66341a(adTemplate, z2, iM68111JF, false);
                } else {
                    C14391c.this.m66340a(adTemplate, (DialogInterface.OnDismissListener) null, new DialogInterface.OnClickListener() { // from class: com.kwad.sdk.a.a.c.3.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            if (i == -1) {
                                C14554b c14554b = new C14554b();
                                c14554b.m67229ee(29);
                                c14554b.m67238el(23);
                                C14552c.m67173e(adTemplate, null, c14554b);
                                AlertDialogC14387a.m66303Hf();
                                return;
                            }
                            if (i == -2) {
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                C14391c c14391c = C14391c.this;
                                C14391c.m66351k(adTemplate, 1);
                            }
                        }
                    });
                }
            }
        });
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: Hn */
    public final void m66353Hn() {
        C14390b.m66315Hi().m66327a(new C14390b.a() { // from class: com.kwad.sdk.a.a.c.4
            @Override // com.kwad.sdk.p1079a.p1080a.C14390b.a
            /* JADX INFO: renamed from: hK */
            public final void mo66331hK() {
                C15599by.runOnUiThreadDelay(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.a.a.c.4.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        if (!C14391c.this.aHg) {
                            C14391c.this.m66333Hp();
                        } else {
                            C14391c.this.aHi = true;
                        }
                    }
                }, C14969e.m68113JH());
            }

            @Override // com.kwad.sdk.p1079a.p1080a.C14390b.a
            /* JADX INFO: renamed from: Hk */
            public final void mo66330Hk() {
                C14994c.m68247d("InstallTipsManager", "showInitDelayDialog failed");
            }
        });
    }

    /* JADX INFO: renamed from: Ho */
    public final void m66354Ho() {
        m66356bB(false);
        if (this.aHh || !this.aHi) {
            return;
        }
        C15599by.runOnUiThreadDelay(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.a.a.c.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14391c.this.m66333Hp();
            }
        }, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Hp */
    public void m66333Hp() {
        if (!this.aHh && C14389b.m66310dV() <= 0) {
            C15599by.runOnUiThread(new Runnable() { // from class: com.kwad.sdk.a.a.c.6
                @Override // java.lang.Runnable
                @SuppressLint({"WrongConstant"})
                public final void run() {
                    try {
                        AdTemplate adTemplateM66326Hj = C14390b.m66315Hi().m66326Hj();
                        if (adTemplateM66326Hj == null || C14969e.m68112JG() == 0) {
                            return;
                        }
                        C14391c.this.aHh = true;
                        C14962b.m68046LW();
                        C14389b.m66309J(C14962b.getCurrentActivity());
                        C14391c.this.m66348bz(adTemplateM66326Hj);
                    } catch (Throwable th) {
                        C13589a.reportSdkCaughtException(th);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bz */
    public void m66348bz(final AdTemplate adTemplate) {
        m66340a(adTemplate, (DialogInterface.OnDismissListener) null, new DialogInterface.OnClickListener() { // from class: com.kwad.sdk.a.a.c.7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                try {
                    if (i == -1) {
                        C14554b c14554b = new C14554b();
                        c14554b.m67229ee(29);
                        c14554b.m67238el(23);
                        C14552c.m67173e(adTemplate, null, c14554b);
                        AlertDialogC14387a.m66303Hf();
                    } else {
                        if (i != -2) {
                            return;
                        }
                        C14391c c14391c = C14391c.this;
                        C14391c.m66351k(adTemplate, 1);
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
        C15599by.runOnUiThreadDelay(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.a.a.c.8
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (AlertDialogC14387a.m66303Hf()) {
                    C14391c c14391c = C14391c.this;
                    C14391c.m66351k(adTemplate, 2);
                }
            }
        }, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static void m66351k(AdTemplate adTemplate, int i) {
        C14552c.m67173e(adTemplate, null, new C14554b().m67229ee(69).m67238el(23).m67242ep(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: a */
    public void m66340a(AdTemplate adTemplate, DialogInterface.OnDismissListener onDismissListener, DialogInterface.OnClickListener onClickListener) {
        if (AlertDialogC14387a.m66308pG()) {
            return;
        }
        C14962b.m68046LW();
        Activity currentActivity = C14962b.getCurrentActivity();
        if (currentActivity != null && AlertDialogC14387a.m66306a(currentActivity, adTemplate, onDismissListener, onClickListener)) {
            m66342a(adTemplate, true, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0011  */
    @MainThread
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m66341a(AdTemplate adTemplate, boolean z, int i, boolean z2) {
        boolean z3;
        if (this.aHc != null || AlertDialogC13602b.m63143pG()) {
            return;
        }
        if (z) {
            z3 = i == 1;
        }
        m66345b(adTemplate, z, z3, z2);
    }

    @UiThread
    /* JADX INFO: renamed from: b */
    private void m66345b(final AdTemplate adTemplate, boolean z, boolean z2, boolean z3) {
        Context context;
        Context contextWrapContextIfNeed;
        C14962b.m68046LW();
        Activity currentActivity = C14962b.getCurrentActivity();
        if (currentActivity == null || (context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext()) == null || (contextWrapContextIfNeed = C15668m.wrapContextIfNeed(context)) == null) {
            return;
        }
        ViewOnClickListenerC14393e viewOnClickListenerC14393e = new ViewOnClickListenerC14393e(contextWrapContextIfNeed, adTemplate, z, z2, z3);
        View viewFindViewById = currentActivity.getWindow().getDecorView().findViewById(R.id.content);
        if (viewFindViewById instanceof FrameLayout) {
            viewOnClickListenerC14393e.m66371b((FrameLayout) viewFindViewById);
            this.aHc = viewOnClickListenerC14393e;
            m66342a(adTemplate, z, z3);
        }
        if (z3) {
            C14962b.m68046LW();
            C14389b.m66309J(C14962b.getCurrentActivity());
            C15599by.runOnUiThreadDelay(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.a.a.c.9
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (C14391c.this.aHc != null) {
                        C14391c.this.aHc.dismiss();
                        C14391c.m66334a(C14391c.this, (ViewOnClickListenerC14393e) null);
                        C14391c c14391c = C14391c.this;
                        C14391c.m66351k(adTemplate, 2);
                    }
                }
            }, 5000L);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m66342a(AdTemplate adTemplate, boolean z, boolean z2) {
        String strValueOf = String.valueOf(C15136e.m69178eY(adTemplate));
        if (z) {
            m66346b(this.aHd, strValueOf);
            C14554b c14554b = new C14554b();
            if (z2) {
                c14554b.m67238el(23);
                c14554b.m67229ee(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED);
            } else {
                c14554b.m67229ee(92);
            }
            C14552c.m67171d(adTemplate, (JSONObject) null, c14554b);
            return;
        }
        C14552c.m67147c(adTemplate, 93, (JSONObject) null);
        m66346b(this.aHe, strValueOf);
    }

    /* JADX INFO: renamed from: b */
    private static void m66346b(Map<String, Integer> map, String str) {
        if (map.containsKey(str)) {
            map.put(str, Integer.valueOf(map.get(str).intValue() + 1));
        } else {
            map.put(str, 1);
        }
    }

    /* JADX INFO: renamed from: Hq */
    public final void m66355Hq() {
        this.aHc = null;
    }

    public final void dismiss() {
        AlertDialogC14387a.m66303Hf();
        ViewOnClickListenerC14393e viewOnClickListenerC14393e = this.aHc;
        if (viewOnClickListenerC14393e != null) {
            viewOnClickListenerC14393e.dismiss();
            this.aHc = null;
        }
    }
}
