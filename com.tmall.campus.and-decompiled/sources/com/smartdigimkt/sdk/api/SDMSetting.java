package com.smartdigimkt.sdk.api;

import android.content.Context;
import android.location.Location;
import android.util.Log;
import com.anythink.core.common.p117d.C4570t;
import com.smartdigimkt.p1298b4.C17560a;
import com.smartdigimkt.p1312d4.C17723a;
import com.smartdigimkt.p1318e3.C17796c;
import com.smartdigimkt.p1440y2.AbstractC19230h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public class SDMSetting {
    public void deniedUploadDeviceInfo(String... strArr) {
        C17723a c17723a = C19229g.m78213f().f70882q;
        if (c17723a == null || strArr == null || strArr.length == 0) {
            return;
        }
        Collections.addAll(c17723a.f65608a, strArr);
    }

    public void setDebug(boolean z) {
        C19229g.m78213f().f70859E = z;
    }

    public void setDelayInspectTime(long j) {
        if (j >= 0) {
            AbstractC19230h.f70899h = j;
            return;
        }
        Log.e("sdm", "The inspectInterval(" + j + ") is invalid.");
    }

    public void setEnableGetDeviceInfoInBg(boolean z) {
        AbstractC19230h.f70896e = z;
    }

    public void setEnableGetRunningAppProcesses(boolean z) {
        AbstractC19230h.f70897f = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: all -> 0x001d, TRY_LEAVE, TryCatch #0 {all -> 0x001d, blocks: (B:4:0x000a, B:6:0x0010, B:7:0x001a), top: B:11:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setExcludePkgList(List<String> list) {
        C17560a c17560a = C19229g.m78213f().f70884s;
        c17560a.f65166a = list;
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    c17560a.f65167b = null;
                } else {
                    c17560a.f65167b = new JSONArray((Collection<?>) c17560a.f65166a);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void setGDPRUploadDataLevel(Context context, int i) {
        if (context == null) {
            Log.e("sdm", "setGDPRUploadDataLevel: context should not be null");
            return;
        }
        if (i != 0 && i != 1) {
            Log.e("sdm", "GDPR level setting error!!! Level must be PERSONALIZED or NONPERSONALIZED.");
            return;
        }
        C17796c c17796cM76781a = C17796c.m76781a(context);
        c17796cM76781a.f65897b = i;
        AbstractC19261y.m78367b(c17796cM76781a.f65896a, "sdm_adx_rp_sdk", C4570t.a.f11844p, i);
    }

    public void setInspectInterval(long j) {
        if (j >= 0) {
            AbstractC19230h.f70898g = j;
            return;
        }
        Log.e("sdm", "The inspectInterval(" + j + ") is invalid.");
    }

    public void setLocation(Location location) {
        AbstractC19230h.f70893b = location;
    }

    public void setPersonalizedAdStatus(int i) {
        AbstractC19230h.f70892a = i;
    }

    public void setTagForChildDirectedTreatment(boolean z) {
        C17723a c17723a = C19229g.m78213f().f70882q;
        if (c17723a != null) {
            c17723a.f65609b = z;
        }
    }

    public void setUserDeviceInfo(SDMUserDeviceInfo sDMUserDeviceInfo) {
        AbstractC19230h.f70895d = sDMUserDeviceInfo;
        Objects.toString(sDMUserDeviceInfo);
    }

    public void setWxAppId(String str) {
        C19229g.m78213f().f70874i = str;
    }

    public void setWxInstallStatus(boolean z) {
        AbstractC19230h.f70894c = z ? 1 : 2;
    }

    public void undeniedUploadDeviceInfo(String... strArr) {
        C17723a c17723a = C19229g.m78213f().f70882q;
        if (c17723a != null) {
            for (String str : strArr) {
                c17723a.f65608a.remove(str);
            }
        }
    }
}
