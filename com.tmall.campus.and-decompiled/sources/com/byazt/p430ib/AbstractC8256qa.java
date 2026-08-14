package com.byazt.p430ib;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: renamed from: com.byazt.ib.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 50})
public abstract class AbstractC8256qa {

    /* JADX INFO: renamed from: vf */
    public static final AbstractC8256qa f36179vf = new AbstractC8256qa() { // from class: com.byazt.ib.qa.1
    };

    /* JADX INFO: renamed from: com.byazt.ib.qa$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        AbstractC8256qa mo37581vf(InterfaceC8245i interfaceC8245i);
    }

    /* JADX INFO: renamed from: vf */
    public void mo37579vf(InterfaceC8245i interfaceC8245i, IOException iOException) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo37580vf(InterfaceC8245i interfaceC8245i, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC8240e enumC8240e, IOException iOException) {
    }

    /* JADX INFO: renamed from: vf */
    public static vf m37578vf(AbstractC8256qa abstractC8256qa) {
        return new vf() { // from class: com.byazt.ib.qa.2
            @Override // com.byazt.p430ib.AbstractC8256qa.vf
            /* JADX INFO: renamed from: vf */
            public AbstractC8256qa mo37581vf(InterfaceC8245i interfaceC8245i) {
                return AbstractC8256qa.this;
            }
        };
    }
}
