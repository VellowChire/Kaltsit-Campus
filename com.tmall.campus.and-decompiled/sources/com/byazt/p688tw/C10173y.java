package com.byazt.p688tw;

import androidx.annotation.Nullable;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.tw.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 845, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10173y {

    /* JADX INFO: renamed from: a */
    public String f45983a;

    /* JADX INFO: renamed from: dt */
    public boolean f45984dt;

    /* JADX INFO: renamed from: t */
    public boolean f45985t;

    /* JADX INFO: renamed from: vf */
    public boolean f45986vf;

    private C10173y(vf vfVar) {
        this.f45986vf = vfVar.f45990vf;
        this.f45983a = vfVar.f45987a;
        this.f45985t = vfVar.f45989t;
        this.f45984dt = vfVar.f45988dt;
    }

    /* JADX INFO: renamed from: com.byazt.tw.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 845, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public boolean f45990vf = false;

        /* JADX INFO: renamed from: a */
        public String f45987a = null;

        /* JADX INFO: renamed from: t */
        public boolean f45989t = false;

        /* JADX INFO: renamed from: dt */
        public boolean f45988dt = false;

        /* JADX INFO: renamed from: vf */
        public vf m49659vf(boolean z) {
            this.f45990vf = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m49658vf(String str) {
            this.f45987a = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m49656a(boolean z) {
            this.f45989t = z;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m49657t(boolean z) {
            this.f45988dt = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C10173y m49660vf() {
            return new C10173y(this);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    public String m49651vf() {
        return this.f45983a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m49648a() {
        return this.f45986vf;
    }

    /* JADX INFO: renamed from: t */
    public boolean m49650t() {
        return this.f45985t;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m49649dt() {
        return this.f45984dt;
    }
}
