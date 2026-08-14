package com.byazt.p271az;

import android.util.SparseArray;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.sto.AbstractViewOnClickListenerC10009dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.e */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU})
public class C7072e implements InterfaceC8047t {

    /* JADX INFO: renamed from: a */
    public final float f28926a;

    /* JADX INFO: renamed from: c */
    public JSONObject f28927c;

    /* JADX INFO: renamed from: cz */
    public SparseArray<AbstractViewOnClickListenerC10009dt.vf> f28928cz;

    /* JADX INFO: renamed from: dt */
    public final float f28929dt;

    /* JADX INFO: renamed from: fo */
    public final int f28930fo;

    /* JADX INFO: renamed from: g */
    public final int f28931g;

    /* JADX INFO: renamed from: h */
    public final String f28932h;

    /* JADX INFO: renamed from: i */
    public final long f28933i;

    /* JADX INFO: renamed from: jq */
    public String f28934jq;

    /* JADX INFO: renamed from: ju */
    public final String f28935ju;

    /* JADX INFO: renamed from: l */
    public final String f28936l;

    /* JADX INFO: renamed from: lg */
    public final boolean f28937lg;

    /* JADX INFO: renamed from: mj */
    public final int f28938mj;

    /* JADX INFO: renamed from: qa */
    public final byte f28939qa;

    /* JADX INFO: renamed from: t */
    public final float f28940t;

    /* JADX INFO: renamed from: tn */
    public int f28941tn;

    /* JADX INFO: renamed from: vf */
    public final float f28942vf;

    /* JADX INFO: renamed from: w */
    public final long f28943w;

    /* JADX INFO: renamed from: y */
    public final int f28944y;

    /* JADX INFO: renamed from: z */
    public final String f28945z;

    private C7072e(vf vfVar) {
        this.f28941tn = -1;
        this.f28942vf = vfVar.f28958mj;
        this.f28926a = vfVar.f28963w;
        this.f28940t = vfVar.f28953i;
        this.f28929dt = vfVar.f28949dt;
        this.f28933i = vfVar.f28960t;
        this.f28943w = vfVar.f28946a;
        this.f28938mj = vfVar.f28964y;
        this.f28944y = vfVar.f28951g;
        this.f28931g = vfVar.f28950fo;
        this.f28930fo = vfVar.f28965z;
        this.f28945z = vfVar.f28956l;
        this.f28928cz = vfVar.f28962vf;
        this.f28937lg = vfVar.f28959qa;
        this.f28927c = vfVar.f28948cz;
        this.f28936l = vfVar.f28955ju;
        this.f28935ju = vfVar.f28952h;
        this.f28932h = vfVar.f28957lg;
        this.f28934jq = vfVar.f28954jq;
        this.f28941tn = vfVar.f28961tn;
        this.f28939qa = vfVar.f28947c;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m27781vf() {
        if (this.f28927c == null) {
            this.f28927c = new JSONObject();
        }
        return this.f28927c;
    }

    /* JADX INFO: renamed from: com.byazt.az.e$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 675})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public long f28946a;

        /* JADX INFO: renamed from: cz */
        public JSONObject f28948cz;

        /* JADX INFO: renamed from: dt */
        public float f28949dt;

        /* JADX INFO: renamed from: fo */
        public int f28950fo;

        /* JADX INFO: renamed from: g */
        public int f28951g;

        /* JADX INFO: renamed from: h */
        public String f28952h;

        /* JADX INFO: renamed from: i */
        public float f28953i;

        /* JADX INFO: renamed from: jq */
        public String f28954jq;

        /* JADX INFO: renamed from: ju */
        public String f28955ju;

        /* JADX INFO: renamed from: l */
        public String f28956l;

        /* JADX INFO: renamed from: lg */
        public String f28957lg;

        /* JADX INFO: renamed from: mj */
        public float f28958mj;

        /* JADX INFO: renamed from: qa */
        public boolean f28959qa;

        /* JADX INFO: renamed from: t */
        public long f28960t;

        /* JADX INFO: renamed from: w */
        public float f28963w;

        /* JADX INFO: renamed from: y */
        public int f28964y;

        /* JADX INFO: renamed from: z */
        public int f28965z;

        /* JADX INFO: renamed from: vf */
        public SparseArray<AbstractViewOnClickListenerC10009dt.vf> f28962vf = new SparseArray<>();

        /* JADX INFO: renamed from: tn */
        public int f28961tn = -1;

        /* JADX INFO: renamed from: c */
        public byte f28947c = 0;

        /* JADX INFO: renamed from: vf */
        public vf m27813vf(byte b) {
            this.f28947c = b;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27820vf(boolean z) {
            this.f28959qa = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27816vf(long j) {
            this.f28946a = j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m27803a(long j) {
            this.f28960t = j;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27814vf(float f) {
            this.f28949dt = f;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m27801a(float f) {
            this.f28953i = f;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m27810t(float f) {
            this.f28963w = f;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m27805dt(float f) {
            this.f28958mj = f;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27815vf(int i) {
            this.f28964y = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m27802a(int i) {
            this.f28951g = i;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m27811t(int i) {
            this.f28950fo = i;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m27806dt(int i) {
            this.f28965z = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27818vf(String str) {
            this.f28956l = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27817vf(SparseArray<AbstractViewOnClickListenerC10009dt.vf> sparseArray) {
            this.f28962vf = sparseArray;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m27819vf(JSONObject jSONObject) {
            this.f28948cz = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m27804a(String str) {
            this.f28955ju = str;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m27812t(String str) {
            this.f28952h = str;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m27807dt(String str) {
            this.f28957lg = str;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m27809i(String str) {
            this.f28954jq = str;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m27808i(int i) {
            this.f28961tn = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C7072e m27821vf() {
            return new C7072e(this);
        }
    }
}
