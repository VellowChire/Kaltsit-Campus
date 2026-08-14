package android.taobao.windvane.grey;

import android.taobao.windvane.util.TaoLog;

/* JADX INFO: loaded from: classes.dex */
public class GreyPageInfo {
    public String URL;
    public String envParam;
    public String isGreyPage;

    public GreyPageInfo(String str, String str2, String str3) {
        this.URL = str;
        this.envParam = str2;
        this.isGreyPage = str3;
        TaoLog.m24v("GreyPageInfo", "GreyPageInfo() called with: URL = [" + str + "], envParam = [" + str2 + "], isGreyPage = [" + str3 + "]");
    }

    public String getURL() {
        return this.URL;
    }

    public String generateOutputString() {
        boolean z;
        StringBuilder sb = new StringBuilder();
        String str = this.envParam;
        if (str == null || str.isEmpty()) {
            z = false;
        } else {
            sb.append("x-air-env");
            sb.append("=");
            sb.append(this.envParam);
            z = true;
        }
        String str2 = this.envParam;
        if (str2 != null && !str2.isEmpty()) {
            if (z) {
                sb.append("&");
            }
            sb.append("x-air-grey");
            sb.append("=");
            sb.append(this.isGreyPage);
        }
        String string = sb.toString();
        TaoLog.m24v("GreyPageInfo", "generateOutputString: " + string);
        return string;
    }
}
