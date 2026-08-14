package com.octopus.p1218ad.p1232d;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.widget.RegionClickView;

/* JADX INFO: renamed from: com.octopus.ad.d.j */
/* JADX INFO: compiled from: RegionClickUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17188j {

    /* JADX INFO: renamed from: a */
    private Context f63103a;

    public C17188j(Context context) {
        this.f63103a = context;
    }

    /* JADX INFO: renamed from: a */
    public View m74542a(int i, int i2, String str, boolean z) {
        if (this.f63103a == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            str = "点击跳转至第三方应用或详情页";
        }
        C17177f.m74453d("OctopusAd", "adWidthDp = " + i + ",adHeightDp = " + i2);
        float f = ((float) i) / 360.0f;
        RegionClickView regionClickView = new RegionClickView(this.f63103a);
        regionClickView.m75737a(str, f);
        regionClickView.setLayoutParams(m74541a(i, i2, f));
        return regionClickView;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private ViewGroup.MarginLayoutParams m74541a(int i, int i2, float f) {
        int i3;
        int i4;
        int i5;
        int i6;
        float screenHeightDp = ViewUtil.getScreenHeightDp(this.f63103a);
        TextUtils.isEmpty("50%");
        String str = "80%";
        if (TextUtils.isEmpty("80%")) {
            C17177f.m74449a("OctopusAd", "screenHeightDp = " + screenHeightDp + ",adHeightDp = " + i2);
            if (screenHeightDp > i2) {
                str = "63";
            } else {
                str = "188";
            }
        }
        String str2 = "250";
        if (TextUtils.isEmpty("250")) {
            str2 = "325";
        }
        String str3 = "40";
        if (TextUtils.isEmpty("40")) {
            str3 = "65";
        }
        float screenWidthDp = ViewUtil.getScreenWidthDp(this.f63103a);
        if ("50%".endsWith("%")) {
            i3 = (Integer.parseInt("50%".substring(0, "50%".indexOf("%"))) * i) / 100;
        } else {
            i3 = Integer.parseInt("50%");
        }
        if (str.endsWith("%")) {
            i4 = (Integer.parseInt(str.substring(0, str.indexOf("%"))) * i2) / 100;
        } else {
            i4 = i2 - Integer.parseInt(str);
            C17177f.m74449a("OctopusAd", "adHeightDp = " + i2 + ", centerYInt = " + i4);
        }
        int i7 = 400;
        if (str2.endsWith("%")) {
            int i8 = Integer.parseInt(str2.substring(0, str2.indexOf("%")));
            if (screenWidthDp >= 400.0f) {
                i5 = (i8 * 400) / 100;
                i7 = i5;
            } else {
                i7 = (((int) screenWidthDp) * i8) / 100;
            }
        } else {
            i5 = Integer.parseInt(str2);
            if (i5 < 400) {
                i7 = i5;
            }
        }
        if (str3.endsWith("%")) {
            i6 = (Integer.parseInt(str3.substring(0, str3.indexOf("%"))) * i7) / 100;
        } else {
            i6 = Integer.parseInt(str3);
        }
        int iDip2px = ViewUtil.dip2px(this.f63103a, i7 * f);
        int iDip2px2 = ViewUtil.dip2px(this.f63103a, i6 * f);
        int iDip2px3 = ViewUtil.dip2px(this.f63103a, i3);
        int iDip2px4 = ViewUtil.dip2px(this.f63103a, i4);
        C17177f.m74449a("OctopusAd", "widthInt = " + iDip2px + ",heightInt = " + iDip2px2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDip2px, iDip2px2);
        C17177f.m74449a("OctopusAd", "centerYInt = " + iDip2px4 + ",centerXInt = " + iDip2px3 + ",adWidthDp = " + i + ",adHeightDp = " + i2);
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iDip2px4 - (iDip2px2 / 2);
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = iDip2px3 - (iDip2px / 2);
        return layoutParams;
    }

    /* JADX INFO: renamed from: a */
    public void m74543a() {
        this.f63103a = null;
    }
}
