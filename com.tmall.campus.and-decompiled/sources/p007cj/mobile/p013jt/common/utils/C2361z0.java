package p007cj.mobile.p013jt.common.utils;

import android.graphics.Rect;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2361z0 {
    /* JADX INFO: renamed from: a */
    public static Rect m1561a(Rect rect, float f) {
        if (f <= 1.0f || rect == null || rect.right - rect.left <= 0) {
            return rect;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        int iCenterX = rect.centerX();
        int iCenterY = rect.centerY();
        int iM1487d = C2313f1.m1487d(JuTuiAdSdk.getAppContext());
        int i = rect.left;
        int iM1488e = rect.right;
        int i2 = rect.top;
        int i3 = rect.bottom;
        if (f == 2.0f) {
            int iRound = Math.round(iWidth * 1.2f) / 2;
            i = iCenterX - iRound;
            iM1488e = iCenterX + iRound;
            int iRound2 = Math.round(iHeight * 1.2f) / 2;
            i2 = iCenterY - iRound2;
            iM1487d = iCenterY + iRound2;
        } else if (f == 3.0f) {
            iM1488e = C2313f1.m1488e(JuTuiAdSdk.getAppContext());
            i = 0;
        } else {
            iM1487d = i3;
        }
        return new Rect(i, i2, iM1488e, iM1487d);
    }
}
