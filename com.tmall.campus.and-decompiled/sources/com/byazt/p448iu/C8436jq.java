package com.byazt.p448iu;

import android.graphics.Paint;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7349dt;
import com.byazt.p302ci.C7358vf;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p527mr.C8964c;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.iu.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, 181})
public class C8436jq implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final C7348a f37112a;

    /* JADX INFO: renamed from: dt */
    public final C7358vf f37113dt;

    /* JADX INFO: renamed from: fo */
    public final boolean f37114fo;

    /* JADX INFO: renamed from: g */
    public final float f37115g;

    /* JADX INFO: renamed from: i */
    public final C7349dt f37116i;

    /* JADX INFO: renamed from: mj */
    public final vf f37117mj;

    /* JADX INFO: renamed from: t */
    public final List<C7348a> f37118t;

    /* JADX INFO: renamed from: vf */
    public final String f37119vf;

    /* JADX INFO: renamed from: w */
    public final C7348a f37120w;

    /* JADX INFO: renamed from: y */
    public final a f37121y;

    /* JADX INFO: renamed from: com.byazt.iu.jq$vf */
    public enum vf {
        BUTT,
        ROUND,
        UNKNOWN;

        /* JADX INFO: renamed from: vf */
        public Paint.Cap m38570vf() {
            int i = AnonymousClass1.f37123vf[ordinal()];
            if (i == 1) {
                return Paint.Cap.BUTT;
            }
            if (i == 2) {
                return Paint.Cap.ROUND;
            }
            return Paint.Cap.SQUARE;
        }
    }

    /* JADX INFO: renamed from: com.byazt.iu.jq$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 1111, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_INFOS})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37122a;

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f37123vf;

        static {
            int[] iArr = new int[a.values().length];
            f37122a = iArr;
            try {
                iArr[a.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37122a[a.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37122a[a.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[vf.values().length];
            f37123vf = iArr2;
            try {
                iArr2[vf.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37123vf[vf.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37123vf[vf.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.iu.jq$a */
    public enum a {
        MITER,
        ROUND,
        BEVEL;

        /* JADX INFO: renamed from: vf */
        public Paint.Join m38569vf() {
            int i = AnonymousClass1.f37122a[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public C8436jq(String str, C7348a c7348a, List<C7348a> list, C7358vf c7358vf, C7349dt c7349dt, C7348a c7348a2, vf vfVar, a aVar, float f, boolean z) {
        this.f37119vf = str;
        this.f37112a = c7348a;
        this.f37118t = list;
        this.f37113dt = c7358vf;
        this.f37116i = c7349dt;
        this.f37120w = c7348a2;
        this.f37117mj = vfVar;
        this.f37121y = aVar;
        this.f37115g = f;
        this.f37114fo = z;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8964c(c8318y, abstractC7487t, this);
    }

    /* JADX INFO: renamed from: vf */
    public String m38566vf() {
        return this.f37119vf;
    }

    /* JADX INFO: renamed from: a */
    public C7358vf m38559a() {
        return this.f37113dt;
    }

    /* JADX INFO: renamed from: t */
    public C7349dt m38565t() {
        return this.f37116i;
    }

    /* JADX INFO: renamed from: dt */
    public C7348a m38560dt() {
        return this.f37120w;
    }

    /* JADX INFO: renamed from: i */
    public List<C7348a> m38563i() {
        return this.f37118t;
    }

    /* JADX INFO: renamed from: w */
    public C7348a m38567w() {
        return this.f37112a;
    }

    /* JADX INFO: renamed from: mj */
    public vf m38564mj() {
        return this.f37117mj;
    }

    /* JADX INFO: renamed from: y */
    public a m38568y() {
        return this.f37121y;
    }

    /* JADX INFO: renamed from: g */
    public float m38562g() {
        return this.f37115g;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m38561fo() {
        return this.f37114fo;
    }
}
