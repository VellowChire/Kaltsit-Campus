package com.smartdigimkt.p1360l2;

import android.text.TextUtils;
import com.smartdigimkt.p1303c2.C17605q;
import com.smartdigimkt.p1315e0.AbstractC17746b0;
import com.smartdigimkt.p1315e0.C17755g;
import com.smartdigimkt.sdk.basead.p1406ui.simpleview.SimplePlayer;

/* JADX INFO: renamed from: com.smartdigimkt.l2.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18187d extends AbstractC17746b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SimplePlayer f67587a;

    public C18187d(SimplePlayer simplePlayer) {
        this.f67587a = simplePlayer;
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17748c0
    /* JADX INFO: renamed from: a */
    public final void mo76657a(C17755g c17755g) {
        boolean z;
        if (c17755g != null) {
            z = c17755g.f65678a == 0;
            if (c17755g.getCause() != null && !TextUtils.isEmpty(c17755g.getCause().getMessage())) {
                c17755g.getCause().getMessage();
            }
        } else {
            z = false;
        }
        SimplePlayer simplePlayer = this.f67587a;
        if (!simplePlayer.f69833f || !z) {
            String str = SimplePlayer.TAG;
            return;
        }
        String str2 = SimplePlayer.TAG;
        simplePlayer.f69833f = false;
        simplePlayer.f69828a.m76690a(simplePlayer.f69829b);
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17748c0
    /* JADX INFO: renamed from: a */
    public final void mo76656a(int i) {
        String str = SimplePlayer.TAG;
        if (i != 3) {
            return;
        }
        SimplePlayer simplePlayer = this.f67587a;
        simplePlayer.f69836i = true;
        InterfaceC18189f interfaceC18189f = simplePlayer.f69837j;
        if (interfaceC18189f != null) {
            ((C17605q) interfaceC18189f).f65282a.f65290s = true;
        }
    }
}
