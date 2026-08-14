package com.taobao.rxm.common;

import android.text.TextUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class RxModel4Phenix {
    public static boolean mDisableCountdown = false;
    public static boolean mIsUseRecycle = false;
    public static boolean mLimitRecursiveDepth = false;
    public static boolean mUseNormalPostUI = false;
    public static boolean mUsePostAtFront = true;
    public static String sCurrentLimitBizName;
    public static ArrayList<String> sLimitRecursiveDepthWhiteList;
    public static int sRecursiveDepth;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        sLimitRecursiveDepthWhiteList = arrayList;
        sRecursiveDepth = 10;
        arrayList.add("30");
    }

    public static boolean isUseRecycle() {
        return mIsUseRecycle;
    }

    public static boolean isUsePostAtFront() {
        return mUsePostAtFront;
    }

    public static boolean isDisableCountdown() {
        return mDisableCountdown;
    }

    public static boolean limitThreadRecursiveDepth() {
        return mLimitRecursiveDepth;
    }

    public static boolean useNormalPostUI() {
        return mUseNormalPostUI;
    }

    public static int getRecursiveDepth() {
        if (sLimitRecursiveDepthWhiteList.contains(AtomString.ATOM__star_)) {
            return 2;
        }
        if (TextUtils.isEmpty(sCurrentLimitBizName)) {
            return 10;
        }
        return sRecursiveDepth;
    }
}
