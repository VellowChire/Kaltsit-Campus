package com.taobao.android.weex_framework.module.builtin;

import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONObject;
import com.p1574uc.webview.export.media.CommandID;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexModuleInterface;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex_framework.IWeexAudioResolver;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.RunnableEx;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class WXAudioModule extends WeexInnerModule {
    public static final String[] METHODS = {AtomString.ATOM_EXT_create, MUSEvent.ON_PLAY, "pause", "destroy", "setSrc", "setCurrentTime", "getCurrentTime", "getDuration", CommandID.setMuted, "isMuted", "isPaused", "isEnded", "setLoop", "setAutoPlay", "addEventListener", "removeEventListener"};
    public static final String NAME = "audio";
    private final IWeexAudioResolver weexAudioResolver = WeexAdapterFactory.getAudioResolver();

    @Override // com.taobao.android.weex.module.WeexInnerModule, com.taobao.android.weex.WeexModule
    public void onInit(String str, WeexModuleInterface weexModuleInterface) {
        super.onInit(str, weexModuleInterface);
    }

    public void create(int i, JSONObject jSONObject) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            iWeexAudioResolver.createAudio(getWeexInstance(), i, jSONObject);
        }
    }

    public void play(int i, WeexCallback weexCallback, WeexCallback weexCallback2) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            iWeexAudioResolver.play(getWeexInstance(), i, weexCallback, weexCallback2);
        }
    }

    public void pause(int i) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            iWeexAudioResolver.pause(getWeexInstance(), i);
        }
    }

    public void destroy(int i) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            iWeexAudioResolver.destroy(getWeexInstance(), i);
        }
    }

    public void setSrc(int i, String str) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            iWeexAudioResolver.setSrc(getWeexInstance(), i, str);
        }
    }

    public void setCurrentTime(int i, int i2) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            iWeexAudioResolver.setCurrentTime(getWeexInstance(), i, i2);
        }
    }

    public int getCurrentTime(int i) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            return iWeexAudioResolver.getCurrentTime(getWeexInstance(), i);
        }
        return 0;
    }

    public long getDuration(int i) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            return iWeexAudioResolver.getDuration(getWeexInstance(), i);
        }
        return 0L;
    }

    public void setMuted(int i, boolean z) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            iWeexAudioResolver.setMuted(getWeexInstance(), i, z);
        }
    }

    public boolean isMuted(int i) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            return iWeexAudioResolver.isMuted(getWeexInstance(), i);
        }
        return false;
    }

    public boolean isPaused(int i) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            return iWeexAudioResolver.isPaused(getWeexInstance(), i);
        }
        return false;
    }

    public boolean isEnded(int i) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            return iWeexAudioResolver.isEnded(getWeexInstance(), i);
        }
        return false;
    }

    public void setLoop(int i, boolean z) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            iWeexAudioResolver.setLoop(getWeexInstance(), i, z);
        }
    }

    public void setAutoPlay(int i, boolean z) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            iWeexAudioResolver.setAutoPlay(getWeexInstance(), i, z);
        }
    }

    public void addEventListener(int i, String str) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            iWeexAudioResolver.addEventListener(getWeexInstance(), i, str);
        }
    }

    public void removeEventListener(int i, String str) {
        IWeexAudioResolver iWeexAudioResolver = this.weexAudioResolver;
        if (iWeexAudioResolver != null) {
            iWeexAudioResolver.removeEventListener(getWeexInstance(), i, str);
        }
    }

    @Override // com.taobao.android.weex.module.WeexInnerModule, com.taobao.android.weex.WeexModule
    public void onMainThreadDestroy() {
        super.onMainThreadDestroy();
        this.weexAudioResolver.clean(getWeexInstance().getInstanceId());
    }

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, final WeexValue[] weexValueArr) throws Exception {
        str2.hashCode();
        switch (str2) {
            case "setCurrentTime":
                argCount(weexValueArr, 2);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXAudioModule.6
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAudioModule wXAudioModule = WXAudioModule.this;
                        wXAudioModule.setCurrentTime(wXAudioModule.getArg(weexValueArr, 0).toIntValue(), WXAudioModule.this.getArg(weexValueArr, 1).toIntValue());
                    }
                });
                return null;
            case "create":
                argCount(weexValueArr, 2);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXAudioModule.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAudioModule.this.create(weexValueArr[0].toIntValue(), weexValueArr[1].toJSONObjectOrNull());
                    }
                });
                return null;
            case "setSrc":
                argCount(weexValueArr, 2);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXAudioModule.5
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAudioModule wXAudioModule = WXAudioModule.this;
                        wXAudioModule.setSrc(wXAudioModule.getArg(weexValueArr, 0).toIntValue(), WXAudioModule.this.getArg(weexValueArr, 1).toStringValueOrNull());
                    }
                });
                return null;
            case "setAutoPlay":
                argCount(weexValueArr, 2);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXAudioModule.9
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAudioModule wXAudioModule = WXAudioModule.this;
                        wXAudioModule.setAutoPlay(wXAudioModule.getArg(weexValueArr, 0).toIntValue(), WXAudioModule.this.getArg(weexValueArr, 1).toBoolValue());
                    }
                });
                return null;
            case "addEventListener":
                argCount(weexValueArr, 2);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXAudioModule.10
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAudioModule wXAudioModule = WXAudioModule.this;
                        wXAudioModule.addEventListener(wXAudioModule.getArg(weexValueArr, 0).toIntValue(), WXAudioModule.this.getArg(weexValueArr, 1).toStringValueOrNull());
                    }
                });
                return null;
            case "removeEventListener":
                argCount(weexValueArr, 2);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXAudioModule.11
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAudioModule wXAudioModule = WXAudioModule.this;
                        wXAudioModule.removeEventListener(wXAudioModule.getArg(weexValueArr, 0).toIntValue(), WXAudioModule.this.getArg(weexValueArr, 1).toStringValueOrNull());
                    }
                });
                return null;
            case "isPaused":
                argCount(weexValueArr, 1);
                return WeexValueImpl.ofBool(isPaused(getArg(weexValueArr, 0).toIntValue()));
            case "getCurrentTime":
                argCount(weexValueArr, 1);
                return WeexValueImpl.ofInt(getCurrentTime(getArg(weexValueArr, 0).toIntValue()));
            case "play":
                argCount(weexValueArr, 3);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXAudioModule.2
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAudioModule wXAudioModule = WXAudioModule.this;
                        wXAudioModule.play(wXAudioModule.getArg(weexValueArr, 0).toIntValue(), WXAudioModule.this.getCallback(weexValueArr, 1), WXAudioModule.this.getCallback(weexValueArr, 2));
                    }
                });
                return null;
            case "getDuration":
                argCount(weexValueArr, 1);
                return WeexValueImpl.ofLong(getArg(weexValueArr, 0).toIntValue());
            case "pause":
                argCount(weexValueArr, 1);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXAudioModule.3
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAudioModule wXAudioModule = WXAudioModule.this;
                        wXAudioModule.pause(wXAudioModule.getArg(weexValueArr, 0).toIntValue());
                    }
                });
                return null;
            case "setMuted":
                argCount(weexValueArr, 2);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXAudioModule.7
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAudioModule wXAudioModule = WXAudioModule.this;
                        wXAudioModule.setMuted(wXAudioModule.getArg(weexValueArr, 0).toIntValue(), WXAudioModule.this.getArg(weexValueArr, 1).toBoolValue());
                    }
                });
                return null;
            case "destroy":
                argCount(weexValueArr, 1);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXAudioModule.4
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAudioModule wXAudioModule = WXAudioModule.this;
                        wXAudioModule.destroy(wXAudioModule.getArg(weexValueArr, 0).toIntValue());
                    }
                });
                return null;
            case "setLoop":
                argCount(weexValueArr, 2);
                executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.module.builtin.WXAudioModule.8
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WXAudioModule wXAudioModule = WXAudioModule.this;
                        wXAudioModule.setLoop(wXAudioModule.getArg(weexValueArr, 0).toIntValue(), WXAudioModule.this.getArg(weexValueArr, 1).toBoolValue());
                    }
                });
                return null;
            case "isEnded":
                argCount(weexValueArr, 1);
                return WeexValueImpl.ofBool(isEnded(getArg(weexValueArr, 0).toIntValue()));
            case "isMuted":
                argCount(weexValueArr, 1);
                return WeexValueImpl.ofBool(isMuted(getArg(weexValueArr, 0).toIntValue()));
            default:
                return null;
        }
    }
}
