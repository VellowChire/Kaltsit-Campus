package com.byazt.p259aj;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.aj.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME, 63})
public class C6983a {

    /* JADX INFO: renamed from: a */
    public String f28244a;

    /* JADX INFO: renamed from: dt */
    public String f28245dt;

    /* JADX INFO: renamed from: fo */
    public int f28246fo;

    /* JADX INFO: renamed from: g */
    public View f28247g;

    /* JADX INFO: renamed from: i */
    public String f28248i;

    /* JADX INFO: renamed from: mj */
    public Drawable f28249mj;

    /* JADX INFO: renamed from: t */
    public String f28250t;

    /* JADX INFO: renamed from: vf */
    public Context f28251vf;

    /* JADX INFO: renamed from: w */
    public boolean f28252w;

    /* JADX INFO: renamed from: y */
    public a f28253y;

    /* JADX INFO: renamed from: com.byazt.aj.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo26742a(DialogInterface dialogInterface);

        /* JADX INFO: renamed from: t */
        void mo26743t(DialogInterface dialogInterface);

        /* JADX INFO: renamed from: vf */
        void mo26744vf(DialogInterface dialogInterface);
    }

    private C6983a(vf vfVar) {
        this.f28252w = true;
        this.f28251vf = vfVar.f28260t;
        this.f28244a = vfVar.f28255dt;
        this.f28250t = vfVar.f28258i;
        this.f28245dt = vfVar.f28262w;
        this.f28248i = vfVar.f28259mj;
        this.f28252w = vfVar.f28263y;
        this.f28249mj = vfVar.f28257g;
        this.f28253y = vfVar.f28256fo;
        this.f28247g = vfVar.f28261vf;
        this.f28246fo = vfVar.f28254a;
    }

    /* JADX INFO: renamed from: com.byazt.aj.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME, 108})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public int f28254a;

        /* JADX INFO: renamed from: dt */
        public String f28255dt;

        /* JADX INFO: renamed from: fo */
        public a f28256fo;

        /* JADX INFO: renamed from: g */
        public Drawable f28257g;

        /* JADX INFO: renamed from: i */
        public String f28258i;

        /* JADX INFO: renamed from: mj */
        public String f28259mj;

        /* JADX INFO: renamed from: t */
        public Context f28260t;

        /* JADX INFO: renamed from: vf */
        public View f28261vf;

        /* JADX INFO: renamed from: w */
        public String f28262w;

        /* JADX INFO: renamed from: y */
        public boolean f28263y;

        public vf(Context context) {
            this.f28260t = context;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26759vf(String str) {
            this.f28255dt = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m26753a(String str) {
            this.f28258i = str;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m26755t(String str) {
            this.f28262w = str;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m26754dt(String str) {
            this.f28259mj = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26760vf(boolean z) {
            this.f28263y = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26757vf(Drawable drawable) {
            this.f28257g = drawable;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26758vf(a aVar) {
            this.f28256fo = aVar;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26756vf(int i) {
            this.f28254a = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C6983a m26761vf() {
            return new C6983a(this);
        }
    }
}
