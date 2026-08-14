package com.byazt.p626rg;

import android.graphics.PointF;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.ColorInt;

/* JADX INFO: renamed from: com.byazt.rg.a */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1354, 63})
public class C9748a {

    /* JADX INFO: renamed from: a */
    public String f43829a;

    /* JADX INFO: renamed from: dt */
    public vf f43830dt;

    /* JADX INFO: renamed from: fo */
    public float f43831fo;

    /* JADX INFO: renamed from: g */
    @ColorInt
    public int f43832g;

    /* JADX INFO: renamed from: h */
    public C9750i f43833h;

    /* JADX INFO: renamed from: i */
    public int f43834i;

    /* JADX INFO: renamed from: ju */
    public PointF f43835ju;

    /* JADX INFO: renamed from: l */
    public PointF f43836l;

    /* JADX INFO: renamed from: lg */
    public String f43837lg;

    /* JADX INFO: renamed from: mj */
    public float f43838mj;

    /* JADX INFO: renamed from: qa */
    public String f43839qa;

    /* JADX INFO: renamed from: t */
    public float f43840t;

    /* JADX INFO: renamed from: vf */
    public String f43841vf;

    /* JADX INFO: renamed from: w */
    public float f43842w;

    /* JADX INFO: renamed from: y */
    @ColorInt
    public int f43843y;

    /* JADX INFO: renamed from: z */
    public boolean f43844z;

    /* JADX INFO: renamed from: com.byazt.rg.a$vf */
    public enum vf {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public C9748a(String str, String str2, float f, vf vfVar, int i, float f2, float f3, @ColorInt int i2, @ColorInt int i3, float f4, boolean z, PointF pointF, PointF pointF2, C9750i c9750i, String str3, String str4) {
        m46983vf(str, str2, f, vfVar, i, f2, f3, i2, i3, f4, z, pointF, pointF2, c9750i, str3, str4);
    }

    public C9748a() {
        this.f43833h = new C9750i();
    }

    /* JADX INFO: renamed from: vf */
    public void m46983vf(String str, String str2, float f, vf vfVar, int i, float f2, float f3, @ColorInt int i2, @ColorInt int i3, float f4, boolean z, PointF pointF, PointF pointF2, C9750i c9750i, String str3, String str4) {
        this.f43841vf = str;
        this.f43829a = str2;
        this.f43840t = f;
        this.f43830dt = vfVar;
        this.f43834i = i;
        this.f43842w = f2;
        this.f43838mj = f3;
        this.f43843y = i2;
        this.f43832g = i3;
        this.f43831fo = f4;
        this.f43844z = z;
        this.f43836l = pointF;
        this.f43835ju = pointF2;
        this.f43833h = c9750i;
        this.f43837lg = str3;
        this.f43839qa = str4;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f43841vf.hashCode() * 31) + this.f43829a.hashCode()) * 31) + this.f43840t)) * 31) + this.f43830dt.ordinal()) * 31) + this.f43834i;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f43842w);
        int i = ((((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f43843y) * 31;
        C9750i c9750i = this.f43833h;
        return ((i + c9750i.f43856vf) * 31) + c9750i.f43855a;
    }
}
