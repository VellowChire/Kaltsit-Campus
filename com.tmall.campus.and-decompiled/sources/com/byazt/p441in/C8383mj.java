package com.byazt.p441in;

import android.content.Context;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.in.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP, 120})
public class C8383mj {

    /* JADX INFO: renamed from: a */
    public String f36889a;

    /* JADX INFO: renamed from: dt */
    public boolean f36890dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC8387y f36891i;

    /* JADX INFO: renamed from: t */
    public String f36892t;

    /* JADX INFO: renamed from: vf */
    public Context f36893vf;

    /* JADX INFO: renamed from: vf */
    public Context m38376vf() {
        return this.f36893vf;
    }

    /* JADX INFO: renamed from: a */
    public String m38373a() {
        return this.f36889a;
    }

    /* JADX INFO: renamed from: t */
    public boolean m38375t() {
        return this.f36890dt;
    }

    /* JADX INFO: renamed from: dt */
    public InterfaceC8387y m38374dt() {
        return this.f36891i;
    }

    /* JADX INFO: renamed from: com.byazt.in.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final String f36894a;

        /* JADX INFO: renamed from: dt */
        public boolean f36895dt = false;

        /* JADX INFO: renamed from: i */
        public InterfaceC8387y f36896i = null;

        /* JADX INFO: renamed from: t */
        public final String f36897t;

        /* JADX INFO: renamed from: vf */
        public final Context f36898vf;

        public vf(Context context, String str, String str2) {
            this.f36898vf = context;
            this.f36897t = str2;
            this.f36894a = str;
        }

        /* JADX INFO: renamed from: vf */
        public void m38379vf(InterfaceC8387y interfaceC8387y) {
            this.f36896i = interfaceC8387y;
        }

        /* JADX INFO: renamed from: vf */
        public vf m38377vf(boolean z) {
            this.f36895dt = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C8383mj m38378vf() {
            C8383mj c8383mj = new C8383mj();
            c8383mj.f36893vf = this.f36898vf;
            c8383mj.f36889a = this.f36894a;
            c8383mj.f36892t = this.f36897t;
            c8383mj.f36891i = this.f36896i;
            c8383mj.f36890dt = this.f36895dt;
            return c8383mj;
        }
    }
}
