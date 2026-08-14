package com.amap.api.col.p0933l;

import android.text.TextUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.amap.api.services.district.DistrictSearchQuery;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.amap.api.col.3l.cy */
/* JADX INFO: compiled from: StyleItemAdaptor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3883cy {

    /* JADX INFO: renamed from: a */
    public static final int[][] f6200a = {new int[]{0, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11}, new int[]{12}, new int[]{1}, new int[]{13}, new int[]{14}, new int[]{15, 16}, new int[]{17, 18, 19, 20, 21, 26, 27, 28}, new int[]{22, 23}, new int[]{24, 25}, new int[]{39, 40, 41}, new int[]{29, 30, 31}, new int[]{32, 33, 34, 35, 36, 37, 38}};

    /* JADX INFO: renamed from: b */
    public static final String[] f6201b = {"land", "water", AtomString.ATOM_EXT_green, "building", "highway", "arterial", "local", "railway", "subway", "boundary", "poilabel", "districtlable"};

    /* JADX INFO: renamed from: c */
    public static final String[][] f6202c = {new String[]{"land", "edu", AtomString.ATOM_public, "traffic", "scenicSpot", "culture", "health", BQCCameraParam.SCENE_SPORTS, "business", "parkingLot", "subway"}, new String[]{"water"}, new String[]{AtomString.ATOM_EXT_green}, new String[]{"buildings"}, new String[]{"highWay"}, new String[]{"ringRoad", "nationalRoad"}, new String[]{"provincialRoad", "secondaryRoad", "levelThreeRoad", "levelFourRoad", "roadsBeingBuilt", "overPass", "underPass", "other"}, new String[]{"railway", "highSpeedRailway"}, new String[]{"subwayline", "subwayBeingBuilt"}, new String[]{"China", "foreign", "provincial"}, new String[]{"guideBoards", "pois", "aois"}, new String[]{"continent", DistrictSearchQuery.KEYWORDS_COUNTRY, DistrictSearchQuery.KEYWORDS_PROVINCE, DistrictSearchQuery.KEYWORDS_CITY, DistrictSearchQuery.KEYWORDS_DISTRICT, "town", "village"}};

    /* JADX INFO: renamed from: d */
    public static final String[] f6203d = {"regions", "water", "regions", "buildings", "roads", "roads", "roads", "roads", "roads", "borders", "labels", "labels"};

    /* JADX INFO: renamed from: a */
    public static String[] m3718a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int i = 0;
        while (true) {
            String[] strArr = f6201b;
            if (i >= strArr.length) {
                i = -1;
                break;
            }
            if (strArr[i].equals(str)) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return f6202c[i];
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m3719b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int i = 0;
        while (true) {
            String[] strArr = f6201b;
            if (i >= strArr.length) {
                i = -1;
                break;
            }
            if (strArr[i].equals(str)) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return f6203d[i];
        }
        return null;
    }
}
