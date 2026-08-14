package com.byazt.p688tw;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.tw.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 845, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C10166l {

    /* JADX INFO: renamed from: a */
    public int f45927a;

    /* JADX INFO: renamed from: dt */
    public boolean f45928dt;

    /* JADX INFO: renamed from: g */
    public String f45929g;

    /* JADX INFO: renamed from: i */
    public int[] f45930i;

    /* JADX INFO: renamed from: mj */
    public String f45931mj;

    /* JADX INFO: renamed from: t */
    public boolean f45932t;

    /* JADX INFO: renamed from: vf */
    public boolean f45933vf;

    /* JADX INFO: renamed from: w */
    public String[] f45934w;

    /* JADX INFO: renamed from: y */
    public Map<String, String> f45935y;

    private C10166l(vf vfVar) {
        this.f45933vf = vfVar.f45942vf;
        this.f45927a = vfVar.f45936a;
        this.f45932t = vfVar.f45941t;
        this.f45928dt = vfVar.f45937dt;
        this.f45930i = vfVar.f45939i;
        this.f45934w = vfVar.f45943w;
        this.f45931mj = vfVar.f45940mj;
        this.f45935y = vfVar.f45944y;
        this.f45929g = vfVar.f45938g;
    }

    /* JADX INFO: renamed from: com.byazt.tw.l$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 845, 846})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public boolean f45942vf = false;

        /* JADX INFO: renamed from: a */
        public int f45936a = 0;

        /* JADX INFO: renamed from: t */
        public boolean f45941t = true;

        /* JADX INFO: renamed from: dt */
        public boolean f45937dt = false;

        /* JADX INFO: renamed from: i */
        public int[] f45939i = {4, 3, 5};

        /* JADX INFO: renamed from: w */
        public String[] f45943w = new String[0];

        /* JADX INFO: renamed from: mj */
        public String f45940mj = "";

        /* JADX INFO: renamed from: y */
        public final Map<String, String> f45944y = new HashMap();

        /* JADX INFO: renamed from: g */
        public String f45938g = "";

        /* JADX INFO: renamed from: vf */
        public vf m49583vf(boolean z) {
            this.f45942vf = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m49580vf(int i) {
            this.f45936a = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m49579a(boolean z) {
            this.f45941t = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m49584vf(@NonNull int... iArr) {
            this.f45939i = iArr;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m49581vf(@NonNull String str) {
            this.f45940mj = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m49582vf(@NonNull Map<String, String> map) {
            this.f45944y.putAll(map);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m49578a(@NonNull String str) {
            this.f45938g = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C10166l m49585vf() {
            return new C10166l(this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m49566vf() {
        return this.f45933vf;
    }

    /* JADX INFO: renamed from: a */
    public int m49560a() {
        return this.f45927a;
    }

    /* JADX INFO: renamed from: t */
    public boolean m49565t() {
        return this.f45932t;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m49561dt() {
        return this.f45928dt;
    }

    /* JADX INFO: renamed from: i */
    public int[] m49563i() {
        return this.f45930i;
    }

    @Nullable
    /* JADX INFO: renamed from: w */
    public String[] m49567w() {
        return this.f45934w;
    }

    @Nullable
    /* JADX INFO: renamed from: mj */
    public String m49564mj() {
        return this.f45931mj;
    }

    @NonNull
    /* JADX INFO: renamed from: y */
    public Map<String, String> m49568y() {
        return this.f45935y;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public String m49562g() {
        return this.f45929g;
    }
}
