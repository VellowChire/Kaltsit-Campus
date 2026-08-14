package com.smartdigimkt.p1396r1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.smartdigimkt.p1415u1.InterfaceC19011k;
import com.smartdigimkt.sdk.basead.p1406ui.PlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.l4 */
/* JADX INFO: loaded from: classes6.dex */
public final class HandlerC18665l4 extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerView f68638a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC18665l4(PlayerView playerView, Looper looper) {
        super(looper);
        this.f68638a = playerView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        InterfaceC19011k interfaceC19011k;
        PlayerView playerView = this.f68638a;
        String str = PlayerView.TAG;
        InterfaceC19011k interfaceC19011k2 = playerView.f69522o;
        if (interfaceC19011k2 == null) {
            return;
        }
        playerView.f69378y = message.what;
        if (!playerView.f69352H && !playerView.f69519l) {
            playerView.f69352H = true;
            interfaceC19011k2.mo77565f();
            this.f68638a.m77796a(202);
        }
        InterfaceC19011k interfaceC19011k3 = this.f68638a.f69522o;
        if (interfaceC19011k3 != null) {
            interfaceC19011k3.mo77561b(r6.f69378y);
        }
        PlayerView playerView2 = this.f68638a;
        if (!playerView2.f69348D && playerView2.f69378y >= playerView2.f69345A) {
            playerView2.f69348D = true;
            InterfaceC19011k interfaceC19011k4 = playerView2.f69522o;
            if (interfaceC19011k4 != null) {
                interfaceC19011k4.mo77557a(25);
            }
            this.f68638a.m77796a(203);
        } else if (!playerView2.f69349E && playerView2.f69378y >= playerView2.f69346B) {
            playerView2.f69349E = true;
            InterfaceC19011k interfaceC19011k5 = playerView2.f69522o;
            if (interfaceC19011k5 != null) {
                interfaceC19011k5.mo77557a(50);
            }
            this.f68638a.m77796a(204);
        } else if (!playerView2.f69350F && playerView2.f69378y >= playerView2.f69347C) {
            playerView2.f69350F = true;
            InterfaceC19011k interfaceC19011k6 = playerView2.f69522o;
            if (interfaceC19011k6 != null) {
                interfaceC19011k6.mo77557a(75);
            }
            this.f68638a.m77796a(205);
        }
        PlayerView playerView3 = this.f68638a;
        if (playerView3.f69370c0 || !playerView3.f69359O || playerView3.f69378y < playerView3.f69360P || (interfaceC19011k = playerView3.f69522o) == null) {
            return;
        }
        playerView3.f69359O = false;
        interfaceC19011k.mo77564e();
    }
}
