package p007cj.mobile;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p007cj.mobile.adsdk.lib.interf.NativeAdvertData;
import p007cj.mobile.adsdk.lib.model.AppInfo;
import p007cj.mobile.adsdk.lib.model.PtgImageInfo;

/* JADX INFO: loaded from: classes.dex */
public final class _g8 implements NativeAdvertData {

    /* JADX INFO: renamed from: _a */
    public final String f1071_a;

    /* JADX INFO: renamed from: _b */
    public final String f1072_b;

    /* JADX INFO: renamed from: _c */
    public final String f1073_c;

    /* JADX INFO: renamed from: _d */
    public final String f1074_d;

    /* JADX INFO: renamed from: _e */
    public final ArrayList f1075_e;

    /* JADX INFO: renamed from: _f */
    public final String f1076_f;

    /* JADX INFO: renamed from: _g */
    public final String f1077_g;

    /* JADX INFO: renamed from: _h */
    public final String f1078_h;

    /* JADX INFO: renamed from: _i */
    public final int f1079_i;

    /* JADX INFO: renamed from: _j */
    public final int f1080_j;

    /* JADX INFO: renamed from: _k */
    public final int f1081_k;

    /* JADX INFO: renamed from: _l */
    public final AppInfo f1082_l;

    /* JADX INFO: renamed from: _m */
    public final int f1083_m;

    /* JADX INFO: renamed from: _n */
    public final long f1084_n;

    /* JADX INFO: renamed from: _o */
    public final String f1085_o;

    /* JADX INFO: renamed from: _p */
    public final String f1086_p;

    /* JADX INFO: renamed from: _q */
    public final boolean f1087_q;

    /* JADX INFO: renamed from: _r */
    public final int f1088_r;

    /* JADX INFO: renamed from: _s */
    public final String f1089_s;

    /* JADX INFO: renamed from: _t */
    public final String f1090_t;

    public _g8(String str, String str2, String str3, List list, String str4, int i, int i2, int i3, AppInfo appInfo, boolean z, String str5, String str6, long j, String str7, String str8, boolean z2, int i4, String str9, String str10, String str11) {
        this.f1072_b = str;
        this.f1073_c = str2;
        this.f1074_d = str3;
        this.f1078_h = str4;
        this.f1079_i = i;
        this.f1080_j = i2;
        this.f1081_k = i3;
        this.f1082_l = appInfo;
        this.f1083_m = z ? 2 : 1;
        this.f1084_n = j;
        this.f1085_o = str7;
        this.f1086_p = str8;
        this.f1087_q = z2;
        this.f1088_r = i4;
        this.f1089_s = str9;
        this.f1076_f = str5;
        this.f1077_g = str6;
        this.f1071_a = str10;
        this.f1090_t = str11;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                _jw _jwVar = (_jw) it.next();
                PtgImageInfo ptgImageInfo = new PtgImageInfo();
                ptgImageInfo.setImageUrl(_jwVar.m831_b());
                ptgImageInfo.setWidth(_jwVar.m832_c());
                ptgImageInfo.setHeight(_jwVar.m830_a());
                ptgImageInfo.setMimeType(str4);
                arrayList.add(ptgImageInfo);
            }
        }
        this.f1075_e = arrayList;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final void destroy() {
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final int getAction() {
        return this.f1081_k;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final int getAid() {
        return this.f1088_r;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final AppInfo getApp() {
        return this.f1082_l;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final String getBrand() {
        return this.f1085_o;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final String getButtonText() {
        return this.f1089_s;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final String getDesc() {
        return this.f1073_c;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final long getDuration() {
        return this.f1084_n;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final int getHeight() {
        return this.f1080_j;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final List<PtgImageInfo> getImageList() {
        return this.f1075_e;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final String getLandUrl() {
        return this.f1090_t;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final String getLogo() {
        return this.f1086_p;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final String getMaterialId() {
        return this.f1071_a;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final String getMime() {
        return this.f1078_h;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final String getStyle() {
        return this.f1074_d;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final String getTitle() {
        return this.f1072_b;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final int getType() {
        return this.f1083_m;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final String getVideoCover() {
        return this.f1076_f;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final String getVideoUrl() {
        return this.f1077_g;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final int getWidth() {
        return this.f1079_i;
    }

    @Override // p007cj.mobile.adsdk.lib.interf.NativeAdvertData
    public final boolean isSupportShake() {
        return this.f1087_q;
    }
}
