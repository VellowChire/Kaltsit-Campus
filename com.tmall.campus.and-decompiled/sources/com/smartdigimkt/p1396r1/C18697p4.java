package com.smartdigimkt.p1396r1;

import android.text.TextUtils;
import android.view.View;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1315e0.AbstractC17746b0;
import com.smartdigimkt.p1315e0.AbstractC17758h0;
import com.smartdigimkt.p1315e0.C17755g;
import com.smartdigimkt.p1315e0.C17762j0;
import com.smartdigimkt.p1322f0.C17845c;
import com.smartdigimkt.p1415u1.InterfaceC19011k;
import com.smartdigimkt.sdk.basead.p1406ui.PlayerView;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.r1.p4 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18697p4 extends AbstractC17746b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerView f68678a;

    public C18697p4(PlayerView playerView) {
        this.f68678a = playerView;
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17748c0
    /* JADX INFO: renamed from: a */
    public final void mo76657a(C17755g c17755g) {
        boolean z;
        long jMo76669f;
        String str;
        String str2 = "Play error and ExoPlayer have not message.";
        if (c17755g != null) {
            int i = c17755g.f65678a;
            z = true;
            if (i != 0) {
                if (i == 1) {
                    str2 = "Play error, because have a RendererException.";
                } else if (i == 2) {
                    str2 = "Play error, because have a UnexpectedException.";
                }
                z = false;
            } else {
                str2 = "Play error, because have a SourceException.";
            }
            if (c17755g.getCause() != null && !TextUtils.isEmpty(c17755g.getCause().getMessage())) {
                str2 = str2 + ",eception:" + c17755g.getCause().getMessage();
            }
        } else {
            z = false;
        }
        PlayerView playerView = this.f68678a;
        if (playerView.f69366V && z) {
            playerView.f69368a0 = str2;
            String str3 = PlayerView.TAG;
            playerView.f69366V = false;
            InterfaceC19011k interfaceC19011k = playerView.f69522o;
            if (interfaceC19011k != null) {
                interfaceC19011k.mo77564e();
            }
            playerView.f69373t.m76690a(playerView.f69374u);
            return;
        }
        String str4 = PlayerView.TAG;
        playerView.m77795a();
        PlayerView playerView2 = this.f68678a;
        if (playerView2.f69522o != null) {
            try {
                jMo76669f = playerView2.f69373t.f65696b.mo76669f();
            } catch (Throwable unused) {
                jMo76669f = 0;
            }
            String str5 = jMo76669f <= 0 ? C4691b.f13861p : C4691b.f13856k;
            String str6 = "videoUrl:" + this.f68678a.f69377x + ",readyRate:" + this.f68678a.f69362R + ",cdRate:" + this.f68678a.f69361Q + ",play process:" + jMo76669f;
            if (TextUtils.isEmpty(this.f68678a.f69368a0)) {
                str = str6 + ",localFileErrorMsg:" + str2;
            } else {
                str = str6 + ",localFileErrorMsg:" + this.f68678a.f69368a0 + ",errorMsg:" + str2;
            }
            PlayerView playerView3 = this.f68678a;
            if (playerView3.f69353I) {
                playerView3.mo77811a(new C17633f(str5, C4691b.f13821I + str));
            } else {
                playerView3.mo77811a(new C17633f(str5, C4691b.f13829Q + str));
            }
        }
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17748c0
    /* JADX INFO: renamed from: a */
    public final void mo76656a(int i) {
        String str = PlayerView.TAG;
        if (i == 2) {
            PlayerView playerView = this.f68678a;
            if (!playerView.f69354J) {
                playerView.f69354J = true;
                View view = playerView.f69363S;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
            PlayerView playerView2 = this.f68678a;
            PlayerView.m77794a(playerView2, playerView2.f69373t.m76692h());
            return;
        }
        if (i != 3) {
            if (i != 4) {
                return;
            }
            this.f68678a.m77795a();
            PlayerView playerView3 = this.f68678a;
            if (playerView3.f69519l) {
                return;
            }
            playerView3.f69519l = true;
            playerView3.f69378y = playerView3.f69379z;
            InterfaceC19011k interfaceC19011k = playerView3.f69522o;
            if (interfaceC19011k != null) {
                interfaceC19011k.mo77556a();
            }
            this.f68678a.m77796a(206);
            this.f68678a.f69522o = null;
            return;
        }
        PlayerView playerView4 = this.f68678a;
        if (!playerView4.f69353I) {
            playerView4.f69354J = false;
            playerView4.f69379z = (int) playerView4.f69373t.m76692h();
            PlayerView playerView5 = this.f68678a;
            int i2 = playerView5.f69379z;
            synchronized (playerView5.f69372e0) {
            }
            InterfaceC19011k interfaceC19011k2 = this.f68678a.f69522o;
            if (interfaceC19011k2 != null) {
                interfaceC19011k2.mo77558a(r6.f69379z);
            }
            this.f68678a.f69345A = Math.round(r6.f69379z * 0.25f);
            this.f68678a.f69346B = Math.round(r6.f69379z * 0.5f);
            this.f68678a.f69347C = Math.round(r6.f69379z * 0.75f);
            PlayerView.m77794a(this.f68678a, r6.f69379z);
            this.f68678a.f69353I = true;
        }
        PlayerView playerView6 = this.f68678a;
        int i3 = playerView6.f69378y;
        if (i3 > 0 && Math.abs(((long) i3) - playerView6.f69373t.f65696b.mo76669f()) > 500) {
            PlayerView playerView7 = this.f68678a;
            C17762j0 c17762j0 = playerView7.f69373t;
            long j = playerView7.f69378y;
            C17845c c17845c = c17762j0.f65703i;
            if (!c17845c.f66017d.f66011f) {
                c17845c.m76823f();
                c17845c.f66017d.f66011f = true;
                Iterator it = c17845c.f66014a.iterator();
                if (it.hasNext()) {
                    throw AbstractC17758h0.m76671a(it);
                }
            }
            c17762j0.f65696b.m76697a(j);
        }
        if (this.f68678a.isPlaying()) {
            PlayerView playerView8 = this.f68678a;
            if (playerView8.f69357M != null) {
                return;
            }
            playerView8.f69351G = true;
            playerView8.f69369b0 = 0L;
            Thread thread = new Thread(new RunnableC18689o4(playerView8));
            playerView8.f69357M = thread;
            thread.setName("sdm_type_player_progress");
            playerView8.f69357M.start();
        }
    }
}
