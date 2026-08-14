package com.smartdigimkt.p1332g4;

import android.text.TextUtils;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.inner.p124b.C4691b;

/* JADX INFO: renamed from: com.smartdigimkt.g4.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17996b {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fd  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C17995a m77003a(String str, String str2) {
        byte b;
        if (TextUtils.isEmpty(str2)) {
            int iHashCode = str.hashCode();
            if (iHashCode == 46730192) {
                if (str.equals("10010")) {
                    b = 9;
                }
                switch (b) {
                }
            } else if (iHashCode == 48577204) {
                if (str.equals(C4691b.f13854i)) {
                    b = 14;
                }
                switch (b) {
                }
            } else if (iHashCode == 47653683) {
                if (str.equals(C4691b.f13849d)) {
                    b = 13;
                }
                switch (b) {
                }
            } else if (iHashCode == 47653684) {
                if (str.equals("20002")) {
                    b = 12;
                }
                switch (b) {
                }
            } else if (iHashCode == 54118330) {
                if (str.equals("90001")) {
                    b = 11;
                }
                switch (b) {
                }
            } else if (iHashCode != 54118331) {
                switch (iHashCode) {
                    case 46730162:
                        b = !str.equals("10001") ? (byte) -1 : (byte) 0;
                        break;
                    case 46730163:
                        if (str.equals("10002")) {
                            b = 1;
                            break;
                        }
                        break;
                    case 46730164:
                        if (str.equals(ErrorCode.appIdError)) {
                            b = 2;
                            break;
                        }
                        break;
                    case 46730165:
                        if (str.equals(ErrorCode.placementIdError)) {
                            b = 3;
                            break;
                        }
                        break;
                    case 46730166:
                        if (str.equals("10005")) {
                            b = 4;
                            break;
                        }
                        break;
                    case 46730167:
                        if (str.equals("10006")) {
                            b = 5;
                            break;
                        }
                        break;
                    case 46730168:
                        if (str.equals("10007")) {
                            b = 6;
                            break;
                        }
                        break;
                    case 46730169:
                        if (str.equals("10008")) {
                            b = 7;
                            break;
                        }
                        break;
                    case 46730170:
                        if (str.equals("10009")) {
                            b = 8;
                            break;
                        }
                        break;
                }
                switch (b) {
                    case 0:
                        str2 = "Parameter error.";
                        break;
                    case 1:
                        str2 = "SDK is not initialized.";
                        break;
                    case 2:
                        str2 = "AppId or AppKey is empty.";
                        break;
                    case 3:
                        str2 = "Ad slot is loading, please wait.";
                        break;
                    case 4:
                        str2 = "Ad slot loading timeout.";
                        break;
                    case 5:
                        str2 = "Ad slot strategy loading failed.";
                        break;
                    case 6:
                        str2 = "Bid request timeout.";
                        break;
                    case 7:
                        str2 = "Bid request failed.";
                        break;
                    case 8:
                        str2 = "Mediation SDK request failed.";
                        break;
                    case 9:
                        str2 = "Ad request failed.";
                        break;
                    case 10:
                        str2 = "Possible network issue on device. Please check your network.";
                        break;
                    case 11:
                        str2 = "Service status error.";
                        break;
                    case 12:
                        str2 = "Failed to display ad.";
                        break;
                    case 13:
                        str2 = "Ad is loaded but not ready.";
                        break;
                    default:
                        str2 = "Unknown error.";
                        break;
                }
            } else {
                if (str.equals("90002")) {
                    b = 10;
                }
                switch (b) {
                }
            }
        }
        return new C17995a(str, str2);
    }
}
