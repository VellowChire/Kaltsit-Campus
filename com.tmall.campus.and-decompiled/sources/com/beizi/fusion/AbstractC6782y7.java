package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.beizi.fusion.y7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6782y7 {
    /* JADX INFO: renamed from: a */
    public static View m26124a(int i, View view, View view2, String str) {
        if (view != null) {
            return m26125a(i, view2, view, str, true);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static int m26126b(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getResources().getDisplayMetrics().widthPixels;
        }
        return 1080;
    }

    /* JADX INFO: renamed from: c */
    private static int m26127c(Context context) {
        if (!(context instanceof Activity)) {
            return 0;
        }
        Resources resources = ((Activity) context).getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
        AbstractC6440nh.m23344c("BeiZisAd", "Status height:" + dimensionPixelSize);
        return dimensionPixelSize;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03a1  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static View m26125a(int i, View view, View view2, String str, boolean z) {
        CharSequence charSequence;
        int i2;
        int iMax;
        CharSequence charSequence2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iMax2;
        CharSequence charSequence3;
        int i8;
        int i9;
        byte b;
        if (view == null || view2 == null) {
            return null;
        }
        int width = view2.getWidth();
        int height = view2.getHeight();
        double d = ((double) i) / 100.0d;
        AbstractC6440nh.m23344c("BeiZisAd", "width = " + width + ",height = " + height);
        Rect rect = new Rect();
        view2.getHitRect(rect);
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        AbstractC6440nh.m23344c("BeiZisAd", "delegateLeft = " + i10 + ",delegateTop = " + i11);
        int iM26126b = m26126b(view2.getContext());
        int iM26123a = m26123a(view2.getContext()) + m26127c(view2.getContext());
        AbstractC6440nh.m23344c("BeiZisAd", "screenWidth = " + iM26126b + ",screenHeight = " + iM26123a);
        str.getClass();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1196746574:
                if (str.equals("BOTTOMLEFT")) {
                    b2 = 0;
                }
                break;
            case -421184836:
                if (str.equals("TOPLEFT")) {
                    b2 = 1;
                }
                break;
            case -166167065:
                if (str.equals("TOPRIGHT")) {
                    b2 = 2;
                }
                break;
            case 83253:
                if (str.equals("TOP")) {
                    b = 3;
                    b2 = b;
                }
                break;
            case 2332679:
                if (str.equals("LEFT")) {
                    b = 4;
                    b2 = b;
                }
                break;
            case 77974012:
                if (str.equals("RIGHT")) {
                    b = 5;
                    b2 = b;
                }
                break;
            case 1561222833:
                if (str.equals("BOTTOMRIGHT")) {
                    b = 6;
                    b2 = b;
                }
                break;
            case 1965067819:
                if (str.equals("BOTTOM")) {
                    b = 7;
                    b2 = b;
                }
                break;
            case 1984282709:
                if (str.equals("CENTER")) {
                    b = 8;
                    b2 = b;
                }
                break;
        }
        switch (b2) {
            case 0:
                charSequence = "RIGHT";
                i2 = width;
                double dSqrt = Math.sqrt(d) - 1.0d;
                int i12 = (int) (((double) width) * dSqrt);
                int iMax3 = Math.max(0, i11);
                iMax = Math.max(0, i10 - i12);
                charSequence2 = "LEFT";
                i3 = 0;
                i4 = (int) (dSqrt * ((double) height));
                i5 = i12;
                i6 = iMax3;
                i7 = 0;
                break;
            case 1:
                charSequence = "RIGHT";
                i2 = width;
                double dSqrt2 = Math.sqrt(d) - 1.0d;
                int i13 = (int) (((double) width) * dSqrt2);
                int i14 = (int) (dSqrt2 * ((double) height));
                i7 = 0;
                iMax2 = Math.max(0, i11 - i14);
                iMax = Math.max(0, i10 - i13);
                i4 = 0;
                charSequence2 = "LEFT";
                i3 = i14;
                i5 = i13;
                i6 = iMax2;
                break;
            case 2:
                charSequence = "RIGHT";
                double dSqrt3 = Math.sqrt(d) - 1.0d;
                int i15 = (int) (((double) width) * dSqrt3);
                i2 = width;
                int i16 = (int) (dSqrt3 * ((double) height));
                iMax2 = Math.max(0, i11 - i16);
                iMax = Math.max(0, i10);
                i4 = 0;
                charSequence2 = "LEFT";
                i3 = i16;
                i5 = 0;
                i7 = i15;
                i6 = iMax2;
                break;
            case 3:
                charSequence = "RIGHT";
                i7 = 0;
                int i17 = (int) ((d - 1.0d) * ((double) height));
                int iMax4 = Math.max(0, i11 - i17);
                iMax = Math.max(0, i10);
                i2 = width;
                charSequence2 = "LEFT";
                i6 = iMax4;
                i3 = i17;
                i5 = 0;
                i4 = 0;
                break;
            case 4:
                charSequence = "RIGHT";
                i7 = 0;
                i5 = (int) ((d - 1.0d) * ((double) width));
                int iMax5 = Math.max(0, i11);
                iMax = Math.max(0, i10 - i5);
                i3 = 0;
                i2 = width;
                charSequence2 = "LEFT";
                i6 = iMax5;
                i4 = i3;
                break;
            case 5:
                charSequence = "RIGHT";
                int i18 = (int) ((d - 1.0d) * ((double) width));
                int iMax6 = Math.max(0, i11);
                iMax = Math.max(0, i10);
                i3 = 0;
                i2 = width;
                charSequence2 = "LEFT";
                i6 = iMax6;
                i4 = 0;
                i7 = i18;
                i5 = 0;
                break;
            case 6:
                charSequence = "RIGHT";
                double dSqrt4 = Math.sqrt(d) - 1.0d;
                int i19 = (int) (((double) width) * dSqrt4);
                int i20 = (int) (dSqrt4 * ((double) height));
                int iMax7 = Math.max(0, i11);
                i2 = width;
                iMax = Math.max(0, i10);
                charSequence2 = "LEFT";
                i6 = iMax7;
                i4 = i20;
                i3 = 0;
                i7 = i19;
                i5 = 0;
                break;
            case 7:
                charSequence = "RIGHT";
                int i21 = (int) ((d - 1.0d) * ((double) height));
                i3 = 0;
                int iMax8 = Math.max(0, i11);
                iMax = Math.max(0, i10);
                i2 = width;
                charSequence2 = "LEFT";
                i6 = iMax8;
                i4 = i21;
                i5 = 0;
                i7 = 0;
                break;
            case 8:
                double dSqrt5 = Math.sqrt(d) - 1.0d;
                charSequence = "RIGHT";
                int i22 = (int) ((((double) width) * dSqrt5) / 2.0d);
                i3 = (int) ((dSqrt5 * ((double) height)) / 2.0d);
                AbstractC6440nh.m23344c("BeiZisAd", "expandTop = " + i3);
                int iMax9 = Math.max(0, i11 - i3);
                iMax = Math.max(0, i10 - i22);
                AbstractC6440nh.m23344c("BeiZisAd", "marginTop = " + iMax9 + ",marginLeft = " + iMax);
                i6 = iMax9;
                charSequence2 = "LEFT";
                i5 = i22;
                i7 = i5;
                i2 = width;
                i4 = i3;
                break;
            default:
                charSequence2 = "LEFT";
                charSequence = "RIGHT";
                i2 = width;
                i5 = 0;
                i3 = 0;
                i7 = 0;
                i4 = 0;
                i6 = 0;
                iMax = 0;
                break;
        }
        AbstractC6440nh.m23344c("BeiZisAd", "area = " + i + ",expandLeft = " + i5 + ",expandTop = " + i3 + ",expandRight = " + i7 + ",expandBottom = " + i4);
        StringBuilder sb = new StringBuilder();
        sb.append("delegateArea old = ");
        sb.append(rect);
        AbstractC6440nh.m23344c("BeiZisAd", sb.toString());
        int iMax10 = Math.max(iMax, 0);
        int iMin = Math.min(0, iM26126b);
        int iMax11 = Math.max(i6, 0);
        int iMin2 = Math.min(0, iM26123a);
        rect.left = rect.left - i5;
        rect.top = rect.top - i3;
        rect.right = rect.right + i7;
        rect.bottom += i4;
        AbstractC6440nh.m23344c("BeiZisAd", "delegateArea new = " + rect);
        FrameLayout frameLayout = new FrameLayout(view2.getContext());
        int iMin3 = rect.right - rect.left;
        int iMin4 = rect.bottom - rect.top;
        if (str.contains("TOP")) {
            i8 = i11 + height;
        } else {
            if (!str.contains("BOTTOM")) {
                charSequence3 = charSequence2;
                i8 = 0;
                i9 = !str.contains(charSequence3) ? i10 + i2 : str.contains(charSequence) ? iM26126b - i10 : 0;
                if (i8 != 0) {
                    iMin4 = Math.min(iMin4, i8);
                }
                if (i9 != 0) {
                    iMin3 = Math.min(iMin3, i9);
                }
                AbstractC6440nh.m23344c("BeiZisAd", "fHeight = " + iMin4 + ",remainHeight = " + i8 + ",fWidth = " + iMin3 + ",remainWidth = " + i9);
                frameLayout.setBackgroundColor(0);
                if (view instanceof ViewGroup) {
                    View rootView = view.getRootView();
                    AbstractC6440nh.m23344c("BeiZisAd", "rootView = " + rootView);
                    if (rootView instanceof ViewGroup) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iMin3, iMin4);
                        AbstractC6440nh.m23344c("BeiZisAd", "marginLeft = " + iMax10 + ",marginTop = " + iMax11 + ",marginRight = " + iMin + ",marginBottom = " + iMin2);
                        layoutParams.setMargins(iMax10, iMax11, iMin, iMin2);
                        ((ViewGroup) rootView).addView(frameLayout, layoutParams);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("fWidth = ");
                        sb2.append(iMin3);
                        sb2.append(",fHeight = ");
                        sb2.append(iMin4);
                        AbstractC6440nh.m23344c("BeiZisAd", sb2.toString());
                    }
                }
                return frameLayout;
            }
            i8 = iM26123a - i11;
        }
        charSequence3 = charSequence2;
        if (!str.contains(charSequence3)) {
        }
        if (i8 != 0) {
        }
        if (i9 != 0) {
        }
        AbstractC6440nh.m23344c("BeiZisAd", "fHeight = " + iMin4 + ",remainHeight = " + i8 + ",fWidth = " + iMin3 + ",remainWidth = " + i9);
        frameLayout.setBackgroundColor(0);
        if (view instanceof ViewGroup) {
        }
        return frameLayout;
    }

    /* JADX INFO: renamed from: a */
    private static int m26123a(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getResources().getDisplayMetrics().heightPixels;
        }
        return 1920;
    }
}
