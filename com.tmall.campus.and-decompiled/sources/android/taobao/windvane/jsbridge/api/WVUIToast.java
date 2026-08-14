package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import android.widget.Toast;
import java.net.URLDecoder;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVUIToast extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"toast".equals(str)) {
            return false;
        }
        toast(wVCallBackContext, str2);
        return true;
    }

    public synchronized void toast(WVCallBackContext wVCallBackContext, String str) {
        int iOptInt;
        if (!WVUtils.isNotificationEnabled(this.mContext)) {
            WVResult wVResult = new WVResult();
            wVResult.setResult("HY_NO_PERMISSION");
            wVResult.addData("msg", "no permission");
            wVCallBackContext.error(wVResult);
            TaoLog.m19e("WVUIToast", "no permission");
            return;
        }
        String strOptString = "";
        int i = 1;
        if (TextUtils.isEmpty(str)) {
            iOptInt = 0;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8));
                strOptString = jSONObject.optString("message");
                iOptInt = jSONObject.optInt("duration");
            } catch (Exception unused) {
                Toast toastMakeText = Toast.makeText(this.mContext, str, 1);
                toastMakeText.setGravity(17, 0, 0);
                toastMakeText.show();
                iOptInt = 0;
            }
        }
        if (!TextUtils.isEmpty(strOptString)) {
            if (iOptInt <= 3) {
                i = iOptInt;
            }
            Toast toastMakeText2 = Toast.makeText(this.mContext, strOptString, i);
            toastMakeText2.setGravity(17, 0, 0);
            toastMakeText2.show();
        }
        wVCallBackContext.success();
    }
}
