package com.byazt.p320dd;

import com.byazt.p297cd.C7333vf;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7350fo;
import com.byazt.p302ci.C7355l;
import com.byazt.p302ci.C7361z;
import com.byazt.p433if.C8317w;
import com.byazt.p436ii.C8335fo;
import com.byazt.p448iu.C8444vf;
import com.byazt.p448iu.C8446y;
import com.byazt.p448iu.InterfaceC8442t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.byazt.dd.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7490y {

    /* JADX INFO: renamed from: a */
    public final C8317w f31743a;

    /* JADX INFO: renamed from: c */
    public final List<C7333vf<Float>> f31744c;

    /* JADX INFO: renamed from: cp */
    public final boolean f31745cp;

    /* JADX INFO: renamed from: cz */
    public final C7350fo f31746cz;

    /* JADX INFO: renamed from: dt */
    public final long f31747dt;

    /* JADX INFO: renamed from: e */
    public final C8335fo f31748e;

    /* JADX INFO: renamed from: fo */
    public final int f31749fo;

    /* JADX INFO: renamed from: g */
    public final C7355l f31750g;

    /* JADX INFO: renamed from: h */
    public final float f31751h;

    /* JADX INFO: renamed from: i */
    public final vf f31752i;

    /* JADX INFO: renamed from: jq */
    public final C7361z f31753jq;

    /* JADX INFO: renamed from: ju */
    public final float f31754ju;

    /* JADX INFO: renamed from: l */
    public final int f31755l;

    /* JADX INFO: renamed from: lg */
    public final float f31756lg;

    /* JADX INFO: renamed from: mj */
    public final String f31757mj;

    /* JADX INFO: renamed from: ot */
    public final a f31758ot;

    /* JADX INFO: renamed from: p */
    public final C8444vf f31759p;

    /* JADX INFO: renamed from: qa */
    public final float f31760qa;

    /* JADX INFO: renamed from: t */
    public final String f31761t;

    /* JADX INFO: renamed from: tn */
    public final C7348a f31762tn;

    /* JADX INFO: renamed from: vf */
    public final List<InterfaceC8442t> f31763vf;

    /* JADX INFO: renamed from: w */
    public final long f31764w;

    /* JADX INFO: renamed from: y */
    public final List<C8446y> f31765y;

    /* JADX INFO: renamed from: z */
    public final int f31766z;

    /* JADX INFO: renamed from: com.byazt.dd.y$a */
    public enum a {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    /* JADX INFO: renamed from: com.byazt.dd.y$vf */
    public enum vf {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public C7490y(List<InterfaceC8442t> list, C8317w c8317w, String str, long j, vf vfVar, long j2, String str2, List<C8446y> list2, C7355l c7355l, int i, int i2, int i3, float f, float f2, float f3, float f4, C7350fo c7350fo, C7361z c7361z, List<C7333vf<Float>> list3, a aVar, C7348a c7348a, boolean z, C8444vf c8444vf, C8335fo c8335fo) {
        this.f31763vf = list;
        this.f31743a = c8317w;
        this.f31761t = str;
        this.f31747dt = j;
        this.f31752i = vfVar;
        this.f31764w = j2;
        this.f31757mj = str2;
        this.f31765y = list2;
        this.f31750g = c7355l;
        this.f31749fo = i;
        this.f31766z = i2;
        this.f31755l = i3;
        this.f31754ju = f;
        this.f31751h = f2;
        this.f31756lg = f3;
        this.f31760qa = f4;
        this.f31746cz = c7350fo;
        this.f31753jq = c7361z;
        this.f31744c = list3;
        this.f31758ot = aVar;
        this.f31762tn = c7348a;
        this.f31745cp = z;
        this.f31759p = c8444vf;
        this.f31748e = c8335fo;
    }

    /* JADX INFO: renamed from: vf */
    public C8317w m32033vf() {
        return this.f31743a;
    }

    /* JADX INFO: renamed from: a */
    public float m32013a() {
        return this.f31754ju;
    }

    /* JADX INFO: renamed from: t */
    public float m32031t() {
        return this.f31751h / this.f31743a.m38059jq();
    }

    /* JADX INFO: renamed from: dt */
    public List<C7333vf<Float>> m32017dt() {
        return this.f31744c;
    }

    /* JADX INFO: renamed from: i */
    public long m32022i() {
        return this.f31747dt;
    }

    /* JADX INFO: renamed from: w */
    public String m32035w() {
        return this.f31761t;
    }

    /* JADX INFO: renamed from: mj */
    public String m32027mj() {
        return this.f31757mj;
    }

    /* JADX INFO: renamed from: y */
    public float m32036y() {
        return this.f31756lg;
    }

    /* JADX INFO: renamed from: g */
    public float m32020g() {
        return this.f31760qa;
    }

    /* JADX INFO: renamed from: fo */
    public List<C8446y> m32019fo() {
        return this.f31765y;
    }

    /* JADX INFO: renamed from: z */
    public vf m32037z() {
        return this.f31752i;
    }

    /* JADX INFO: renamed from: l */
    public a m32025l() {
        return this.f31758ot;
    }

    /* JADX INFO: renamed from: ju */
    public long m32024ju() {
        return this.f31764w;
    }

    /* JADX INFO: renamed from: h */
    public List<InterfaceC8442t> m32021h() {
        return this.f31763vf;
    }

    /* JADX INFO: renamed from: lg */
    public C7355l m32026lg() {
        return this.f31750g;
    }

    /* JADX INFO: renamed from: qa */
    public int m32030qa() {
        return this.f31755l;
    }

    /* JADX INFO: renamed from: cz */
    public int m32016cz() {
        return this.f31766z;
    }

    /* JADX INFO: renamed from: jq */
    public int m32023jq() {
        return this.f31749fo;
    }

    /* JADX INFO: renamed from: tn */
    public C7350fo m32032tn() {
        return this.f31746cz;
    }

    /* JADX INFO: renamed from: c */
    public C7361z m32014c() {
        return this.f31753jq;
    }

    /* JADX INFO: renamed from: ot */
    public C7348a m32028ot() {
        return this.f31762tn;
    }

    public String toString() {
        return m32034vf("");
    }

    /* JADX INFO: renamed from: cp */
    public boolean m32015cp() {
        return this.f31745cp;
    }

    /* JADX INFO: renamed from: p */
    public C8444vf m32029p() {
        return this.f31759p;
    }

    /* JADX INFO: renamed from: e */
    public C8335fo m32018e() {
        return this.f31748e;
    }

    /* JADX INFO: renamed from: vf */
    public String m32034vf(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(m32035w());
        sb.append("\n");
        C7490y c7490yM38068vf = this.f31743a.m38068vf(m32024ju());
        if (c7490yM38068vf != null) {
            sb.append("\t\tParents: ");
            sb.append(c7490yM38068vf.m32035w());
            C7490y c7490yM38068vf2 = this.f31743a.m38068vf(c7490yM38068vf.m32024ju());
            while (c7490yM38068vf2 != null) {
                sb.append("->");
                sb.append(c7490yM38068vf2.m32035w());
                c7490yM38068vf2 = this.f31743a.m38068vf(c7490yM38068vf2.m32024ju());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!m32019fo().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(m32019fo().size());
            sb.append("\n");
        }
        if (m32023jq() != 0 && m32016cz() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(m32023jq()), Integer.valueOf(m32016cz()), Integer.valueOf(m32030qa())));
        }
        if (!this.f31763vf.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (InterfaceC8442t interfaceC8442t : this.f31763vf) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(interfaceC8442t);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
