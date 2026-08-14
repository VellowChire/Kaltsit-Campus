package com.byazt.mrm;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.android.live.base.api.ILiveHostContextParam;
import com.bytedance.android.live.base.api.ILiveInitCallback;
import com.bytedance.android.live.base.api.IOuterLiveService;
import com.bytedance.android.openliveplugin.LivePluginHelper;

/* JADX INFO: renamed from: com.byazt.mrm.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1079, 63})
public class C8984a {
    /* JADX INFO: renamed from: vf */
    public static boolean m42028vf(Context context, String str, ILiveHostContextParam.Builder builder, ILiveInitCallback iLiveInitCallback, boolean z) {
        try {
            LivePluginHelper.initLive((Application) context, str, builder, iLiveInitCallback, z);
            return true;
        } catch (Throwable th) {
            C7565w.m32366vf(th);
            C8985t.reportException("initLivePlugin", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42025vf() {
        try {
            LivePluginHelper.initLiveCommerce();
            return true;
        } catch (Exception e) {
            C7565w.m32366vf(e);
            C8985t.reportException("initLiveCommerce", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42027vf(Context context, Bundle bundle) {
        if (context != null && bundle != null && bundle.containsKey("room_id")) {
            long j = bundle.getLong("room_id");
            try {
                IOuterLiveService liveRoomService = LivePluginHelper.getLiveRoomService();
                if (liveRoomService == null) {
                    return false;
                }
                liveRoomService.enterLiveRoom(context, j, bundle);
                return true;
            } catch (Throwable th) {
                C7565w.m32366vf(th);
                C8985t.reportException("openLive", th);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42026vf(Context context, Uri uri) {
        if (context != null && uri != null) {
            try {
                IOuterLiveService liveRoomService = LivePluginHelper.getLiveRoomService();
                if (liveRoomService != null) {
                    return liveRoomService.handleSchema(context, uri);
                }
                return false;
            } catch (Throwable th) {
                C7565w.m32366vf(th);
                C8985t.reportException("handleScheme", th);
            }
        }
        return false;
    }
}
