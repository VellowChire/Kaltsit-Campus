package com.p1450ta.audid.upload;

import android.content.Context;
import android.text.TextUtils;
import com.p1450ta.audid.store.UtdidContentBuilder;
import com.p1450ta.audid.store.UtdidContentUtil;
import com.p1450ta.audid.utils.NetworkInfoUtils;
import com.p1450ta.audid.utils.UtdidLogger;
import com.p1450ta.utdid2.device.AppUtdid;
import com.p1450ta.utdid2.device.UtdidResponse;

/* JADX INFO: loaded from: classes6.dex */
public class UtdidUploadTask implements Runnable {
    public static volatile boolean bRunning = false;
    public Context mContext;

    public UtdidUploadTask(Context context) {
        this.mContext = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            upload();
        } catch (Throwable th) {
            UtdidLogger.m78450e("", th, new Object[0]);
        }
    }

    public final void upload() {
        UtdidLogger.m78448d();
        if (NetworkInfoUtils.isConnectInternet(this.mContext) && !bRunning) {
            bRunning = true;
            try {
                uploadFromCache();
            } catch (Throwable unused) {
            }
            bRunning = false;
        }
    }

    public final boolean reqServer(String str) throws Throwable {
        HttpResponse httpResponseSendRequest = HttpUtils.sendRequest("https://audid-api.taobao.com/v2.0/a/audid/req/", str, true);
        if (httpResponseSendRequest == null) {
            return false;
        }
        return UtdidResponse.response(httpResponseSendRequest);
    }

    public final void uploadFromCache() {
        UtdidLogger.m78448d();
        String strBuildPostData = buildPostData();
        if (TextUtils.isEmpty(strBuildPostData)) {
            UtdidLogger.m78449d("postData is empty", new Object[0]);
        } else if (reqServer(strBuildPostData)) {
            UtdidLogger.m78449d("", "upload success");
        } else {
            UtdidLogger.m78449d("", "upload fail");
        }
    }

    public final String buildPostData() {
        String currentAppUtdid = AppUtdid.getInstance().getCurrentAppUtdid();
        if (TextUtils.isEmpty(currentAppUtdid)) {
            return null;
        }
        String strBuildUDID = UtdidContentBuilder.buildUDID(currentAppUtdid);
        if (UtdidLogger.isDebug()) {
            UtdidLogger.m78451sd("", strBuildUDID);
        }
        return UtdidContentUtil.getEncodedContent(strBuildUDID);
    }
}
