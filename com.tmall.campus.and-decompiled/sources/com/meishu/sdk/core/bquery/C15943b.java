package com.meishu.sdk.core.bquery;

import android.media.MediaPlayer;
import com.meishu.sdk.meishu_ad.view.player.C16288c;

/* JADX INFO: renamed from: com.meishu.sdk.core.bquery.b */
/* JADX INFO: compiled from: AbstractBQuery.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15943b implements C16288c.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC15949h f59804a;

    public C15943b(AbstractC15946e abstractC15946e, InterfaceC15949h interfaceC15949h) {
        this.f59804a = interfaceC15949h;
    }

    /* JADX INFO: renamed from: a */
    public void m71664a(String str, MediaPlayer mediaPlayer) {
        InterfaceC15949h interfaceC15949h = this.f59804a;
        if (interfaceC15949h != null) {
            interfaceC15949h.mo71665a(str, mediaPlayer, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m71663a() {
        InterfaceC15949h interfaceC15949h = this.f59804a;
        if (interfaceC15949h != null) {
            interfaceC15949h.onFail(0, "mediaPlayer loadVideo error");
        }
    }
}
