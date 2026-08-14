package com.taobao.android.weex.bridge;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Bitmap;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.config.IWeexRequireModuleAdapter;
import com.taobao.android.weex.ext.WeexApmExtendImpl;
import com.taobao.android.weex.ext.WeexInstanceUnicornExt;
import com.taobao.android.weex.ext.WeexUnicornExtendImpl;
import com.taobao.android.weex.instance.WeexMUSInstance;
import com.taobao.android.weex.util.WeexInstanceChecker;
import com.taobao.android.weex.util.WeexMonitorEnum;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.performance.WMInstanceApm;
import com.taobao.android.weex_framework.util.CalledByNative;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSThreadUtil;
import com.taobao.android.weex_framework.util.RunnableEx;
import com.taobao.android.weex_framework.util.WeexTracing;
import com.taobao.android.weex_framework.util.WeexWatchUtil;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@CalledByNative
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexPlatformInstanceBridge implements Serializable {
    private static final String TAG = "InstanceBridge";

    public static void MakeActivityPause(WeexInstanceImpl weexInstanceImpl) {
    }

    public static void MakeActivityResume(WeexInstanceImpl weexInstanceImpl) {
    }

    public static void MakeActivityStart(WeexInstanceImpl weexInstanceImpl) {
    }

    public static void MakeActivityStop(WeexInstanceImpl weexInstanceImpl) {
    }

    public static WeexValue MakeSnapshot(WeexInstanceImpl weexInstanceImpl) {
        return null;
    }

    public static void SetViewFrame(WeexInstanceImpl weexInstanceImpl, int i, int i2, int i3, int i4) {
    }

    private static native void nativeCreateAppContext(long j, WeexValue weexValue);

    private static native long nativeCreateInstance(int i, String str, String str2, int i2, int i3, WeexValue weexValue);

    private static native long nativeCreateInstanceChild(int i, String str, String str2, int i2, long j, WeexValue weexValue);

    private static native long nativeCreateInstanceChildWithRenderInstance(int i, String str, String str2, int i2, long j, WeexValue weexValue, long j2, int i3);

    private static native long nativeCreateInstanceEmbed(int i, String str, String str2, long j, int i2, WeexValue weexValue);

    private static native void nativeDestroy(long j);

    private static native void nativeDispatchEvent(long j, int i, String str, WeexValue weexValue);

    private static native void nativeDumpRenderTree(long j);

    private static native void nativeExecute(long j, WeexValue weexValue, String str);

    private static native void nativeFinalizeCInstance(long j);

    private static native void nativeFireEvent(long j, int i, String str, WeexValue weexValue);

    private static native void nativeGetEngineInfoAsync(long j, int i, int i2);

    private static native WeexValue nativeGetRenderEngineOptions(long j);

    private static native void nativeGetSnapshot(long j, String str, int i, boolean z);

    private static native void nativeInitAfterCreate(long j, WeexInstance weexInstance);

    private static native void nativeInitWithData(long j, WeexValue weexValue, String str);

    private static native void nativeInitWithEmpty(long j);

    private static native void nativeInitWithURL(long j, String str);

    private static native void nativeInvokeCallback(long j, int i, WeexValue[] weexValueArr, boolean z);

    private static native boolean nativeIsSettingEnable(long j, String str, boolean z);

    private static native void nativeLegacyCallNativeUINode(long j, int i, String str, WeexValue[] weexValueArr);

    private static native void nativeLegacyDispatchWindVaneEvent(long j, String str, WeexValue weexValue);

    private static native void nativeLegacyFireGlobalEvent(long j, String str, WeexValue[] weexValueArr);

    private static native void nativeMusDirtyNodeAndReLayout(long j, int i, boolean z);

    private static native void nativeOnRootViewFirstAdded(long j);

    private static native void nativePageHide(long j);

    private static native void nativePageShow(long j);

    private static native void nativeRegisterCSSRuleInJSThread(long j, String str, WeexValue weexValue);

    private static native void nativeRegisterSourceMapURL(long j, String str, String str2);

    private static native void nativeRemoveCallback(long j, int i);

    private static native void nativeRender(long j, WeexValue weexValue);

    private static native void nativeReportTaskLog(long j, int i, String str);

    private static native void nativeScriptOnlyDispatchEvent(long j, String str, WeexValue weexValue);

    private static native void nativeScriptOnlyExecute(long j, WeexValue[] weexValueArr);

    private static native void nativeScriptOnlyRegister(long j, String str, String str2);

    private static native void nativeSendInstanceMessage(long j, String str, String str2, WeexValue weexValue);

    private static native void nativeSetInstanceData(long j, WeexValue weexValue);

    private static native void nativeUpdateApmStage(long j, int i, double d);

    private static native void nativeUpdateBaseFontSize(long j, float f);

    private static native void nativeUpdateBundleUrl(long j, String str);

    private static native void nativeUpdateContainerSize(long j, float f, float f2);

    private static native void nativeUpdateEnvironments(long j, int i, WeexValue weexValue, int i2);

    private static native void nativeUpdateInstanceData(long j, String str, String str2, WeexValue weexValue);

    private static native void nativeUpdateInstanceEnv(long j, String str);

    private static native void nativeUpdateRTL(long j, boolean z);

    private static native void nativeUpdateRenderEnvironments(long j, double d, double d2, double d3, double d4, double d5, double d6, double d7);

    private static native void nativeUpdateScreenSize(long j, float f, float f2, float f3);

    private static native void nativeViewAppear(long j);

    private static native void nativeViewDisappear(long j);

    public static void preloadClass() {
    }

    public static void EnterMacroScope(WeexInstanceImpl weexInstanceImpl) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else if (weexInstanceImpl instanceof WeexMUSInstance) {
                ((WeexMUSInstance) weexInstanceImpl).enterMacroScope();
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void ExitMacroScope(WeexInstanceImpl weexInstanceImpl) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else if (weexInstanceImpl instanceof WeexMUSInstance) {
                ((WeexMUSInstance) weexInstanceImpl).exitMacroScope();
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void OnRenderSuccessJSThread(WeexInstanceImpl weexInstanceImpl, boolean z) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else if (weexInstanceImpl instanceof WeexMUSInstance) {
                ((WeexMUSInstance) weexInstanceImpl).onRenderSuccessJSThread(z);
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void MonitorCommitMusTime(WeexInstanceImpl weexInstanceImpl, int i, int i2, double d) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else if (weexInstanceImpl instanceof WeexMUSInstance) {
                ((WeexMUSInstance) weexInstanceImpl).monitorCommitTime(i, WeexMonitorEnum.TIMES[i2], (long) d);
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void MonitorUpdateMusDim(WeexInstanceImpl weexInstanceImpl, int i, String str) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else if (weexInstanceImpl instanceof WeexMUSInstance) {
                ((WeexMUSInstance) weexInstanceImpl).monitorUpdateDim(WeexMonitorEnum.DIMS[i], str);
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void OnInitSucceed(WeexInstanceImpl weexInstanceImpl, boolean z) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else {
                weexInstanceImpl.initSucceed(z);
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void OnInitFailed(WeexInstanceImpl weexInstanceImpl, boolean z, int i, String str) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else {
                weexInstanceImpl.initFailed(z, i, str);
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void OnRenderSucceed(WeexInstanceImpl weexInstanceImpl, boolean z) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else {
                weexInstanceImpl.renderSucceed(z);
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void OnRenderFailed(WeexInstanceImpl weexInstanceImpl, boolean z, int i, String str) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else {
                weexInstanceImpl.renderFailed(z, i, str);
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void OnExecuteSucceed(WeexInstanceImpl weexInstanceImpl) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else {
                weexInstanceImpl.executeSucceed();
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void OnExecuteFailed(WeexInstanceImpl weexInstanceImpl, int i, String str) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else {
                weexInstanceImpl.executeFailed(i, str);
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void OnScriptException(WeexInstanceImpl weexInstanceImpl, int i, String str) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else {
                weexInstanceImpl.scriptException(i, str);
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void OnEngineException(WeexInstanceImpl weexInstanceImpl, int i, String str) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else {
                weexInstanceImpl.engineException(i, str);
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static WeexValue RequireModule(WeexInstanceImpl weexInstanceImpl, String str) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "renderSuccess instance is null");
                return WeexValueImpl.ofUndefined();
            }
            IWeexRequireModuleAdapter requireModuleAdapter = weexInstanceImpl.getInstanceConfig().getRequireModuleAdapter();
            if (requireModuleAdapter != null && !requireModuleAdapter.canRequireModule(str)) {
                return WeexValueImpl.ofUndefined();
            }
            if (WeexWatchUtil.isOpenWeexPlayback()) {
                return WeexWatchUtil.requireModule(str);
            }
            WeexValue weexValueRequireModule = weexInstanceImpl.requireModule(str);
            WeexWatchUtil.recordInput(weexInstanceImpl.getInstanceId(), "requireModule", str, weexValueRequireModule);
            return weexValueRequireModule;
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return WeexValueImpl.ofUndefined();
        }
    }

    public static WeexValue CallModule(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "callModule instance is null");
                return null;
            }
            if (WeexWatchUtil.isInterceptModuleMethod(str)) {
                return WeexWatchUtil.CallModule(str, str2, weexValueArr);
            }
            WeexTracing.releaseTraceBegin("WXCallModule", str, str2);
            try {
                WeexValue weexValueCallModule = weexInstanceImpl.callModule(str, str2, weexValueArr);
                WeexWatchUtil.recordInput(weexInstanceImpl.getInstanceId(), IMUSWeexWatchAdapter.RECORD_CALLMODULEMETHOD, str, str2, weexValueArr, weexValueCallModule);
                return weexValueCallModule;
            } finally {
                WeexTracing.releaseTraceEnd();
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return null;
        }
    }

    public static WeexValue CallMega(WeexInstanceImpl weexInstanceImpl, boolean z, String str, String str2, WeexValue[] weexValueArr) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "callModule instance is null");
                return null;
            }
            WeexTracing.releaseTraceBegin("WXCallMega", str, str2);
            try {
                return weexInstanceImpl.callMega(z, str, str2, weexValueArr);
            } finally {
                WeexTracing.releaseTraceEnd();
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return null;
        }
    }

    public static void MakeToast(final WeexInstanceImpl weexInstanceImpl, final String str) {
        try {
            if (MUSEnvironment.isDebuggable()) {
                MUSThreadUtil.runInMainThread(new RunnableEx() { // from class: com.taobao.android.weex.bridge.WeexPlatformInstanceBridge.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        Toast.makeText(weexInstanceImpl.getContext(), str, 0).show();
                    }
                });
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void CallSnapshot(WeexInstanceImpl weexInstanceImpl, ByteBuffer byteBuffer, int i, int i2, int i3, double d, double d2, double d3, double d4) {
        Bitmap bitmap;
        if (weexInstanceImpl == null) {
            return;
        }
        WeexInstanceUnicornExt weexInstanceUnicornExt = (WeexInstanceUnicornExt) weexInstanceImpl.getExtend(WeexInstanceUnicornExt.class);
        if (weexInstanceUnicornExt instanceof WeexUnicornExtendImpl) {
            if (byteBuffer != null) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.RGB_565);
                bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
                bitmap = bitmapCreateBitmap;
            } else {
                bitmap = null;
            }
            ((WeexUnicornExtendImpl) weexInstanceUnicornExt).callSnapshot(bitmap, i, i2, i3, d, d2, d3, d4);
        }
    }

    public static void MakeAlert(final WeexInstanceImpl weexInstanceImpl, final String str) {
        try {
            if (MUSEnvironment.isDebuggable()) {
                MUSThreadUtil.runInMainThread(new RunnableEx() { // from class: com.taobao.android.weex.bridge.WeexPlatformInstanceBridge.2
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        try {
                            try {
                                AlertDialog.Builder builder = new AlertDialog.Builder(weexInstanceImpl.getContext());
                                builder.setTitle("WeexDebug(id: " + weexInstanceImpl.getInstanceId() + ")");
                                builder.setMessage(str);
                                builder.show();
                            } catch (Exception unused) {
                                MUSLog.m78525e(ApiConstants.ResultActionType.ALERT, "WeexDebug(id: " + weexInstanceImpl.getInstanceId() + "): " + str);
                                Toast.makeText(weexInstanceImpl.getContext(), "Weex出现报错, 请查看Log", 0).show();
                            }
                        } catch (Exception unused2) {
                            Activity activityAnyActivityWithWindow = WeexInstanceChecker.getInstance().anyActivityWithWindow();
                            if (activityAnyActivityWithWindow != null) {
                                AlertDialog.Builder builder2 = new AlertDialog.Builder(activityAnyActivityWithWindow);
                                builder2.setTitle("WeexDebug(id: " + weexInstanceImpl.getInstanceId() + ")");
                                builder2.setMessage(str);
                                builder2.show();
                                return;
                            }
                            MUSLog.m78525e(ApiConstants.ResultActionType.ALERT, "WeexDebug(id: " + weexInstanceImpl.getInstanceId() + "): " + str);
                            Toast.makeText(weexInstanceImpl.getContext(), "Weex出现报错, 请查看Log", 0).show();
                        }
                    }
                });
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void DebugShowInstanceTag(final WeexInstanceImpl weexInstanceImpl, final String str) {
        try {
            MUSThreadUtil.runInMainThread(new RunnableEx() { // from class: com.taobao.android.weex.bridge.WeexPlatformInstanceBridge.3
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    weexInstanceImpl.debugShowInstanceTag(str);
                }
            });
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static WeexValue GetEnvironment(WeexInstanceImpl weexInstanceImpl, boolean z, String str) {
        try {
            if (z) {
                Object obj = MUSEnvironment.getWXConfig().get(str);
                if (obj == null) {
                    return WeexValueImpl.ofUndefined();
                }
                return WeexValueImpl.convert(obj);
            }
            WeexValue instanceEnv = weexInstanceImpl.getInstanceEnv(str);
            return instanceEnv == null ? WeexValueImpl.ofUndefined() : instanceEnv;
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return WeexValueImpl.ofUndefined();
        }
    }

    public static WeexValue GetWeexEnvironmentKeys(WeexInstanceImpl weexInstanceImpl) {
        try {
            Set<String> setKeySet = MUSEnvironment.getWXConfig().keySet();
            JSONArray jSONArray = new JSONArray();
            jSONArray.addAll(setKeySet);
            return WeexValueImpl.ofJSONArray(jSONArray);
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return WeexValueImpl.ofUndefined();
        }
    }

    public static void OnDestroyStart(WeexInstanceImpl weexInstanceImpl) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else {
                weexInstanceImpl.onDestroyStart();
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void OnJSDestroyPostDone(WeexInstanceImpl weexInstanceImpl) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else {
                weexInstanceImpl.onJSDestroyPostDone();
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void OnDestroy(WeexInstanceImpl weexInstanceImpl) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else {
                weexInstanceImpl.onDestroy();
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void ApmAddStage(WeexInstanceImpl weexInstanceImpl, int i, long j) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
                return;
            }
            WeexApmExtendImpl weexApmExtendImpl = (WeexApmExtendImpl) weexInstanceImpl.getExtend(WeexApmExtendImpl.class);
            if (weexApmExtendImpl == null) {
                return;
            }
            weexApmExtendImpl.getApm().addStageNew(WMInstanceApm.stageEnumToString(i), j);
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void ApmAddStageByKey(WeexInstanceImpl weexInstanceImpl, String str, long j) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
                return;
            }
            WeexApmExtendImpl weexApmExtendImpl = (WeexApmExtendImpl) weexInstanceImpl.getExtend(WeexApmExtendImpl.class);
            if (weexApmExtendImpl == null) {
                return;
            }
            weexApmExtendImpl.getApm().addStageNew(str, j);
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void ApmAddProperty(WeexInstanceImpl weexInstanceImpl, int i, String str) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
                return;
            }
            WeexApmExtendImpl weexApmExtendImpl = (WeexApmExtendImpl) weexInstanceImpl.getExtend(WeexApmExtendImpl.class);
            if (weexApmExtendImpl == null) {
                return;
            }
            weexApmExtendImpl.getApm().addProperty(WMInstanceApm.propEnumToString(i), str);
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void ApmFinish(WeexInstanceImpl weexInstanceImpl) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
                return;
            }
            WeexApmExtendImpl weexApmExtendImpl = (WeexApmExtendImpl) weexInstanceImpl.getExtend(WeexApmExtendImpl.class);
            if (weexApmExtendImpl == null) {
                return;
            }
            weexApmExtendImpl.getApm().onEnd();
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void RUMFinish(WeexInstanceImpl weexInstanceImpl) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
                return;
            }
            WeexApmExtendImpl weexApmExtendImpl = (WeexApmExtendImpl) weexInstanceImpl.getExtend(WeexApmExtendImpl.class);
            if (weexApmExtendImpl == null) {
                return;
            }
            weexApmExtendImpl.getApm().onRumEnd();
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static void UpdateInstanceInfo(WeexInstanceImpl weexInstanceImpl, String str, WeexValue weexValue) {
        try {
            if (weexInstanceImpl == null) {
                MUSLog.m78525e(TAG, "instance is null");
            } else {
                weexInstanceImpl.updateInstanceInfo(str, (WeexValueImpl) weexValue);
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    @CalledByNative
    public static void ReportUnicornScreenInfo(WeexInstanceImpl weexInstanceImpl, WeexValue weexValue) {
        weexInstanceImpl.reportUnicornScreenInfo(weexValue.toJSONObjectOrNullSafe());
    }

    public static long createInstance(WeexInstance weexInstance, String str, String str2, int i, int i2, WeexValue weexValue) {
        try {
            return nativeCreateInstance(weexInstance.getInstanceId(), str, str2, i, i2, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
            return 0L;
        }
    }

    public static long createInstanceEmbed(WeexInstance weexInstance, String str, String str2, long j, int i, WeexValue weexValue) {
        try {
            return nativeCreateInstanceEmbed(weexInstance.getInstanceId(), str, str2, j, i, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
            return 0L;
        }
    }

    public static long createInstanceChild(WeexInstance weexInstance, String str, String str2, int i, long j, WeexValue weexValue) {
        try {
            return nativeCreateInstanceChild(weexInstance.getInstanceId(), str, str2, i, j, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
            return 0L;
        }
    }

    public static long createInstanceChild(WeexInstance weexInstance, String str, String str2, int i, long j, WeexValue weexValue, long j2, int i2) {
        try {
            return nativeCreateInstanceChildWithRenderInstance(weexInstance.getInstanceId(), str, str2, i, j, weexValue, j2, i2);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
            return 0L;
        }
    }

    public static void initAfterCreate(long j, WeexInstance weexInstance) {
        try {
            nativeInitAfterCreate(j, weexInstance);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void initWithEmpty(long j) {
        try {
            nativeInitWithEmpty(j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void initWithURL(long j, String str) {
        try {
            nativeInitWithURL(j, str);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void initWithData(long j, byte[] bArr, String str) {
        try {
            nativeInitWithData(j, WeexValueImpl.ofArrayBuffer(bArr), str);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void render(long j, WeexValue weexValue) {
        try {
            nativeRender(j, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void execute(long j, byte[] bArr, String str) {
        try {
            nativeExecute(j, WeexValueImpl.ofArrayBuffer(bArr), str);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void dispatchEvent(long j, int i, String str, WeexValue weexValue) {
        try {
            nativeDispatchEvent(j, i, str, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void fireEvent(long j, int i, String str, WeexValue weexValue) {
        try {
            nativeFireEvent(j, i, str, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void invokeCallback(long j, int i, WeexValue[] weexValueArr, boolean z) {
        try {
            nativeInvokeCallback(j, i, weexValueArr, z);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void removeCallback(long j, int i) {
        try {
            nativeRemoveCallback(j, i);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void updateRenderEnvironments(long j, double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        try {
            nativeUpdateRenderEnvironments(j, d, d2, d3, d4, d5, d6, d7);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void updateEnvironments(long j, int i, WeexValue weexValue, int i2) {
        try {
            nativeUpdateEnvironments(j, i, weexValue, i2);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void scriptOnlyRegister(long j, String str, String str2) {
        try {
            nativeScriptOnlyRegister(j, str, str2);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void scriptOnlyExecute(long j, WeexValue[] weexValueArr) {
        try {
            nativeScriptOnlyExecute(j, weexValueArr);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void registerSourceMapURL(long j, @NonNull String str, @NonNull String str2) {
        try {
            nativeRegisterSourceMapURL(j, str, str2);
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public static void createAppContext(long j, WeexValue weexValue) {
        try {
            nativeCreateAppContext(j, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void updateContainerSize(long j, float f, float f2) {
        try {
            nativeUpdateContainerSize(j, f, f2);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void updateScreenSize(long j, float f, float f2, float f3) {
        try {
            nativeUpdateScreenSize(j, f, f2, f3);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void updateRTL(long j, boolean z) {
        try {
            nativeUpdateRTL(j, z);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void updateBaseFontSize(long j, float f) {
        try {
            nativeUpdateBaseFontSize(j, f);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void updateApmStage(long j, int i, double d) {
        try {
            nativeUpdateApmStage(j, i, d);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static boolean isSettingEnable(long j, String str, boolean z) {
        try {
            return nativeIsSettingEnable(j, str, z);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
            return z;
        }
    }

    public static void getEngineInfoAsync(long j, int i, int i2) {
        try {
            nativeGetEngineInfoAsync(j, i, i2);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    @CalledByNative
    public static void getEngineInfoAsyncCallback(int i, WeexValue weexValue) {
        try {
            WeexInstanceImpl.getEngineInfoAsyncCallback(i, weexValue);
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    @NonNull
    public static ArrayList<String> getRenderEngineOptions(long j) {
        try {
            WeexValue weexValueNativeGetRenderEngineOptions = nativeGetRenderEngineOptions(j);
            if (weexValueNativeGetRenderEngineOptions != null && weexValueNativeGetRenderEngineOptions.isArray()) {
                ArrayList<String> arrayList = new ArrayList<>();
                JSONArray array = weexValueNativeGetRenderEngineOptions.getArray();
                for (int i = 0; i < array.size(); i++) {
                    arrayList.add(array.getString(i));
                }
                return arrayList;
            }
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
        return new ArrayList<>();
    }

    public static void reportTaskLog(long j, int i, String str) {
        try {
            nativeReportTaskLog(j, i, str);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void destroy(long j) {
        try {
            nativeDestroy(j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void finalizeCInstance(long j) {
        try {
            nativeFinalizeCInstance(j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void sendInstanceMessage(long j, String str, String str2, WeexValue weexValue) {
        try {
            nativeSendInstanceMessage(j, str, str2, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void viewAppear(long j) {
        try {
            nativeViewAppear(j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void viewDisappear(long j) {
        try {
            nativeViewDisappear(j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void pageShow(long j) {
        try {
            nativePageShow(j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void pageHide(long j) {
        try {
            nativePageHide(j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void updateBundleUrl(long j, String str) {
        try {
            nativeUpdateBundleUrl(j, str);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void updateInstanceEnv(long j, String str) {
        try {
            nativeUpdateInstanceEnv(j, str);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void registerCSSRuleInJSThread(long j, String str, WeexValue weexValue) {
        try {
            nativeRegisterCSSRuleInJSThread(j, str, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void musDirtyNodeAndReLayout(long j, int i, boolean z) {
        try {
            nativeMusDirtyNodeAndReLayout(j, i, z);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void legacyFireGlobalEvent(long j, String str, WeexValue[] weexValueArr) {
        try {
            nativeLegacyFireGlobalEvent(j, str, weexValueArr);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void legacyCallNativeUINode(long j, int i, String str, WeexValue[] weexValueArr) {
        try {
            nativeLegacyCallNativeUINode(j, i, str, weexValueArr);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void scriptOnlyDispatchEvent(long j, String str, WeexValue weexValue) {
        try {
            nativeScriptOnlyDispatchEvent(j, str, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void dumpRenderTree(long j) {
        try {
            nativeDumpRenderTree(j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78527e("dumpEngine error", e);
        }
    }

    public static void setInstanceData(long j, WeexValue weexValue) {
        try {
            nativeSetInstanceData(j, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void updateInstanceData(long j, String str, String str2, WeexValue weexValue) {
        try {
            nativeUpdateInstanceData(j, str, str2, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void legacyDispatchWindVaneEvent(long j, String str, WeexValue weexValue) {
        try {
            nativeLegacyDispatchWindVaneEvent(j, str, weexValue);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void onRootViewFirstAdded(long j) {
        try {
            nativeOnRootViewFirstAdded(j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void getSnapshot(long j, String str, int i, boolean z) {
        try {
            nativeGetSnapshot(j, str, i, z);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }
}
