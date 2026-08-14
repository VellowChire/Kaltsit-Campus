package com.byazt.p321de;

import androidx.annotation.NonNull;
import com.byazt.fim.C7774dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p798yv.C11004vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.de.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, 88})
public class C7494fo {

    /* JADX INFO: renamed from: a */
    public final int f31788a;

    /* JADX INFO: renamed from: dt */
    public final int f31789dt;

    /* JADX INFO: renamed from: fo */
    public final int f31790fo;

    /* JADX INFO: renamed from: g */
    public final int f31791g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final Map<String, Integer> f31792h;

    /* JADX INFO: renamed from: i */
    public final int f31793i;

    /* JADX INFO: renamed from: ju */
    public final int f31794ju;

    /* JADX INFO: renamed from: l */
    public final int f31795l;

    /* JADX INFO: renamed from: mj */
    public final int f31796mj;

    /* JADX INFO: renamed from: t */
    public final int f31797t;

    /* JADX INFO: renamed from: vf */
    public final int f31798vf;

    /* JADX INFO: renamed from: w */
    public final int f31799w;

    /* JADX INFO: renamed from: y */
    public final int f31800y;

    /* JADX INFO: renamed from: z */
    public final int f31801z;

    /* JADX INFO: renamed from: com.byazt.de.fo$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_VOICE_IN_PREPARE})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public int f31802a;

        /* JADX INFO: renamed from: dt */
        public int f31803dt;

        /* JADX INFO: renamed from: fo */
        public int f31804fo;

        /* JADX INFO: renamed from: g */
        public int f31805g;

        /* JADX INFO: renamed from: h */
        @NonNull
        public Map<String, Integer> f31806h;

        /* JADX INFO: renamed from: i */
        public int f31807i;

        /* JADX INFO: renamed from: ju */
        public int f31808ju;

        /* JADX INFO: renamed from: l */
        public int f31809l;

        /* JADX INFO: renamed from: mj */
        public int f31810mj;

        /* JADX INFO: renamed from: t */
        public int f31811t;

        /* JADX INFO: renamed from: vf */
        public int f31812vf;

        /* JADX INFO: renamed from: w */
        public int f31813w;

        /* JADX INFO: renamed from: y */
        public int f31814y;

        /* JADX INFO: renamed from: z */
        public int f31815z;

        public vf(int i) {
            this.f31806h = Collections.emptyMap();
            this.f31812vf = i;
            this.f31806h = new HashMap();
        }

        @NonNull
        /* JADX INFO: renamed from: vf */
        public vf m32051vf(int i) {
            this.f31802a = i;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public vf m32044a(int i) {
            this.f31805g = i;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: t */
        public vf m32050t(int i) {
            this.f31804fo = i;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: dt */
        public vf m32045dt(int i) {
            this.f31815z = i;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: i */
        public vf m32048i(int i) {
            this.f31809l = i;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: w */
        public vf m32054w(int i) {
            this.f31813w = i;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: mj */
        public vf m32049mj(int i) {
            this.f31814y = i;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: y */
        public vf m32055y(int i) {
            this.f31810mj = i;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: g */
        public vf m32047g(int i) {
            this.f31811t = i;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: fo */
        public vf m32046fo(int i) {
            this.f31803dt = i;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: z */
        public vf m32056z(int i) {
            this.f31807i = i;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: vf */
        public vf m32052vf(Map<String, Integer> map) {
            if (map != null) {
                this.f31806h = new HashMap(map);
            }
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: vf */
        public C7494fo m32053vf() {
            return new C7494fo(this);
        }
    }

    public C7494fo(@NonNull vf vfVar) {
        this.f31798vf = vfVar.f31812vf;
        this.f31788a = vfVar.f31802a;
        this.f31797t = vfVar.f31811t;
        this.f31789dt = vfVar.f31803dt;
        this.f31793i = vfVar.f31807i;
        this.f31799w = vfVar.f31813w;
        this.f31796mj = vfVar.f31810mj;
        this.f31800y = vfVar.f31814y;
        this.f31792h = vfVar.f31806h;
        this.f31791g = vfVar.f31804fo;
        this.f31790fo = vfVar.f31815z;
        this.f31801z = vfVar.f31809l;
        this.f31795l = vfVar.f31805g;
        this.f31794ju = vfVar.f31808ju;
    }

    /* JADX INFO: renamed from: vf */
    public static C7494fo m32042vf(C7774dt c7774dt) {
        if (c7774dt == null) {
            return null;
        }
        vf vfVar = new vf(c7774dt.m34273vf());
        vfVar.m32051vf(c7774dt.m34264a()).m32046fo(c7774dt.m34265dt()).m32047g(c7774dt.m34272t()).m32050t(c7774dt.m34267g()).m32045dt(c7774dt.m34266fo()).m32048i(c7774dt.m34276z()).m32054w(c7774dt.m34274w()).m32055y(c7774dt.m34271mj()).m32056z(c7774dt.m34268i()).m32044a(c7774dt.m34270l()).m32049mj(c7774dt.m34275y()).m32052vf(c7774dt.m34269ju());
        return vfVar.m32053vf();
    }

    /* JADX INFO: renamed from: vf */
    public static C11004vf m32043vf(C7494fo c7494fo) {
        if (c7494fo != null) {
            return new C11004vf(c7494fo);
        }
        return null;
    }
}
