package com.byazt.p600qa;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.qa.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 50, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C9559z {

    /* JADX INFO: renamed from: a */
    public final String[] f42888a;

    /* JADX INFO: renamed from: dt */
    public final String f42889dt;

    /* JADX INFO: renamed from: i */
    public final String f42890i;

    /* JADX INFO: renamed from: mj */
    public final String f42891mj;

    /* JADX INFO: renamed from: t */
    public final String[] f42892t;

    /* JADX INFO: renamed from: vf */
    public final String f42893vf;

    /* JADX INFO: renamed from: w */
    public final String f42894w;

    private C9559z(vf vfVar) {
        this.f42893vf = vfVar.f42900vf;
        this.f42888a = vfVar.f42895a;
        this.f42892t = vfVar.f42899t;
        this.f42889dt = vfVar.f42896dt;
        this.f42890i = vfVar.f42897i;
        this.f42894w = vfVar.f42901w;
        this.f42891mj = vfVar.f42898mj;
    }

    /* JADX INFO: renamed from: com.byazt.qa.z$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 50, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String[] f42895a;

        /* JADX INFO: renamed from: dt */
        public String f42896dt;

        /* JADX INFO: renamed from: i */
        public String f42897i;

        /* JADX INFO: renamed from: mj */
        public String f42898mj;

        /* JADX INFO: renamed from: t */
        public String[] f42899t;

        /* JADX INFO: renamed from: vf */
        public String f42900vf;

        /* JADX INFO: renamed from: w */
        public String f42901w;

        /* JADX INFO: renamed from: vf */
        public vf m45850vf(String str) {
            this.f42900vf = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m45851vf(String[] strArr) {
            this.f42895a = strArr;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m45847a(String[] strArr) {
            this.f42899t = strArr;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m45846a(String str) {
            this.f42896dt = str;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m45849t(String str) {
            this.f42897i = str;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m45848dt(String str) {
            this.f42898mj = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C9559z m45852vf() {
            return new C9559z(this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m45838vf() {
        return this.f42893vf;
    }

    /* JADX INFO: renamed from: a */
    public String[] m45835a() {
        return this.f42888a;
    }

    /* JADX INFO: renamed from: t */
    public String m45837t() {
        return this.f42889dt;
    }

    /* JADX INFO: renamed from: dt */
    public String m45836dt() {
        return this.f42890i;
    }

    /* JADX INFO: renamed from: vf */
    public static C9559z m45834vf(int i) {
        return C9553l.m45817vf(i);
    }
}
