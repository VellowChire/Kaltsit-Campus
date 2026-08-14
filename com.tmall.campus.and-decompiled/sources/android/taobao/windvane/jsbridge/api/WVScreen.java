package android.taobao.windvane.jsbridge.api;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.taobao.windvane.cache.WVCacheManager;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVDeniedRunnable;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.taobao.windvane.runtimepermission.PermissionProposer;
import android.taobao.windvane.util.DigestUtils;
import android.text.TextUtils;
import com.huawei.hms.utils.FileUtil;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVScreen extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, final String str2, final WVCallBackContext wVCallBackContext) throws Throwable {
        if ("capture".equals(str)) {
            Context context = this.mContext;
            if (context == null) {
                return true;
            }
            if (Build.VERSION.SDK_INT < 30) {
                PermissionProposer.buildPermissionTask(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.jsbridge.api.WVScreen.1
                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        WVScreen.this.capture(wVCallBackContext, str2);
                    }
                }).setTaskOnPermissionDenied(new WVDeniedRunnable(wVCallBackContext, "no permission")).execute();
                return true;
            }
            capture(wVCallBackContext, str2);
            return true;
        }
        if ("getOrientation".equals(str)) {
            getOrientation(wVCallBackContext, str2);
            return true;
        }
        if (!"setOrientation".equals(str)) {
            return false;
        }
        setOrientation(wVCallBackContext, str2);
        return true;
    }

    public void capture(WVCallBackContext wVCallBackContext, String str) throws Throwable {
        String strOptString;
        String strOptString2;
        boolean zOptBoolean;
        long j;
        long j2;
        long jCapture;
        WVResult wVResult = new WVResult();
        int i = 50;
        if (TextUtils.isEmpty(str)) {
            strOptString = "";
            strOptString2 = "app";
            j = 10240;
            j2 = 10240;
            zOptBoolean = true;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                strOptString = jSONObject.optString("inAlbum", "false");
                strOptString2 = jSONObject.optString("type", "view");
                long jOptLong = jSONObject.optLong("maxShortSide", FileUtil.LOCAL_REPORT_FILE_MAX_SIZE);
                long jOptLong2 = jSONObject.optLong("maxLongSide", FileUtil.LOCAL_REPORT_FILE_MAX_SIZE);
                int iOptInt = jSONObject.optInt(MUSConstants.QUALITY, 50);
                if (iOptInt <= 100 && iOptInt >= 0) {
                    i = iOptInt;
                }
                zOptBoolean = jSONObject.optBoolean(ProtocolConst.KEY_COMPRESS, true);
                j = jOptLong2;
                j2 = jOptLong;
            } catch (Exception e) {
                wVResult.addData("msg", "param error: [" + e.getMessage() + "]");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        boolean z = !"false".equals(strOptString);
        try {
            if (strOptString2.equals("app")) {
                jCapture = ScreenCaptureUtil.captureByActivty((Activity) this.mContext, z, i, j, j2, zOptBoolean);
            } else {
                jCapture = ScreenCaptureUtil.capture(this.mWebView.getView(), z, i, j, j2, zOptBoolean);
            }
            String virtualPath = WVUtils.getVirtualPath(Long.valueOf(jCapture));
            wVResult.addData("url", virtualPath);
            wVResult.addData("localPath", WVCacheManager.getInstance().getCacheDir(true) + File.separator + DigestUtils.md5ToHex(virtualPath));
            wVCallBackContext.success(wVResult);
        } catch (Exception unused) {
            wVCallBackContext.error();
        }
    }

    public void getOrientation(WVCallBackContext wVCallBackContext, String str) {
        String str2;
        WVResult wVResult = new WVResult();
        Context context = this.mContext;
        if (!(context instanceof Activity)) {
            wVResult.addData("error", "Context must be Activty!");
            wVCallBackContext.error(wVResult);
            return;
        }
        int requestedOrientation = ((Activity) context).getRequestedOrientation();
        if (requestedOrientation == 0) {
            str2 = "landscape";
        } else if (requestedOrientation == 1) {
            str2 = "portrait";
        } else {
            str2 = "unknown";
        }
        wVResult.addData(Constant.PROTOCOL_WEB_VIEW_ORIENTATION, str2);
        wVCallBackContext.success(wVResult);
    }

    public void setOrientation(WVCallBackContext wVCallBackContext, String str) {
        new WVResult();
        String strOptString = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                strOptString = new JSONObject(str).optString(Constant.PROTOCOL_WEB_VIEW_ORIENTATION, "");
            } catch (Exception unused) {
                wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            }
        }
        Context context = this.mContext;
        if (!(context instanceof Activity)) {
            WVResult wVResult = new WVResult();
            wVResult.addData("error", "Context must be Activty!");
            wVCallBackContext.error(wVResult);
            return;
        }
        if ("com.taobao.tao.TBMainActivity".equals(context.getClass().getName())) {
            WVResult wVResult2 = new WVResult();
            wVResult2.addData("error", "Context cannot be TBMainActivity!");
            wVCallBackContext.error(wVResult2);
            return;
        }
        Activity activity = (Activity) this.mContext;
        if (strOptString.equals("landscape") || strOptString.equals("landscapeRight")) {
            activity.setRequestedOrientation(0);
        } else if (strOptString.equals("landscapeLeft")) {
            activity.setRequestedOrientation(8);
        } else if (strOptString.equals("portrait") || strOptString.equals("default")) {
            activity.setRequestedOrientation(1);
        } else if (strOptString.equals("portraitUpsideDown")) {
            activity.setRequestedOrientation(9);
        } else if (strOptString.equals("auto")) {
            activity.setRequestedOrientation(4);
        } else {
            wVCallBackContext.error();
            return;
        }
        wVCallBackContext.success();
    }
}
