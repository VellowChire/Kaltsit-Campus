package android.taobao.windvane.extra.jsbridge;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.service.WVEventContext;
import android.taobao.windvane.service.WVEventListener;
import android.taobao.windvane.service.WVEventResult;
import android.taobao.windvane.service.WVEventService;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVACCS extends WVApiPlugin {
    private static final String serviceClassName = "android.taobao.windvane.extra.jsbridge.WVACCSService";
    private static final String serviceIdDefault = "windvane";
    protected ArrayList<String> serviceIdList = new ArrayList<>();

    public static class ACCSWVEventListener implements WVEventListener {
        public WeakReference<IWVWebView> webview;

        public ACCSWVEventListener(IWVWebView iWVWebView) {
            this.webview = new WeakReference<>(iWVWebView);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.taobao.windvane.service.WVEventListener
        public WVEventResult onEvent(int i, WVEventContext wVEventContext, Object... objArr) {
            IWVWebView iWVWebView = this.webview.get();
            if (iWVWebView == null) {
                if (TaoLog.getLogStatus()) {
                    TaoLog.m19e("ACCS", "webview is recycled");
                }
                return null;
            }
            switch (i) {
                case 5001:
                    String str = (String) objArr[0];
                    String str2 = new String((byte[]) objArr[1]);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(Constants.KEY_SERVICE_ID, str);
                        jSONObject.put("resultData", str2);
                        String string = jSONObject.toString();
                        iWVWebView.fireEvent("WV.Event.ACCS.OnData", string);
                        if (TaoLog.getLogStatus()) {
                            TaoLog.m22i("ACCS", string);
                        }
                        break;
                    } catch (Throwable unused) {
                    }
                    return null;
                case 5002:
                    iWVWebView.fireEvent("WV.Event.ACCS.OnConnected", "{}");
                    if (TaoLog.getLogStatus()) {
                        TaoLog.m19e("ACCS", "ACCS connect");
                    }
                    return null;
                case 5003:
                    iWVWebView.fireEvent("WV.Event.ACCS.OnDisConnected", "{}");
                    if (TaoLog.getLogStatus()) {
                        TaoLog.m19e("ACCS", "ACCS disconnect");
                    }
                    return null;
                default:
                    return null;
            }
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, IWVWebView iWVWebView) {
        super.initialize(context, iWVWebView);
        init(context);
    }

    private void init(Context context) {
        WVEventService.getInstance().addEventListener(new ACCSWVEventListener(this.mWebView));
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("bindService".equals(str)) {
            bindService(wVCallBackContext, str2);
            return true;
        }
        if ("unBindService".equals(str)) {
            unBindService(wVCallBackContext, str2);
            return true;
        }
        if ("setData".equals(str)) {
            setData(wVCallBackContext, str2);
            return true;
        }
        if (!"connectionState".equals(str)) {
            return false;
        }
        connectionState(wVCallBackContext, str2);
        return true;
    }

    private void bindService(WVCallBackContext wVCallBackContext, String str) {
        String strOptString;
        try {
            strOptString = new JSONObject(str).optString(Constants.KEY_SERVICE_ID, "");
        } catch (JSONException unused) {
            wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            return;
        }
        if (this.serviceIdList == null) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                this.serviceIdList = arrayList;
                arrayList.add("windvane");
                ACCSManager.registerSerivce(this.mContext.getApplicationContext(), "windvane", serviceClassName);
            } catch (Exception unused2) {
            }
        }
        if (this.serviceIdList.contains(strOptString)) {
            wVCallBackContext.success();
        } else {
            if (this.mContext != null) {
                this.serviceIdList.add(strOptString);
                ACCSManager.registerSerivce(this.mContext.getApplicationContext(), "windvane", serviceClassName);
                wVCallBackContext.success();
                return;
            }
            wVCallBackContext.error();
        }
    }

    private void unBindService(WVCallBackContext wVCallBackContext, String str) {
        String strOptString;
        try {
            strOptString = new JSONObject(str).optString(Constants.KEY_SERVICE_ID, "");
        } catch (JSONException unused) {
            wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            return;
        }
        if (this.serviceIdList == null) {
            this.serviceIdList = new ArrayList<>();
        }
        if (!this.serviceIdList.contains(strOptString)) {
            wVCallBackContext.success();
        } else {
            if (this.mContext != null) {
                this.serviceIdList.remove(strOptString);
                ACCSManager.unregisterService(this.mContext.getApplicationContext(), strOptString);
                wVCallBackContext.success();
                return;
            }
            wVCallBackContext.error();
        }
    }

    private void setData(WVCallBackContext wVCallBackContext, String str) {
        ACCSManager.AccsRequest accsRequest;
        String str2;
        String str3;
        ACCSManager.AccsRequest accsRequest2;
        String strOptString;
        String str4;
        JSONObject jSONObject;
        String str5;
        String strOptString2;
        boolean zOptBoolean;
        int iOptInt;
        URL url;
        ACCSManager.AccsRequest accsRequest3;
        try {
            jSONObject = new JSONObject(str);
            strOptString = jSONObject.optString(Constants.KEY_SERVICE_ID, "");
        } catch (JSONException unused) {
            accsRequest = null;
            str2 = null;
        }
        try {
        } catch (JSONException unused2) {
            str2 = strOptString;
            accsRequest = null;
            str3 = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "serviceId " + strOptString + " is not bind!");
            wVCallBackContext.error(wVResult);
            return;
        }
        String strOptString3 = jSONObject.optString("userId", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(WeexContainerFragment.KEY_OPTIONS);
        String strOptString4 = jSONObject.optString("data", "");
        if (jSONObjectOptJSONObject == null) {
            try {
                wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
                return;
            } catch (JSONException unused3) {
                str3 = strOptString4;
            }
        } else {
            try {
                String strOptString5 = jSONObjectOptJSONObject.optString("dataId", "");
                String strOptString6 = jSONObjectOptJSONObject.optString("host", "");
                strOptString2 = jSONObjectOptJSONObject.optString("tag", "");
                zOptBoolean = jSONObjectOptJSONObject.optBoolean("isUnit", false);
                iOptInt = jSONObjectOptJSONObject.optInt("timeout", 0);
                String strOptString7 = jSONObjectOptJSONObject.optString("target", "");
                String strOptString8 = jSONObjectOptJSONObject.optString(Constants.KEY_BUSINESSID, "");
                try {
                    url = new URL(strOptString6);
                } catch (Exception unused4) {
                    url = null;
                }
                str5 = strOptString4;
                try {
                    accsRequest3 = new ACCSManager.AccsRequest(strOptString3, strOptString, strOptString4.getBytes(), strOptString5, strOptString7, url, strOptString8);
                } catch (JSONException unused5) {
                    str3 = str5;
                    str2 = strOptString;
                    accsRequest = null;
                }
            } catch (JSONException unused6) {
                str5 = strOptString4;
            }
            try {
                accsRequest3.setTag(strOptString2);
                accsRequest3.setIsUnitBusiness(zOptBoolean);
                accsRequest3.setTimeOut(iOptInt);
                str4 = str5;
                accsRequest2 = accsRequest3;
            } catch (JSONException unused7) {
                str3 = str5;
                accsRequest = accsRequest3;
                str2 = strOptString;
                wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
                accsRequest2 = accsRequest;
                strOptString = str2;
                str4 = str3;
            }
            if (!TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(str4) || accsRequest2 == null) {
                wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            } else {
                ACCSManager.sendData(this.mContext, accsRequest2);
                wVCallBackContext.success();
                return;
            }
        }
        str2 = strOptString;
        accsRequest = null;
        wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
        accsRequest2 = accsRequest;
        strOptString = str2;
        str4 = str3;
        if (!TextUtils.isEmpty(strOptString)) {
        }
        wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
    }

    private void connectionState(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        try {
            if (ACCSManager.getChannelState(this.mContext) == null) {
                wVResult.addData("status", "false");
                wVCallBackContext.error();
            }
        } catch (Exception unused) {
            wVResult.addData("status", "false");
            wVCallBackContext.error();
        }
        wVResult.addData("status", "true");
        wVCallBackContext.success(wVResult);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        if (this.mContext != null && this.serviceIdList != null) {
            for (int i = 0; i < this.serviceIdList.size(); i++) {
                ACCSManager.unregisterService(this.mContext.getApplicationContext(), this.serviceIdList.get(i));
            }
            this.serviceIdList.clear();
            this.serviceIdList = null;
        }
        super.onDestroy();
    }
}
