package com.taobao.android.weex_framework.module.builtin;

import android.app.Dialog;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.RunnableEx;

/* JADX INFO: loaded from: classes6.dex */
public class WXNavigatorModule extends WeexInnerModule {
    private static final String CANCEL = "Cancel";
    private static final String CANCEL_TITLE = "cancelTitle";
    private static final String DATA = "data";
    private static final String DEFAULT = "default";
    private static final String DURATION = "duration";
    public static final String INSTANCE_ID = "instanceId";
    protected static final String LOG_TAG = "MUSNativeApiModel";
    private static final String MESSAGE = "message";
    private static final int MODULE_INTERVAL = 1;
    private static final int MODULE_TIMEOUT = 0;
    protected static final String MSG_FAILED = "MUS_FAILED";
    private static final String MSG_PARAM_ERR = "MUS_PARAM_ERR";
    protected static final String MSG_SUCCESS = "MUS_SUCCESS";
    public static final String MUS = "com.taobao.android.intent.category.MUS";

    /* JADX INFO: renamed from: OK */
    private static final String f71283OK = "OK";
    private static final String OK_TITLE = "okTitle";
    private static final String RESULT = "result";
    public static final String WEEX_POP_ID = "wx_popId";
    private Dialog mActiveDialog;
    public static final String[] METHODS = {"open", "close", AtomString.ATOM_EXT_push, AtomString.ATOM_EXT_pop, AtomString.ATOM_EXT_replace, "addEventListener", "removeEventListener"};
    private static final Object LOCK = new Object();

    @Override // com.taobao.android.weex.module.WeexInnerModule, com.taobao.android.weex.WeexModule
    public void onMainThreadDestroy() {
        super.onMainThreadDestroy();
        Dialog dialog = this.mActiveDialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.mActiveDialog.dismiss();
    }

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, final WeexValue[] weexValueArr) throws Exception {
        str2.hashCode();
        switch (str2) {
            case "addEventListener":
                addEventListener(weexValueArr);
                break;
            case "removeEventListener":
                removeEventListener(weexValueArr);
                break;
            case "pop":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNavigatorModule.4
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNavigatorModule wXNavigatorModule = WXNavigatorModule.this;
                        WXNativeApiCommon.pop(wXNavigatorModule, wXNavigatorModule.getArg(weexValueArr, 0).toStringValue(), WXNavigatorModule.this.getCallback(weexValueArr, 1));
                    }
                });
                break;
            case "open":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNavigatorModule.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNavigatorModule wXNavigatorModule = WXNavigatorModule.this;
                        WXNativeApiCommon.open(wXNavigatorModule, wXNavigatorModule.getArg(weexValueArr, 0).toJSONObjectOrNull(), WXNavigatorModule.this.getCallback(weexValueArr, 1), WXNavigatorModule.this.getCallback(weexValueArr, 2));
                    }
                });
                break;
            case "push":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNavigatorModule.3
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNavigatorModule wXNavigatorModule = WXNavigatorModule.this;
                        WXNativeApiCommon.push(wXNavigatorModule, wXNavigatorModule.getArg(weexValueArr, 0).toStringValueOrNull(), WXNavigatorModule.this.getCallback(weexValueArr, 1));
                    }
                });
                break;
            case "close":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNavigatorModule.2
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNavigatorModule wXNavigatorModule = WXNavigatorModule.this;
                        WXNativeApiCommon.close(wXNavigatorModule, wXNavigatorModule.getArg(weexValueArr, 0).toJSONObjectOrNull(), WXNavigatorModule.this.getCallback(weexValueArr, 1), WXNavigatorModule.this.getCallback(weexValueArr, 2));
                    }
                });
                break;
            case "replace":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNavigatorModule.5
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNavigatorModule wXNavigatorModule = WXNavigatorModule.this;
                        WXNativeApiCommon.replace(wXNavigatorModule, wXNavigatorModule.getArg(weexValueArr, 0).toStringValue(), WXNavigatorModule.this.getCallback(weexValueArr, 1));
                    }
                });
                break;
        }
        return null;
    }

    private void addEventListener(final WeexValue[] weexValueArr) {
        executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNavigatorModule.6
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexInstanceImpl weexInstanceImpl = (WeexInstanceImpl) WXNavigatorModule.this.getWeexInstance();
                String stringValueOrNull = WXNavigatorModule.this.getArg(weexValueArr, 0).toStringValueOrNull();
                final WeexCallback callback = WXNavigatorModule.this.getCallback(weexValueArr, 1);
                if ("goback".equalsIgnoreCase(stringValueOrNull)) {
                    if (callback != null) {
                        weexInstanceImpl.addGoBackEventCallback(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNavigatorModule.6.1
                            @Override // com.taobao.android.weex_framework.util.RunnableEx
                            public void safeRun() throws Exception {
                                callback.invokeAndKeepAlive(new Object[0]);
                            }
                        });
                    }
                } else {
                    MUSLog.m78525e("NavigatorModule", "Unknown event name: " + stringValueOrNull);
                }
            }
        });
    }

    private void removeEventListener(final WeexValue[] weexValueArr) {
        executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNavigatorModule.7
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() {
                String stringValueOrNull = WXNavigatorModule.this.getArg(weexValueArr, 0).toStringValueOrNull();
                WeexInstanceImpl weexInstanceImpl = (WeexInstanceImpl) WXNavigatorModule.this.getWeexInstance();
                if ("goback".equalsIgnoreCase(stringValueOrNull)) {
                    weexInstanceImpl.clearGoBackEventCallbacks();
                    return;
                }
                MUSLog.m78525e("NavigatorModule", "Unknown event name: " + stringValueOrNull);
            }
        });
    }
}
