package com.ali.user.open.jsbridge;

import android.app.Activity;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.Site;
import com.ali.user.open.core.callback.InitResultCallback;
import com.ali.user.open.core.callback.MemberCallback;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.service.OneKeyLoginService;
import com.ali.user.open.core.service.UserTrackerService;
import com.ali.user.open.core.util.CommonUtils;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.core.webview.INavHelper;
import com.ali.user.open.ucc.UccCallback;
import com.ali.user.open.ucc.UccService;
import com.ali.user.open.ucc.biz.UccH5Presenter;
import com.ali.user.open.ucc.biz.UccTrustLoginPresenter;
import com.ali.user.open.ucc.data.DefaultDataProvider;
import com.ali.user.open.ucc.model.UccParams;
import com.ali.user.open.ucc.util.UTHitConstants;
import com.ali.user.open.ucc.util.UTHitUtils;
import com.ali.user.open.ucc.webview.UccSystemJSBridge;
import com.alibaba.fastjson.JSON;
import com.taobao.accs.common.Constants;
import com.taobao.android.sns4android.jsbridge.SNSJsbridge;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class UccJsBridge extends WVApiPlugin {
    private static volatile UccJsBridge instance;
    private final int TYPE_UCC_BIND = 1;
    private final int TYPE_UCC_TRUSTLOGIN = 2;
    private final int TYPE_UCC_UNBIND = 3;
    private final int TYPE_UCC_FETCH_URL = 4;
    private final int TYPE_UCC_FETCH_URL_NO_LOGIN = 5;
    private final int TYPE_UCC_ONEKEY_LOGIN = 6;
    private final int TYPE_UCC_USER_GROW_LOGIN = 7;

    public static UccJsBridge getInstance() {
        if (instance == null) {
            synchronized (UccJsBridge.class) {
                try {
                    if (instance == null) {
                        instance = new UccJsBridge();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("uccBind".equals(str)) {
            uccAction(1, str2, wVCallBackContext);
            return true;
        }
        if ("uccTrustLogin".equals(str)) {
            uccAction(2, str2, wVCallBackContext);
            return true;
        }
        if ("uccUnbind".equals(str)) {
            uccAction(3, str2, wVCallBackContext);
            return true;
        }
        if ("getUIMode".equals(str)) {
            getUIMode(str2, wVCallBackContext);
            return true;
        }
        if ("uccFetchUrl".equals(str)) {
            uccAction(4, str2, wVCallBackContext);
            return true;
        }
        if ("uccFetchUrlNoLogin".equals(str)) {
            uccAction(5, str2, wVCallBackContext);
            return true;
        }
        if ("aluOpenWebViewByUrl".equals(str)) {
            aluOpenWebViewByUrl(str2, wVCallBackContext);
            return true;
        }
        if ("openUrlWithCallback".equals(str)) {
            openUrlWithCallback(str2, wVCallBackContext);
            return true;
        }
        if ("uccOnekeyLogin".equals(str)) {
            uccAction(6, str2, wVCallBackContext);
            return true;
        }
        if ("uccUserGrowContinueLogin".equals(str)) {
            uccAction(7, str2, wVCallBackContext);
            return true;
        }
        if ("getUserToken".equals(str)) {
            getUserToken(str2, wVCallBackContext);
            return true;
        }
        wVCallBackContext.error();
        return false;
    }

    public synchronized void aluOpenWebViewByUrl(String str, WVCallBackContext wVCallBackContext) {
        if (wVCallBackContext == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                try {
                    String str2 = (String) new JSONObject(str).get("url");
                    Bundle bundle = new Bundle();
                    bundle.putString("url", str2);
                    bundle.putString("callFrom", "jsbridge");
                    if (ConfigManager.getInstance().getNavHelper() != null) {
                        ((INavHelper) ConfigManager.getInstance().getNavHelper().newInstance()).navTo(this.mContext, str2);
                    } else {
                        UccH5Presenter.openUrl(this.mContext, bundle, null);
                    }
                    wVCallBackContext.success(new WVResult());
                } catch (Exception e) {
                    e.printStackTrace();
                    onFailCallback(wVCallBackContext, 1199, "系统异常");
                }
            } else {
                onFailCallback(wVCallBackContext, 1108, "参数不能为空");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void openUrlWithCallback(String str, final WVCallBackContext wVCallBackContext) {
        if (wVCallBackContext == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String str2 = (String) jSONObject.opt("url");
                    String str3 = (String) jSONObject.opt(ParamsConstants.Key.PRAMA_TRANSPARENT_H5);
                    Bundle bundle = new Bundle();
                    bundle.putString("url", str2);
                    bundle.putString(ParamsConstants.Key.PRAMA_TRANSPARENT_H5, str3);
                    UccH5Presenter.openUrl(this.mContext, bundle, new UccCallback() { // from class: com.ali.user.open.jsbridge.UccJsBridge.1
                        @Override // com.ali.user.open.ucc.UccCallback
                        public void onSuccess(String str4, Map map) {
                            if (wVCallBackContext != null) {
                                wVCallBackContext.success(new WVResult());
                            }
                        }

                        @Override // com.ali.user.open.ucc.UccCallback
                        public void onFail(String str4, int i, String str5) {
                            UccJsBridge.this.onFailCallback(wVCallBackContext, i, str5);
                        }
                    });
                } catch (Throwable th) {
                    th.printStackTrace();
                    onFailCallback(wVCallBackContext, 1199, "系统异常");
                }
            } else {
                onFailCallback(wVCallBackContext, 1108, "参数不能为空");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void getUIMode(String str, WVCallBackContext wVCallBackContext) {
        if (wVCallBackContext != null) {
            WVResult wVResult = new WVResult();
            wVResult.addData(Constants.KEY_MODE, CommonUtils.getDarkModeStatus(KernelContext.applicationContext) ? "Dark" : "Light");
            wVCallBackContext.success(wVResult);
        }
    }

    private void uccAction(final int i, final String str, final WVCallBackContext wVCallBackContext) {
        if (!KernelContext.sdkInitialized.booleanValue()) {
            try {
                WVPluginManager.registerPlugin(UccSystemJSBridge.ALU_SYSTEM_JSBRIDGE, UccJsBridge.class);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (TextUtils.isEmpty(AliMemberSDK.getMasterSite())) {
                AliMemberSDK.setMasterSite("taobao");
            }
            AliMemberSDK.init(this.mContext.getApplicationContext(), new InitResultCallback() { // from class: com.ali.user.open.jsbridge.UccJsBridge.2
                @Override // com.ali.user.open.core.callback.FailureCallback
                public void onFailure(int i2, String str2) {
                }

                @Override // com.ali.user.open.core.callback.InitResultCallback
                public void onSuccess() {
                    UccJsBridge.this.setUccDataProvider();
                    int i2 = i;
                    if (i2 == 1) {
                        UccJsBridge.this.uccBind(str, wVCallBackContext);
                        return;
                    }
                    if (i2 == 2) {
                        UccJsBridge.this.uccTrustLogin(str, wVCallBackContext);
                        return;
                    }
                    if (i2 == 3) {
                        UccJsBridge.this.uccUnbind(str, wVCallBackContext);
                        return;
                    }
                    if (i2 == 4) {
                        UccJsBridge.this.uccFetchUrl(str, wVCallBackContext);
                        return;
                    }
                    if (i2 == 5) {
                        UccJsBridge.this.uccFetchUrlWithNoLogin(str, wVCallBackContext);
                    } else if (i2 == 6) {
                        UccJsBridge.this.uccOneKeyLogin(str, wVCallBackContext);
                    } else if (i2 == 7) {
                        UccJsBridge.this.uccUserGrowLogin(str, wVCallBackContext);
                    }
                }
            });
            return;
        }
        if (i == 1) {
            uccBind(str, wVCallBackContext);
            return;
        }
        if (i == 2) {
            uccTrustLogin(str, wVCallBackContext);
            return;
        }
        if (i == 3) {
            uccUnbind(str, wVCallBackContext);
            return;
        }
        if (i == 4) {
            uccFetchUrl(str, wVCallBackContext);
            return;
        }
        if (i == 5) {
            uccFetchUrlWithNoLogin(str, wVCallBackContext);
        } else if (i == 6) {
            uccOneKeyLogin(str, wVCallBackContext);
        } else if (i == 7) {
            uccUserGrowLogin(str, wVCallBackContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uccFetchUrl(String str, final WVCallBackContext wVCallBackContext) {
        try {
            try {
                if (AliMemberSDK.getService(UserTrackerService.class) != null) {
                    ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("uccFetchUrl", (Map) JSON.parseObject(str, Map.class));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("site");
            if (TextUtils.isEmpty(strOptString)) {
                onFailCallback(wVCallBackContext, 1108, "site不能为空");
                return;
            }
            if (((UccService) AliMemberSDK.getService(UccService.class)).getUccDataProvider() == null && Site.isHavanaSite(AliMemberSDK.getMasterSite())) {
                setUccDataProvider();
            }
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = "" + ((Object) itKeys.next());
                if (!TextUtils.equals("site", str2)) {
                    map.put(str2, jSONObject.optString(str2));
                }
            }
            ((UccService) AliMemberSDK.getService(UccService.class)).fetchUrl((Activity) this.mContext, strOptString, map, new UccCallback() { // from class: com.ali.user.open.jsbridge.UccJsBridge.3
                @Override // com.ali.user.open.ucc.UccCallback
                public void onSuccess(String str3, Map map2) {
                    WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                    if (wVCallBackContext2 != null) {
                        wVCallBackContext2.success();
                    }
                }

                @Override // com.ali.user.open.ucc.UccCallback
                public void onFail(String str3, int i, String str4) {
                    UccJsBridge uccJsBridge = UccJsBridge.this;
                    WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                    if (TextUtils.isEmpty(str4)) {
                        str4 = "获取页面失败";
                    }
                    uccJsBridge.onFailCallback(wVCallBackContext2, i, str4);
                }
            });
        } catch (Throwable th2) {
            HashMap map2 = new HashMap();
            map2.put("message", th2.getMessage());
            UTHitUtils.send(UTHitConstants.PageUccLogin, "UccLogin_EXCEPTION", null, map2);
            onFailCallback(wVCallBackContext, 1199, "系统异常:" + th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uccFetchUrlWithNoLogin(String str, final WVCallBackContext wVCallBackContext) {
        try {
            try {
                if (AliMemberSDK.getService(UserTrackerService.class) != null) {
                    ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("uccFetchUrlNoLogin", (Map) JSON.parseObject(str, Map.class));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("site");
            if (TextUtils.isEmpty(strOptString)) {
                onFailCallback(wVCallBackContext, 1108, "site不能为空");
                return;
            }
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = "" + ((Object) itKeys.next());
                if (!TextUtils.equals("site", str2)) {
                    map.put(str2, jSONObject.optString(str2));
                }
            }
            map.put(ParamsConstants.Key.PARAM_NO_LOGIN, "1");
            ((UccService) AliMemberSDK.getService(UccService.class)).fetchUrl((Activity) this.mContext, strOptString, map, new UccCallback() { // from class: com.ali.user.open.jsbridge.UccJsBridge.4
                @Override // com.ali.user.open.ucc.UccCallback
                public void onSuccess(String str3, Map map2) {
                    WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                    if (wVCallBackContext2 != null) {
                        wVCallBackContext2.success();
                    }
                }

                @Override // com.ali.user.open.ucc.UccCallback
                public void onFail(String str3, int i, String str4) {
                    UccJsBridge uccJsBridge = UccJsBridge.this;
                    WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                    if (TextUtils.isEmpty(str4)) {
                        str4 = "获取页面失败";
                    }
                    uccJsBridge.onFailCallback(wVCallBackContext2, i, str4);
                }
            });
        } catch (Throwable th2) {
            HashMap map2 = new HashMap();
            map2.put("message", th2.getMessage());
            UTHitUtils.send(UTHitConstants.PageUccLogin, "UccLogin_EXCEPTION", null, map2);
            onFailCallback(wVCallBackContext, 1199, "系统异常:" + th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uccOneKeyLogin(String str, final WVCallBackContext wVCallBackContext) {
        try {
            try {
                if (AliMemberSDK.getService(UserTrackerService.class) != null) {
                    ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("uccOneKeyLogin", (Map) JSON.parseObject(str, Map.class));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            JSONObject jSONObject = new JSONObject(str);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = "" + ((Object) itKeys.next());
                if (!TextUtils.equals("site", str2)) {
                    map.put(str2, jSONObject.optString(str2));
                }
            }
            if (AliMemberSDK.getService(OneKeyLoginService.class) != null) {
                ((OneKeyLoginService) AliMemberSDK.getService(OneKeyLoginService.class)).oneKeyLogin(map, new MemberCallback<String>() { // from class: com.ali.user.open.jsbridge.UccJsBridge.5
                    @Override // com.ali.user.open.core.callback.MemberCallback
                    public void onSuccess(String str3) {
                        WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                        if (wVCallBackContext2 != null) {
                            wVCallBackContext2.success();
                        }
                    }

                    @Override // com.ali.user.open.core.callback.FailureCallback
                    public void onFailure(int i, String str3) {
                        UccJsBridge.this.onFailCallback(wVCallBackContext, i, str3);
                    }
                });
            } else {
                onFailCallback(wVCallBackContext, -1, "service未注册");
            }
        } catch (Throwable th2) {
            HashMap map2 = new HashMap();
            map2.put("message", th2.getMessage());
            UTHitUtils.send(UTHitConstants.PageUccLogin, "UccLogin_EXCEPTION", null, map2);
            onFailCallback(wVCallBackContext, 1199, "系统异常:" + th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uccUserGrowLogin(String str, final WVCallBackContext wVCallBackContext) {
        try {
            try {
                if (AliMemberSDK.getService(UserTrackerService.class) != null) {
                    ((UserTrackerService) AliMemberSDK.getService(UserTrackerService.class)).send("uccUserGrowLogin", (Map) JSON.parseObject(str, Map.class));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("site");
            if (TextUtils.isEmpty(strOptString)) {
                onFailCallback(wVCallBackContext, 1108, "site不能为空");
                return;
            }
            String strOptString2 = jSONObject.optString("requestToken");
            if (TextUtils.isEmpty(strOptString)) {
                onFailCallback(wVCallBackContext, 1108, "requestToken不能为空");
                return;
            }
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = "" + ((Object) itKeys.next());
                if (!TextUtils.equals("site", str2)) {
                    map.put(str2, jSONObject.optString(str2));
                }
            }
            UccParams uccParams = new UccParams();
            uccParams.requestToken = strOptString2;
            UccTrustLoginPresenter.getInstance().userGrowLogin((Activity) this.mContext, uccParams, strOptString, map, new UccCallback() { // from class: com.ali.user.open.jsbridge.UccJsBridge.6
                @Override // com.ali.user.open.ucc.UccCallback
                public void onSuccess(String str3, Map map2) {
                    if (wVCallBackContext != null) {
                        WVResult wVResult = new WVResult();
                        wVResult.setResult("HY_SUCCESS");
                        if (map2 != null) {
                            wVResult.addData("callbackUrl", map2.get("callbackUrl"));
                        }
                        wVCallBackContext.success(wVResult);
                    }
                }

                @Override // com.ali.user.open.ucc.UccCallback
                public void onFail(String str3, int i, String str4) {
                    if (i != 3000) {
                        UccJsBridge.this.onFailCallback(wVCallBackContext, i, str4);
                        return;
                    }
                    if (wVCallBackContext != null) {
                        WVResult wVResult = new WVResult();
                        wVResult.setResult("HY_FAILED");
                        wVResult.addData("code", String.valueOf(i));
                        if (!TextUtils.isEmpty(str4)) {
                            try {
                                JSONObject jSONObject2 = new JSONObject(str4);
                                Iterator<String> itKeys2 = jSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    String str5 = "" + ((Object) itKeys2.next());
                                    if (!TextUtils.equals("site", str5)) {
                                        wVResult.addData(str5, jSONObject2.optString(str5));
                                    }
                                }
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                        wVCallBackContext.error(wVResult);
                    }
                }
            });
        } catch (Throwable th2) {
            HashMap map2 = new HashMap();
            map2.put("message", th2.getMessage());
            UTHitUtils.send(UTHitConstants.PageUccLogin, "UccLogin_EXCEPTION", null, map2);
            onFailCallback(wVCallBackContext, 1199, "系统异常:" + th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uccTrustLogin(String str, final WVCallBackContext wVCallBackContext) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("site");
            if (TextUtils.isEmpty(strOptString)) {
                onFailCallback(wVCallBackContext, 1108, "site不能为空");
                return;
            }
            if (((UccService) AliMemberSDK.getService(UccService.class)).getUccDataProvider() == null && Site.isHavanaSite(AliMemberSDK.getMasterSite())) {
                setUccDataProvider();
            }
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = "" + ((Object) itKeys.next());
                if (!TextUtils.equals("site", str2)) {
                    map.put(str2, jSONObject.optString(str2));
                }
            }
            ((UccService) AliMemberSDK.getService(UccService.class)).trustLogin((Activity) this.mContext, strOptString, map, new UccCallback() { // from class: com.ali.user.open.jsbridge.UccJsBridge.7
                @Override // com.ali.user.open.ucc.UccCallback
                public void onSuccess(String str3, Map map2) {
                    WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                    if (wVCallBackContext2 != null) {
                        wVCallBackContext2.success();
                    }
                }

                @Override // com.ali.user.open.ucc.UccCallback
                public void onFail(String str3, int i, String str4) {
                    UccJsBridge uccJsBridge = UccJsBridge.this;
                    WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                    if (TextUtils.isEmpty(str4)) {
                        str4 = SNSJsbridge.TAOBAO_ERROR_MESSAGE;
                    }
                    uccJsBridge.onFailCallback(wVCallBackContext2, i, str4);
                }
            });
        } catch (Exception e) {
            HashMap map2 = new HashMap();
            map2.put("message", e.getMessage());
            UTHitUtils.send(UTHitConstants.PageUccLogin, "UccLogin_EXCEPTION", null, map2);
            onFailCallback(wVCallBackContext, 1199, "系统异常:" + e.getMessage());
        }
    }

    public void uccBind(String str, WVCallBackContext wVCallBackContext) {
        uccBind((Activity) this.mContext, str, wVCallBackContext);
    }

    public void uccBind(Activity activity, String str, final WVCallBackContext wVCallBackContext) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("site");
            if (TextUtils.isEmpty(strOptString)) {
                onFailCallback(wVCallBackContext, 1108, "site不能为空");
                return;
            }
            if (((UccService) AliMemberSDK.getService(UccService.class)).getUccDataProvider() == null && Site.isHavanaSite(AliMemberSDK.getMasterSite())) {
                setUccDataProvider();
            }
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = "" + ((Object) itKeys.next());
                if (!TextUtils.equals("site", str2)) {
                    map.put(str2, jSONObject.optString(str2));
                }
            }
            ((UccService) AliMemberSDK.getService(UccService.class)).bind(activity, strOptString, map, new UccCallback() { // from class: com.ali.user.open.jsbridge.UccJsBridge.8
                @Override // com.ali.user.open.ucc.UccCallback
                public void onSuccess(String str3, Map map2) {
                    WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                    if (wVCallBackContext2 != null) {
                        wVCallBackContext2.success();
                    }
                }

                @Override // com.ali.user.open.ucc.UccCallback
                public void onFail(String str3, int i, String str4) {
                    UccJsBridge uccJsBridge = UccJsBridge.this;
                    WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                    if (TextUtils.isEmpty(str4)) {
                        str4 = "绑定失败";
                    }
                    uccJsBridge.onFailCallback(wVCallBackContext2, i, str4);
                }
            });
        } catch (Exception e) {
            HashMap map2 = new HashMap();
            map2.put("message", e.getMessage());
            UTHitUtils.send(UTHitConstants.PageUccBind, "UccLogin_EXCEPTION", null, map2);
            onFailCallback(wVCallBackContext, 1199, "系统异常:" + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uccUnbind(String str, final WVCallBackContext wVCallBackContext) {
        try {
            String strOptString = new JSONObject(str).optString("site");
            if (TextUtils.isEmpty(strOptString)) {
                onFailCallback(wVCallBackContext, 1108, "site不能为空");
                return;
            }
            if (((UccService) AliMemberSDK.getService(UccService.class)).getUccDataProvider() == null && Site.isHavanaSite(AliMemberSDK.getMasterSite())) {
                setUccDataProvider();
            }
            ((UccService) AliMemberSDK.getService(UccService.class)).unbind(strOptString, new UccCallback() { // from class: com.ali.user.open.jsbridge.UccJsBridge.9
                @Override // com.ali.user.open.ucc.UccCallback
                public void onSuccess(String str2, Map map) {
                    WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                    if (wVCallBackContext2 != null) {
                        wVCallBackContext2.success();
                    }
                }

                @Override // com.ali.user.open.ucc.UccCallback
                public void onFail(String str2, int i, String str3) {
                    UccJsBridge uccJsBridge = UccJsBridge.this;
                    WVCallBackContext wVCallBackContext2 = wVCallBackContext;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "解绑失败";
                    }
                    uccJsBridge.onFailCallback(wVCallBackContext2, i, str3);
                }
            });
        } catch (Exception e) {
            HashMap map = new HashMap();
            map.put("message", e.getMessage());
            UTHitUtils.send(UTHitConstants.PageUccUnBind, "UccLogin_EXCEPTION", null, map);
            onFailCallback(wVCallBackContext, 1199, "系统异常:" + e.getMessage());
        }
    }

    private void getUserToken(String str, final WVCallBackContext wVCallBackContext) {
        if (((UccService) AliMemberSDK.getService(UccService.class)).getUccDataProvider() == null) {
            setUccDataProvider();
        }
        ((UccService) AliMemberSDK.getService(UccService.class)).getUccDataProvider().getUserToken(AliMemberSDK.getMasterSite(), new MemberCallback<String>() { // from class: com.ali.user.open.jsbridge.UccJsBridge.10
            @Override // com.ali.user.open.core.callback.MemberCallback
            public void onSuccess(String str2) {
                if (wVCallBackContext != null) {
                    WVResult wVResult = new WVResult();
                    wVResult.addData("userToken", str2);
                    wVCallBackContext.success(wVResult);
                }
            }

            @Override // com.ali.user.open.core.callback.FailureCallback
            public void onFailure(int i, String str2) {
                UccJsBridge.this.onFailCallback(wVCallBackContext, i, str2);
            }
        });
    }

    public void setUccDataProvider() {
        ((UccService) AliMemberSDK.getService(UccService.class)).setUccDataProvider(new DefaultDataProvider());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFailCallback(WVCallBackContext wVCallBackContext, int i, String str) {
        if (wVCallBackContext != null) {
            WVResult wVResult = new WVResult();
            wVResult.setResult("HY_FAILED");
            wVResult.addData("code", String.valueOf(i));
            wVResult.addData("message", str);
            wVCallBackContext.error(wVResult);
        }
    }
}
