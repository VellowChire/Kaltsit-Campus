package com.taobao.agoo.control;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.init.Launcher_InitPush;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.ForeBackManager;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.ICallback;
import com.taobao.agoo.IRegister;
import com.taobao.agoo.TaobaoRegister;
import com.unionpay.tsmservice.mini.data.Constant;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.Config;
import org.android.agoo.control.NotifManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class RequestListener implements AccsDataListener {
    public static AgooBindCache mAgooBindCache;
    public Map<String, ICallback> mListeners = new HashMap();

    @Override // com.taobao.accs.base.AccsDataListener
    public void onAntiBrush(boolean z, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onBind(String str, int i, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onConnected(TaoBaseService.ConnectInfo connectInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onDisconnected(TaoBaseService.ConnectInfo connectInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onUnbind(String str, int i, TaoBaseService.ExtraInfo extraInfo) {
    }

    public RequestListener(Context context) {
        if (mAgooBindCache == null) {
            mAgooBindCache = new AgooBindCache(context.getApplicationContext());
        }
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onResponse(String str, String str2, int i, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        boolean zEquals;
        try {
            if (NotifManager.getServiceId(GlobalClientInfo.getContext(), "AgooDeviceCmd").equals(str)) {
                ICallback iCallback = this.mListeners.get(str2);
                if (i == 200) {
                    String str3 = new String(bArr, SymbolExpUtil.CHARSET_UTF8);
                    ALog.m78457i("RequestListener", "RequestListener onResponse", "dataId", str2, "listener", iCallback, "json", str3);
                    JSONObject jSONObject = new JSONObject(str3);
                    String string = JsonUtility.getString(jSONObject, Constant.KEY_RESULT_CODE, null);
                    String string2 = JsonUtility.getString(jSONObject, "cmd", null);
                    if (!"success".equals(string)) {
                        if (iCallback != null) {
                            iCallback.onFailure(String.valueOf(string), "agoo server error");
                        }
                        if (zEquals) {
                            return;
                        } else {
                            return;
                        }
                    }
                    if ("register".equals(string2)) {
                        String string3 = JsonUtility.getString(jSONObject, "deviceId", null);
                        if (!TextUtils.isEmpty(string3)) {
                            TaobaoRegister.setIsRegisterSuccess(true);
                            ForeBackManager.getManager().reportSaveClickMessage();
                            Config.setDeviceToken(GlobalClientInfo.getContext(), string3);
                            mAgooBindCache.onAgooRegister(GlobalClientInfo.getContext().getPackageName());
                            if (iCallback instanceof IRegister) {
                                UtilityImpl.saveUtdid("Agoo_AppStore", GlobalClientInfo.getContext());
                                ((IRegister) iCallback).onSuccess(string3);
                            }
                        } else if (iCallback != null) {
                            iCallback.onFailure("", "agoo server error deviceid null");
                        }
                        if (NotifManager.getServiceId(GlobalClientInfo.getContext(), "AgooDeviceCmd").equals(str)) {
                            this.mListeners.remove(str2);
                            return;
                        }
                        return;
                    }
                    if ("setAlias".equals(string2)) {
                        handleSetAlias(jSONObject, iCallback);
                        if (NotifManager.getServiceId(GlobalClientInfo.getContext(), "AgooDeviceCmd").equals(str)) {
                            this.mListeners.remove(str2);
                            return;
                        }
                        return;
                    }
                    if ("removeAlias".equals(string2)) {
                        Config.setPushAliasToken(GlobalClientInfo.getContext(), null);
                        if (iCallback != null) {
                            iCallback.onSuccess();
                        }
                        mAgooBindCache.onAgooAliasUnBind();
                        if (NotifManager.getServiceId(GlobalClientInfo.getContext(), "AgooDeviceCmd").equals(str)) {
                            this.mListeners.remove(str2);
                            return;
                        }
                        return;
                    }
                    if (("enablePush".equals(string2) || "disablePush".equals(string2)) && iCallback != null) {
                        iCallback.onSuccess();
                    }
                } else if (iCallback != null) {
                    iCallback.onFailure(String.valueOf(i), "accs channel error");
                }
            }
            if (!NotifManager.getServiceId(GlobalClientInfo.getContext(), "AgooDeviceCmd").equals(str)) {
                return;
            }
        } catch (Throwable th) {
            try {
                ALog.m78455e("RequestListener", "onResponse", th, new Object[0]);
                if (!NotifManager.getServiceId(GlobalClientInfo.getContext(), "AgooDeviceCmd").equals(str)) {
                    return;
                }
            } finally {
                if (NotifManager.getServiceId(GlobalClientInfo.getContext(), "AgooDeviceCmd").equals(str)) {
                    this.mListeners.remove(str2);
                }
            }
        }
        this.mListeners.remove(str2);
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onSendData(String str, String str2, int i, TaoBaseService.ExtraInfo extraInfo) {
        String str3 = NotifManager.tokenReportDataId;
        if (TextUtils.isEmpty(str3) || !str3.equals(str2)) {
            return;
        }
        Launcher_InitPush.manuMonitor.result = i == 200;
        Launcher_InitPush.monitorNow(GlobalClientInfo.getContext());
    }

    public final void handleSetAlias(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        String string = JsonUtility.getString(jSONObject, "pushAliasToken", null);
        if (TextUtils.isEmpty(string)) {
            if (iCallback != null) {
                iCallback.onFailure("", "agoo server error-pushtoken null");
            }
        } else {
            Config.setPushAliasToken(GlobalClientInfo.getContext(), string);
            if (iCallback != null) {
                iCallback.onSuccess();
                mAgooBindCache.onAgooAliasBind(iCallback.extra);
            }
        }
    }
}
