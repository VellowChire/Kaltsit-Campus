package com.taobao.android.weex_framework.module.builtin;

import android.app.Dialog;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.Output;
import com.taobao.android.weex_framework.util.RunnableEx;

/* JADX INFO: loaded from: classes6.dex */
public class WXNativeApiModule extends WeexInnerModule {
    public static final String[] METHODS = {"open", "close", AtomString.ATOM_EXT_push, AtomString.ATOM_EXT_pop, "postNotification", "toast", "confirm", "prompt", "alert", "addRule", AtomString.ATOM_EXT_getBoundingClientRect, "vibrate", AtomString.ATOM_EXT_replace};
    private Dialog mActiveDialog;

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
            case "addRule":
                WXNativeApiCommon.addRule(this, getArg(weexValueArr, 0).toStringValueOrNull(), getArg(weexValueArr, 1).toJSONObjectOrNull());
                return null;
            case "prompt":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.8
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNativeApiModule wXNativeApiModule = WXNativeApiModule.this;
                        WXNativeApiCommon.prompt(wXNativeApiModule, wXNativeApiModule.getArg(weexValueArr, 0).toJSONObjectOrNull(), WXNativeApiModule.this.getCallback(weexValueArr, 1), new Output<Dialog>() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.8.1
                            @Override // com.taobao.android.weex_framework.util.Output
                            public void set(Dialog dialog) {
                                WXNativeApiModule.this.mActiveDialog = dialog;
                            }
                        });
                    }
                });
                return null;
            case "getBoundingClientRect":
                return WeexValueImpl.ofJSON(WXNativeApiCommon.getBoundingClientRect(this, getArg(weexValueArr, 0).toStringValueOrNull()));
            case "pop":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.4
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNativeApiModule wXNativeApiModule = WXNativeApiModule.this;
                        WXNativeApiCommon.pop(wXNativeApiModule, wXNativeApiModule.getArg(weexValueArr, 0).toStringValue(), WXNativeApiModule.this.getCallback(weexValueArr, 1));
                    }
                });
                return null;
            case "open":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNativeApiModule wXNativeApiModule = WXNativeApiModule.this;
                        WXNativeApiCommon.open(wXNativeApiModule, wXNativeApiModule.getArg(weexValueArr, 0).toJSONObjectOrNull(), WXNativeApiModule.this.getCallback(weexValueArr, 1), WXNativeApiModule.this.getCallback(weexValueArr, 2));
                    }
                });
                return null;
            case "push":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.3
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNativeApiModule wXNativeApiModule = WXNativeApiModule.this;
                        WXNativeApiCommon.push(wXNativeApiModule, wXNativeApiModule.getArg(weexValueArr, 0).toStringValueOrNull(), WXNativeApiModule.this.getCallback(weexValueArr, 1));
                    }
                });
                return null;
            case "alert":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.9
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNativeApiModule wXNativeApiModule = WXNativeApiModule.this;
                        WXNativeApiCommon.alert(wXNativeApiModule, wXNativeApiModule.getArg(weexValueArr, 0).toJSONObjectOrNull(), WXNativeApiModule.this.getCallback(weexValueArr, 1), new Output<Dialog>() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.9.1
                            @Override // com.taobao.android.weex_framework.util.Output
                            public void set(Dialog dialog) {
                                WXNativeApiModule.this.mActiveDialog = dialog;
                            }
                        });
                    }
                });
                return null;
            case "close":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.2
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNativeApiModule wXNativeApiModule = WXNativeApiModule.this;
                        WXNativeApiCommon.close(wXNativeApiModule, wXNativeApiModule.getArg(weexValueArr, 0).toJSONObjectOrNull(), WXNativeApiModule.this.getCallback(weexValueArr, 1), WXNativeApiModule.this.getCallback(weexValueArr, 2));
                    }
                });
                return null;
            case "toast":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.6
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNativeApiModule wXNativeApiModule = WXNativeApiModule.this;
                        WXNativeApiCommon.toast(wXNativeApiModule, wXNativeApiModule.getArg(weexValueArr, 0).toJSONObjectOrNull());
                    }
                });
                return null;
            case "vibrate":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.10
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNativeApiModule wXNativeApiModule = WXNativeApiModule.this;
                        WXNativeApiCommon.vibrate(wXNativeApiModule, Integer.valueOf(wXNativeApiModule.getArg(weexValueArr, 0).toIntValueSafe(0)));
                    }
                });
                return null;
            case "confirm":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.7
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNativeApiModule wXNativeApiModule = WXNativeApiModule.this;
                        WXNativeApiCommon.confirm(wXNativeApiModule, wXNativeApiModule.getArg(weexValueArr, 0).toJSONObjectOrNull(), WXNativeApiModule.this.getCallback(weexValueArr, 1), new Output<Dialog>() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.7.1
                            @Override // com.taobao.android.weex_framework.util.Output
                            public void set(Dialog dialog) {
                                WXNativeApiModule.this.mActiveDialog = dialog;
                            }
                        });
                    }
                });
                return null;
            case "replace":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.11
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNativeApiModule wXNativeApiModule = WXNativeApiModule.this;
                        WXNativeApiCommon.replace(wXNativeApiModule, wXNativeApiModule.getArg(weexValueArr, 0).toStringValue(), WXNativeApiModule.this.getCallback(weexValueArr, 1));
                    }
                });
                return null;
            case "postNotification":
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXNativeApiModule.5
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXNativeApiModule wXNativeApiModule = WXNativeApiModule.this;
                        WXNativeApiCommon.postNotification(wXNativeApiModule, wXNativeApiModule.getArg(weexValueArr, 0).toStringValueOrNull(), WXNativeApiModule.this.getArg(weexValueArr, 1).toJSONObjectOrNull());
                    }
                });
                return null;
            default:
                return null;
        }
    }
}
