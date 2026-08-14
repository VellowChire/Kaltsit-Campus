package com.kwad.sdk.utils;

import android.view.MotionEvent;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15557al;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.utils.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15572b {
    /* JADX INFO: renamed from: a */
    public static boolean m71067a(C15557al.a aVar, List<Integer> list) {
        int iAbs = Math.abs(aVar.m70966VE() - aVar.m70968VG());
        int iAbs2 = Math.abs(aVar.m70967VF() - aVar.m70969VH());
        if (list == null || list.isEmpty() || list.size() < 2) {
            return iAbs > 20 || iAbs2 > 20;
        }
        int iAtan2 = (int) ((Math.atan2(iAbs2, iAbs) * 180.0d) / 3.141592653589793d);
        return iAtan2 > list.get(0).intValue() && iAtan2 < list.get(1).intValue();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71066a(MotionEvent motionEvent, MotionEvent motionEvent2, AdTemplate adTemplate) {
        boolean z = false;
        if (adTemplate == null) {
            return false;
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        float fAbs = Math.abs(motionEvent2.getRawX() - motionEvent.getRawX());
        float fAbs2 = Math.abs(motionEvent2.getRawY() - motionEvent.getRawY());
        List<Integer> listM68787X = C15132a.m68787X(adInfoM69168eO);
        if (listM68787X == null || listM68787X.isEmpty() || listM68787X.size() < 2) {
            return fAbs > 20.0f || fAbs2 > 20.0f;
        }
        int iAtan2 = (int) ((Math.atan2(fAbs2, fAbs) * 180.0d) / 3.141592653589793d);
        if (iAtan2 > listM68787X.get(0).intValue() && iAtan2 < listM68787X.get(1).intValue()) {
            z = true;
        }
        if (z) {
            adTemplate.swipeAngle = iAtan2;
        }
        return z;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m71068g(C15557al.a aVar) {
        if (aVar == null) {
            return false;
        }
        return (Math.abs(aVar.m70968VG() - aVar.m70966VE()) > 20) || (Math.abs(aVar.m70969VH() - aVar.m70967VF()) > 20);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71065a(MotionEvent motionEvent, MotionEvent motionEvent2) {
        if (motionEvent != null && motionEvent2 != null) {
            boolean z = Math.abs(motionEvent2.getY() - motionEvent.getY()) > 20.0f;
            if (Math.abs(motionEvent2.getX() - motionEvent.getX()) > 20.0f || z) {
                return true;
            }
        }
        return false;
    }
}
