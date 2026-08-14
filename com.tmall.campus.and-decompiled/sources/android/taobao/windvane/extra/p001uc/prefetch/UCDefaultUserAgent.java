package android.taobao.windvane.extra.p001uc.prefetch;

import android.os.Build;
import android.taobao.windvane.config.GlobalConfig;
import android.text.TextUtils;
import com.p1574uc.webview.export.Build;
import com.p1574uc.webview.export.extension.ICoreVersion;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes.dex */
public class UCDefaultUserAgent {
    public static final String VALUE = getDefaultUserAgent(getUcVersion());
    public static String sUcImplVersion;

    public static String getUcVersion() {
        ICoreVersion iCoreVersion = ICoreVersion.Instance.get();
        if (iCoreVersion != null) {
            return iCoreVersion.version();
        }
        return Build.Version.NAME;
    }

    public static String getUcDetailVersion() {
        if (!TextUtils.isEmpty(sUcImplVersion)) {
            return sUcImplVersion;
        }
        ICoreVersion iCoreVersion = ICoreVersion.Instance.get();
        if (iCoreVersion != null) {
            sUcImplVersion = iCoreVersion.version() + "." + iCoreVersion.buildTimestamp();
        }
        return sUcImplVersion;
    }

    public static String getDefaultUserAgent(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        String str2 = Build.VERSION.RELEASE;
        if (str2.length() > 0) {
            if (Character.isDigit(str2.charAt(0))) {
                stringBuffer.append(str2);
            } else {
                stringBuffer.append("4.3");
            }
        } else {
            stringBuffer.append("1.0");
        }
        stringBuffer.append("; zh-CN");
        String str3 = android.os.Build.MODEL;
        if (str3.length() > 0) {
            stringBuffer.append("; ");
            stringBuffer.append(str3);
        }
        String str4 = android.os.Build.ID;
        if (str4 != null && str4.length() > 0) {
            String strEncode = URLEncoder.encode(str4);
            stringBuffer.append(" Build/");
            stringBuffer.append(strEncode);
        }
        String str5 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/100.0.4896.58 UWS/%s Mobile Safari/537.36", stringBuffer, str);
        try {
            String appTag = GlobalConfig.getInstance().getAppTag();
            String appVersion = GlobalConfig.getInstance().getAppVersion();
            if (!TextUtils.isEmpty(appTag) && !TextUtils.isEmpty(appVersion)) {
                str5 = str5 + " AliApp(" + appTag + "/" + appVersion + ")";
            }
            String str6 = str5 + " UCBS/2.11.1.1";
            if (str6.contains("TTID/") || TextUtils.isEmpty(GlobalConfig.getInstance().getTtid())) {
                return str6;
            }
            return str6 + " TTID/" + GlobalConfig.getInstance().getTtid();
        } catch (Exception unused) {
            return str5;
        }
    }
}
