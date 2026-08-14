package com.byazt.p378fv;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.fv.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 73})
public final class C7895i extends C7899lg {

    /* JADX INFO: renamed from: a */
    public List<String> f33802a;

    /* JADX INFO: renamed from: vf */
    public List<String> f33803vf;

    public C7895i(List<String> list, List<String> list2) {
        this.f33803vf = list;
        this.f33802a = list2;
    }

    /* JADX INFO: renamed from: com.byazt.fv.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 304})
    public static final class vf {

        /* JADX INFO: renamed from: vf */
        public final List<String> f33805vf = new ArrayList();

        /* JADX INFO: renamed from: a */
        public final List<String> f33804a = new ArrayList();

        /* JADX INFO: renamed from: vf */
        public vf m34930vf(String str, String str2) {
            this.f33805vf.add(str);
            this.f33804a.add(str2);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C7895i m34931vf() {
            return new C7895i(this.f33805vf, this.f33804a);
        }
    }
}
