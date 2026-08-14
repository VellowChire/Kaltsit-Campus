package android.taobao.windvane.extra.performance2;

import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.EnvUtil;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class WVWPData {
    public static final boolean DEBUG = EnvUtil.isAppDebug();
    public long timeLoadurl;
    public boolean ucBkpg;
    public WeakReference<IWVWebView> webviewWeakRef;
    public String pageCurrentStatus = "";

    /* JADX INFO: renamed from: t2 */
    public String f4t2 = "0";
    public String realRenderType = "0";
    public String realGpuType = "0";
    public String initRenderType = "0";
    public String initGpuType = "0";
    public String progress = "0";
    public String probableReason = "";
    public String htmlError = "";
    public String jsError = "";
    public String stack = "";
    public String jsErrorCode = "";
    public int blockHtml = 0;
    public int blockJs = 0;
    public String historyStatus = "";

    public WVWPData(IWVWebView iWVWebView) {
        this.webviewWeakRef = new WeakReference<>(iWVWebView);
    }

    public void addProbableReason(String str) {
        if (!isPreInit()) {
            this.probableReason += str + ";";
            return;
        }
        TaoLog.m19e("WVWPData", "isPreInit, abort addProbableReason " + str);
    }

    public void setPageCurrentStatus(String str) {
        if (DEBUG) {
            this.historyStatus += str + ";";
        }
        if ("responseHtml".equals(str)) {
            this.blockHtml--;
        }
        if ("responseJs".equals(str)) {
            this.blockJs--;
        }
        if ("requestHtml".equals(str)) {
            this.blockHtml++;
            this.pageCurrentStatus = str;
        }
        if ("requestJs".equals(str)) {
            this.blockJs++;
            this.pageCurrentStatus = str;
        }
        if (this.blockHtml > 0 || this.blockJs > 0) {
            return;
        }
        this.pageCurrentStatus = str;
    }

    public final boolean isPreInit() {
        WeakReference<IWVWebView> weakReference = this.webviewWeakRef;
        if (weakReference == null) {
            return false;
        }
        try {
            IWVWebView iWVWebView = weakReference.get();
            if (iWVWebView instanceof IPerformance) {
                return ((IPerformance) iWVWebView).isPreInit();
            }
            return false;
        } catch (Throwable th) {
            TaoLog.m19e("WVWPData", CommonUtils.getStackTrace(th));
            return false;
        }
    }

    public void setHtmlError(int i, String str) {
        String strValueOf = String.valueOf(i);
        if (!isPreInit()) {
            this.htmlError = strValueOf;
            TaoLog.m19e("WVWPData", "setHtmlError " + strValueOf + " ,url:" + str);
            return;
        }
        TaoLog.m19e("WVWPData", "isPreInit, abort setHtmlError " + strValueOf + " ,url:" + str);
    }

    public void setJsErrorCode(int i, String str) {
        String strValueOf = String.valueOf(i);
        if (!isPreInit()) {
            this.jsErrorCode = strValueOf;
            TaoLog.m19e("WVWPData", "jsErrorCode " + strValueOf + " ,url:" + str);
            return;
        }
        TaoLog.m19e("WVWPData", "isPreInit, abort set jsErrorCode " + strValueOf + " ,url:" + str);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("WVWPData{ucBkpg=");
        sb.append(this.ucBkpg);
        sb.append(",pageCurrentStatus=");
        sb.append(this.pageCurrentStatus);
        sb.append(",probableReason=");
        sb.append(this.probableReason);
        sb.append(",htmlError=");
        sb.append(this.htmlError);
        sb.append(",jsErrorCode=");
        sb.append(this.jsErrorCode);
        sb.append(",jsError=");
        sb.append(this.jsError);
        sb.append(",stack=");
        sb.append(this.stack);
        sb.append(",t2=");
        sb.append(this.f4t2);
        sb.append(",realRenderType=");
        sb.append(this.realRenderType);
        sb.append(",initRenderType=");
        sb.append(this.initRenderType);
        sb.append(",realGpuType=");
        sb.append(this.realGpuType);
        sb.append(",initGpuType=");
        sb.append(this.initGpuType);
        sb.append(",progress=");
        sb.append(this.progress);
        if (DEBUG) {
            sb.append(",historyStatus=");
            sb.append(this.historyStatus);
        }
        sb.append(C3781i.f5608d);
        return sb.toString();
    }
}
