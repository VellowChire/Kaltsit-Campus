package com.byazt.p664sv;

import android.view.View;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sv.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 3})
public class C10052ju {

    /* JADX INFO: renamed from: a */
    public vf f45388a = new vf();

    /* JADX INFO: renamed from: vf */
    public final a f45389vf;

    /* JADX INFO: renamed from: com.byazt.sv.ju$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        int mo48634a();

        /* JADX INFO: renamed from: a */
        int mo48635a(View view);

        /* JADX INFO: renamed from: vf */
        int mo48636vf();

        /* JADX INFO: renamed from: vf */
        int mo48637vf(View view);

        /* JADX INFO: renamed from: vf */
        View mo48638vf(int i);
    }

    public C10052ju(a aVar) {
        this.f45389vf = aVar;
    }

    /* JADX INFO: renamed from: vf */
    public View m48930vf(int i, int i2, int i3, int i4) {
        int iMo48636vf = this.f45389vf.mo48636vf();
        int iMo48634a = this.f45389vf.mo48634a();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewMo48638vf = this.f45389vf.mo48638vf(i);
            this.f45388a.m48935vf(iMo48636vf, iMo48634a, this.f45389vf.mo48637vf(viewMo48638vf), this.f45389vf.mo48635a(viewMo48638vf));
            if (i3 != 0) {
                this.f45388a.m48933vf();
                this.f45388a.m48934vf(i3);
                if (this.f45388a.m48931a()) {
                    return viewMo48638vf;
                }
            }
            if (i4 != 0) {
                this.f45388a.m48933vf();
                this.f45388a.m48934vf(i4);
                if (this.f45388a.m48931a()) {
                    view = viewMo48638vf;
                }
            }
            i += i5;
        }
        return view;
    }

    /* JADX INFO: renamed from: com.byazt.sv.ju$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public int f45390a;

        /* JADX INFO: renamed from: dt */
        public int f45391dt;

        /* JADX INFO: renamed from: i */
        public int f45392i;

        /* JADX INFO: renamed from: t */
        public int f45393t;

        /* JADX INFO: renamed from: vf */
        public int f45394vf = 0;

        /* JADX INFO: renamed from: vf */
        public int m48932vf(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        /* JADX INFO: renamed from: vf */
        public void m48935vf(int i, int i2, int i3, int i4) {
            this.f45390a = i;
            this.f45393t = i2;
            this.f45391dt = i3;
            this.f45392i = i4;
        }

        /* JADX INFO: renamed from: vf */
        public void m48934vf(int i) {
            this.f45394vf = i | this.f45394vf;
        }

        /* JADX INFO: renamed from: vf */
        public void m48933vf() {
            this.f45394vf = 0;
        }

        /* JADX INFO: renamed from: a */
        public boolean m48931a() {
            int i = this.f45394vf;
            if ((i & 7) != 0 && (i & m48932vf(this.f45391dt, this.f45390a)) == 0) {
                return false;
            }
            int i2 = this.f45394vf;
            if ((i2 & 112) != 0 && (i2 & (m48932vf(this.f45391dt, this.f45393t) << 4)) == 0) {
                return false;
            }
            int i3 = this.f45394vf;
            if ((i3 & 1792) != 0 && (i3 & (m48932vf(this.f45392i, this.f45390a) << 8)) == 0) {
                return false;
            }
            int i4 = this.f45394vf;
            return (i4 & 28672) == 0 || (i4 & (m48932vf(this.f45392i, this.f45393t) << 12)) != 0;
        }
    }
}
