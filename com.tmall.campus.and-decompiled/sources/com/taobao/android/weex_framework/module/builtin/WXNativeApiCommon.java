package com.taobao.android.weex_framework.module.builtin;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Vibrator;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSInstanceConfig;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.p1469ui.INode;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSSizeUtil;
import com.taobao.android.weex_framework.util.Output;
import com.taobao.android.weex_framework.widget.FontDO;
import com.taobao.android.weex_framework.widget.FontManager;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class WXNativeApiCommon {
    private static final String CANCEL = "Cancel";
    private static final String CANCEL_TITLE = "cancelTitle";
    private static final String DATA = "data";
    private static final String DEFAULT = "default";
    private static final String DURATION = "duration";
    public static final String INSTANCE_ID = "instanceId";
    private static final Object LOCK = new Object();
    protected static final String LOG_TAG = "WXNativeApiModel";
    private static final String MESSAGE = "message";
    private static final int MODULE_INTERVAL = 1;
    private static final int MODULE_TIMEOUT = 0;
    protected static final String MSG_FAILED = "MUS_FAILED";
    private static final String MSG_PARAM_ERR = "MUS_PARAM_ERR";
    protected static final String MSG_SUCCESS = "MUS_SUCCESS";
    public static final String MUS = "com.taobao.android.intent.category.MUS";

    /* JADX INFO: renamed from: OK */
    private static final String f71282OK = "OK";
    private static final String OK_TITLE = "okTitle";
    private static final String RESULT = "result";
    public static final String WEEX_POP_ID = "wx_popId";

    public static void open(WeexInnerModule weexInnerModule, JSONObject jSONObject, WeexCallback weexCallback, WeexCallback weexCallback2) {
        if (jSONObject != null) {
            String string = jSONObject.getString("url");
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(string)) {
                Uri uri = Uri.parse(string);
                String scheme = uri.getScheme();
                if (TextUtils.isEmpty(scheme) || "http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    push(weexInnerModule, jSONObject.toJSONString(), weexCallback);
                } else {
                    try {
                        weexInnerModule.getWeexInstance().getContext().startActivity(new Intent("android.intent.action.VIEW", uri));
                        jSONObject2.put("result", (Object) "MUS_SUCCESS");
                    } catch (Throwable th) {
                        MUSLog.m78527e(LOG_TAG, th);
                        jSONObject2.put("result", (Object) "MUS_FAILED");
                        jSONObject2.put("message", (Object) "Open page failed.");
                        weexCallback = weexCallback2;
                    }
                }
                weexCallback2 = weexCallback;
            } else {
                jSONObject2.put("result", (Object) MSG_PARAM_ERR);
                jSONObject2.put("message", (Object) "The URL parameter is empty.");
            }
            if (weexCallback2 != null) {
                weexCallback2.invoke(jSONObject2);
            }
        }
    }

    public static void close(WeexInnerModule weexInnerModule, JSONObject jSONObject, WeexCallback weexCallback, WeexCallback weexCallback2) {
        JSONObject jSONObject2 = new JSONObject();
        if (weexInnerModule.getWeexInstance().getContext() instanceof Activity) {
            ((Activity) weexInnerModule.getWeexInstance().getContext()).finish();
        } else {
            jSONObject2.put("result", (Object) "MUS_FAILED");
            jSONObject2.put("message", (Object) "Close page failed.");
            weexCallback = weexCallback2;
        }
        if (weexCallback != null) {
            weexCallback.invoke(jSONObject2);
        }
    }

    public static void push(WeexInnerModule weexInnerModule, String str, WeexCallback weexCallback) {
        WeexInstance weexInstance = weexInnerModule.getWeexInstance();
        if (TextUtils.isEmpty(str)) {
            if (weexCallback != null) {
                weexCallback.invoke("MUS_FAILED");
                return;
            }
            return;
        }
        if (WeexAdapterFactory.getNavAdapter() != null && WeexAdapterFactory.getNavAdapter().push(weexInnerModule.getWeexInstance().getContext(), ((WeexInstanceImpl) weexInnerModule.getWeexInstance()).getAdapterMUSInstance(), str)) {
            if (weexCallback != null) {
                weexCallback.invoke("MUS_SUCCESS");
                return;
            }
            return;
        }
        try {
            String string = JSON.parseObject(str).getString("url");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            Uri uri = Uri.parse(string);
            String scheme = uri.getScheme();
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (TextUtils.isEmpty(scheme)) {
                builderBuildUpon.scheme("http");
            }
            Intent intent = new Intent("android.intent.action.VIEW", builderBuildUpon.build());
            intent.addCategory("com.taobao.android.intent.category.MUS");
            intent.putExtra("instanceId", weexInstance.getInstanceId());
            weexInstance.getContext().startActivity(intent);
            if (weexCallback != null) {
                weexCallback.invoke("MUS_SUCCESS");
            }
        } catch (Exception e) {
            MUSLog.m78527e(LOG_TAG, e);
            if (weexCallback != null) {
                weexCallback.invoke("MUS_FAILED");
            }
        }
    }

    public static void pop(WeexInnerModule weexInnerModule, String str, WeexCallback weexCallback) {
        WXModuleAdapterUtil.pop(weexInnerModule.getWeexInstance(), str, weexCallback);
    }

    public static void replace(WeexInnerModule weexInnerModule, String str, WeexCallback weexCallback) {
        WXModuleAdapterUtil.replace(weexInnerModule.getWeexInstance(), str, weexCallback);
    }

    public static void postNotification(WeexInnerModule weexInnerModule, String str, JSONObject jSONObject) {
        Intent intent = new Intent(str);
        for (String str2 : jSONObject.keySet()) {
            intent.putExtra(str2, jSONObject.getString(str2));
        }
        LocalBroadcastManager.getInstance(weexInnerModule.getWeexInstance().getContext()).sendBroadcast(intent);
        try {
            WVStandardEventCenter.postNotificationToJS(str, jSONObject.toJSONString());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030 A[PHI: r3
  0x0030: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v1 java.lang.String), (r3v2 java.lang.String) binds: [B:6:0x0012, B:12:0x002b, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    @SuppressLint({"ShowToast"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void toast(WeexInnerModule weexInnerModule, JSONObject jSONObject) {
        int iIntValue;
        if (weexInnerModule.getWeexInstance().getContext() == null) {
            return;
        }
        String string = "";
        if (jSONObject != null) {
            try {
                string = jSONObject.getString("message");
            } catch (Exception e) {
                MUSLog.m78526e(LOG_TAG, "alert param parse error ", e);
            }
            iIntValue = jSONObject.containsKey("duration") ? jSONObject.getInteger("duration").intValue() : 0;
        }
        if (TextUtils.isEmpty(string)) {
            MUSLog.m78525e(LOG_TAG, "toast param parse is null ");
            return;
        }
        int i = iIntValue > 3 ? 1 : 0;
        Toast toastMakeText = Toast.makeText(weexInnerModule.getWeexInstance().getContext(), string, i);
        toastMakeText.setDuration(i);
        toastMakeText.setText(string);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.show();
    }

    public static void confirm(WeexInnerModule weexInnerModule, JSONObject jSONObject, final WeexCallback weexCallback, Output<Dialog> output) {
        String string;
        String string2;
        String string3;
        if (weexInnerModule.getWeexInstance().getContext() instanceof Activity) {
            final String str = CANCEL;
            if (jSONObject == null) {
                string3 = CANCEL;
                string = "OK";
                string2 = "";
            } else {
                try {
                    string2 = jSONObject.getString("message");
                    try {
                        string = jSONObject.getString(OK_TITLE);
                    } catch (Exception e) {
                        e = e;
                        string = "OK";
                    }
                } catch (Exception e2) {
                    e = e2;
                    string = "OK";
                    string2 = "";
                }
                try {
                    string3 = jSONObject.getString(CANCEL_TITLE);
                } catch (Exception e3) {
                    e = e3;
                    MUSLog.m78526e(LOG_TAG, "confirm param parse error ", e);
                    string3 = CANCEL;
                }
            }
            String str2 = TextUtils.isEmpty(string2) ? "" : string2;
            AlertDialog.Builder builder = new AlertDialog.Builder(weexInnerModule.getWeexInstance().getContext());
            builder.setMessage(str2);
            final String str3 = TextUtils.isEmpty(string) ? "OK" : string;
            if (!TextUtils.isEmpty(string3)) {
                str = string3;
            }
            builder.setPositiveButton(str3, new DialogInterface.OnClickListener() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiCommon.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    WeexCallback weexCallback2 = weexCallback;
                    if (weexCallback2 != null) {
                        weexCallback2.invoke(str3);
                    }
                }
            });
            builder.setNegativeButton(str, new DialogInterface.OnClickListener() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiCommon.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    WeexCallback weexCallback2 = weexCallback;
                    if (weexCallback2 != null) {
                        weexCallback2.invoke(str);
                    }
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
            output.set(alertDialogCreate);
            return;
        }
        MUSLog.m78525e(LOG_TAG, "when call confirm mWXSDKInstance.getContext() must instanceof Activity");
    }

    public static void prompt(WeexInnerModule weexInnerModule, JSONObject jSONObject, final WeexCallback weexCallback, Output<Dialog> output) {
        String string;
        String string2;
        String string3;
        String string4;
        if (weexInnerModule.getWeexInstance().getContext() instanceof Activity) {
            final String str = CANCEL;
            if (jSONObject == null) {
                string = CANCEL;
                string2 = "OK";
                string4 = "";
                string3 = string4;
            } else {
                try {
                    string3 = jSONObject.getString("message");
                    try {
                        string2 = jSONObject.getString(OK_TITLE);
                        try {
                            string = jSONObject.getString(CANCEL_TITLE);
                            try {
                                string4 = jSONObject.getString("default");
                            } catch (Exception e) {
                                e = e;
                                MUSLog.m78526e(LOG_TAG, "confirm param parse error ", e);
                                string4 = "";
                            }
                        } catch (Exception e2) {
                            e = e2;
                            string = CANCEL;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        string = CANCEL;
                        string2 = "OK";
                    }
                } catch (Exception e4) {
                    e = e4;
                    string = CANCEL;
                    string2 = "OK";
                    string3 = "";
                }
            }
            String str2 = TextUtils.isEmpty(string3) ? "" : string3;
            AlertDialog.Builder builder = new AlertDialog.Builder(weexInnerModule.getWeexInstance().getContext());
            builder.setMessage(str2);
            final EditText editText = new EditText(weexInnerModule.getWeexInstance().getContext());
            editText.setText(string4);
            builder.setView(editText);
            final String str3 = TextUtils.isEmpty(string2) ? "OK" : string2;
            if (!TextUtils.isEmpty(string)) {
                str = string;
            }
            builder.setPositiveButton(str3, new DialogInterface.OnClickListener() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiCommon.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (weexCallback != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", (Object) str3);
                        jSONObject2.put("data", (Object) editText.getText().toString());
                        weexCallback.invoke(jSONObject2);
                    }
                }
            }).setNegativeButton(str, new DialogInterface.OnClickListener() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiCommon.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (weexCallback != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", (Object) str);
                        jSONObject2.put("data", (Object) editText.getText().toString());
                        weexCallback.invoke(jSONObject2);
                    }
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
            output.set(alertDialogCreate);
            return;
        }
        MUSLog.m78524e("when call prompt mWXSDKInstance.getContext() must instanceof Activity");
    }

    public static void alert(WeexInnerModule weexInnerModule, JSONObject jSONObject, final WeexCallback weexCallback, Output<Dialog> output) {
        String string;
        String string2;
        if (weexInnerModule.getWeexInstance().getContext() instanceof Activity) {
            if (jSONObject == null) {
                string2 = "OK";
                string = "";
            } else {
                try {
                    string = jSONObject.getString("message");
                } catch (Exception e) {
                    e = e;
                    string = "";
                }
                try {
                    string2 = jSONObject.getString(OK_TITLE);
                } catch (Exception e2) {
                    e = e2;
                    MUSLog.m78526e(LOG_TAG, "alert param parse error ", e);
                    string2 = "OK";
                }
            }
            String str = TextUtils.isEmpty(string) ? "" : string;
            AlertDialog.Builder builder = new AlertDialog.Builder(weexInnerModule.getWeexInstance().getContext());
            builder.setMessage(str);
            final String str2 = TextUtils.isEmpty(string2) ? "OK" : string2;
            builder.setPositiveButton(str2, new DialogInterface.OnClickListener() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiCommon.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    WeexCallback weexCallback2 = weexCallback;
                    if (weexCallback2 != null) {
                        weexCallback2.invoke(str2);
                    }
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
            output.set(alertDialogCreate);
            return;
        }
        MUSLog.m78525e(LOG_TAG, "when call alert mWXSDKInstance.getContext() must instanceof Activity");
    }

    public static void addRule(WeexInnerModule weexInnerModule, String str, JSONObject jSONObject) {
        MUSDKAdapterInstance adapterMUSInstance = ((WeexInstanceImpl) weexInnerModule.getWeexInstance()).getAdapterMUSInstance();
        if (adapterMUSInstance == null || adapterMUSInstance.isDestroyed() || !TextUtils.equals(MUSConstants.FONT_FACE, str)) {
            return;
        }
        if (adapterMUSInstance.getInstanceConfig() != null && adapterMUSInstance.getInstanceConfig().getMusRenderType() == MUSInstanceConfig.MUSRenderType.MUSRenderTypeUnicorn) {
            adapterMUSInstance.registerCSSRule(str, jSONObject);
            return;
        }
        FontDO fontDO = parseFontDO(jSONObject, adapterMUSInstance);
        if (fontDO == null || TextUtils.isEmpty(fontDO.getFontFamilyName())) {
            return;
        }
        synchronized (LOCK) {
            try {
                FontDO font = FontManager.getInstance().getFont(fontDO.getFontFamilyName());
                if (font == null || !TextUtils.equals(font.getUrl(), fontDO.getUrl())) {
                    FontManager.getInstance().putFont(fontDO);
                    FontManager.getInstance().loadTypeface(fontDO, true);
                } else {
                    FontManager.getInstance().loadTypeface(font, true);
                }
            } finally {
            }
        }
    }

    public static JSONObject getBoundingClientRect(WeexInnerModule weexInnerModule, final String str) {
        final MUSDKAdapterInstance adapterMUSInstance = ((WeexInstanceImpl) weexInnerModule.getWeexInstance()).getAdapterMUSInstance();
        FutureTask futureTask = new FutureTask(new Callable<JSONObject>() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiCommon.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public JSONObject call() throws Exception {
                Rect globalVisibleRect;
                View attachedView;
                int i;
                int top2;
                int i2;
                int i3;
                int i4;
                int i5;
                int i6;
                JSONObject jSONObject = new JSONObject();
                int i7 = 0;
                if ("_root".equals(str)) {
                    View renderRoot = adapterMUSInstance.getRenderRoot();
                    int measuredWidth = renderRoot.getMeasuredWidth();
                    int measuredHeight = renderRoot.getMeasuredHeight();
                    int[] iArr = new int[2];
                    renderRoot.getLocationOnScreen(iArr);
                    i3 = iArr[0];
                    i = iArr[1];
                    i4 = i3 + measuredWidth;
                    i5 = i + measuredHeight;
                    i6 = measuredHeight;
                    i2 = measuredWidth;
                    top2 = 0;
                } else {
                    try {
                        INode iNodeFindNodeById = adapterMUSInstance.findNodeById(Integer.parseInt(str));
                        if (iNodeFindNodeById == null || (globalVisibleRect = iNodeFindNodeById.getGlobalVisibleRect()) == null || (attachedView = iNodeFindNodeById.getAttachedView()) == null) {
                            return null;
                        }
                        int[] iArr2 = new int[2];
                        attachedView.getLocationOnScreen(iArr2);
                        int i8 = iArr2[0] + globalVisibleRect.left;
                        i = globalVisibleRect.top + iArr2[1];
                        int right = iNodeFindNodeById.getRight() - iNodeFindNodeById.getLeft();
                        int bottom = iNodeFindNodeById.getBottom() - iNodeFindNodeById.getTop();
                        int i9 = i8 + right;
                        int i10 = i + bottom;
                        int left = iNodeFindNodeById.getLeft();
                        top2 = iNodeFindNodeById.getTop();
                        i2 = right;
                        i3 = i8;
                        i4 = i9;
                        i7 = left;
                        i5 = i10;
                        i6 = bottom;
                    } catch (NumberFormatException e) {
                        MUSLog.m78527e("nativeApi.getGlobalVisibleRect err: ref format not a number", e);
                        return null;
                    }
                }
                float fPx2dipf = MUSSizeUtil.px2dipf(adapterMUSInstance.getUIContext(), i3);
                float fPx2dipf2 = MUSSizeUtil.px2dipf(adapterMUSInstance.getUIContext(), i);
                float fPx2dipf3 = MUSSizeUtil.px2dipf(adapterMUSInstance.getUIContext(), i2);
                float fPx2dipf4 = MUSSizeUtil.px2dipf(adapterMUSInstance.getUIContext(), i6);
                float fPx2dipf5 = MUSSizeUtil.px2dipf(adapterMUSInstance.getUIContext(), i4);
                float fPx2dipf6 = MUSSizeUtil.px2dipf(adapterMUSInstance.getUIContext(), i5);
                float fPx2dipf7 = MUSSizeUtil.px2dipf(adapterMUSInstance.getUIContext(), i7);
                float fPx2dipf8 = MUSSizeUtil.px2dipf(adapterMUSInstance.getUIContext(), top2);
                jSONObject.put("x", (Object) Float.valueOf(fPx2dipf));
                jSONObject.put("y", (Object) Float.valueOf(fPx2dipf2));
                jSONObject.put("left", (Object) Float.valueOf(fPx2dipf));
                jSONObject.put("top", (Object) Float.valueOf(fPx2dipf2));
                jSONObject.put("right", (Object) Float.valueOf(fPx2dipf5));
                jSONObject.put("bottom", (Object) Float.valueOf(fPx2dipf6));
                jSONObject.put("width", (Object) Float.valueOf(fPx2dipf3));
                jSONObject.put("height", (Object) Float.valueOf(fPx2dipf4));
                jSONObject.put("relativeX", (Object) Float.valueOf(fPx2dipf7));
                jSONObject.put("relativeY", (Object) Float.valueOf(fPx2dipf8));
                return jSONObject;
            }
        });
        adapterMUSInstance.postTaskToMain(futureTask);
        try {
            return (JSONObject) futureTask.get(500L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
            MUSLog.m78524e("nativeApi.getGlobalVisibleRect err: timeout");
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static void vibrate(WeexInnerModule weexInnerModule, Integer num) {
        if (weexInnerModule.getWeexInstance().getContext() == null) {
            return;
        }
        ((Vibrator) weexInnerModule.getWeexInstance().getContext().getSystemService("vibrator")).vibrate(num.intValue());
    }

    @Nullable
    private static FontDO parseFontDO(JSONObject jSONObject, MUSDKInstance mUSDKInstance) {
        if (jSONObject == null) {
            return null;
        }
        return new FontDO(jSONObject.getString("fontFamily"), jSONObject.getString("src"), mUSDKInstance);
    }
}
