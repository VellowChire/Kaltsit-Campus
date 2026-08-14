package com.tmall.campus.asr.nui;

import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.fastjson.JSON;
import com.alibaba.idst.nui.AsrResult;
import com.alibaba.idst.nui.Constants;
import com.alibaba.idst.nui.INativeFileTransCallback;
import com.alibaba.idst.nui.NativeNui;
import com.anythink.core.common.p157m.C4902f;
import com.taobao.android.dinamicx.eventchain.DXAtomicFTData;
import com.tmall.campus.asr.token.TokenRefresher;
import com.tmall.campus.asr.utils.ASRLogger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.ToastUtils;
import com.unionpay.tsmservice.mini.data.Constant;
import java.io.File;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NUISDKManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b1\u0010\nJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0013\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\nJ\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R0\u0010&\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040$j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00063"}, m86443d2 = {"Lcom/tmall/campus/asr/nui/NUISDKManager;", "Lcom/alibaba/idst/nui/INativeFileTransCallback;", "", "filePath", "Lcom/tmall/campus/asr/nui/ASRResultCallback;", "callback", "", "startTranscriber", "(Ljava/lang/String;Lcom/tmall/campus/asr/nui/ASRResultCallback;)V", "release", "()V", "Lcom/alibaba/idst/nui/Constants$NuiEvent;", "event", "", Constant.KEY_RESULT_CODE, DXAtomicFTData.FT_ACTION_FINISH, "Lcom/alibaba/idst/nui/AsrResult;", "asrResult", "taskId", "onFileTransEventCallback", "(Lcom/alibaba/idst/nui/Constants$NuiEvent;IILcom/alibaba/idst/nui/AsrResult;Ljava/lang/String;)V", "message", "debugToast", "(Ljava/lang/String;)V", "initialize", "token", "genInitParams", "(Ljava/lang/String;)Ljava/lang/String;", "genConfigParams", "()Ljava/lang/String;", "Lcom/alibaba/idst/nui/NativeNui;", "nuiInstance$delegate", "Lkotlin/Lazy;", "getNuiInstance", "()Lcom/alibaba/idst/nui/NativeNui;", "nuiInstance", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "taskCallbackMap", "Ljava/util/HashMap;", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "", "isInit", "Z", "<init>", "Companion", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nNUISDKManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NUISDKManager.kt\ncom/tmall/campus/asr/nui/NUISDKManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n1855#2,2:133\n*S KotlinDebug\n*F\n+ 1 NUISDKManager.kt\ncom/tmall/campus/asr/nui/NUISDKManager\n*L\n114#1:133,2\n*E\n"})
public final class NUISDKManager implements INativeFileTransCallback {
    public Handler handler;
    public volatile boolean isInit;

    /* JADX INFO: renamed from: nuiInstance$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy nuiInstance = LazyKt__LazyJVMKt.lazy(new Function0<NativeNui>() { // from class: com.tmall.campus.asr.nui.NUISDKManager$nuiInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final NativeNui invoke() {
            return new NativeNui();
        }
    });

    @NotNull
    public final HashMap<String, ASRResultCallback> taskCallbackMap = new HashMap<>();

    @NotNull
    public final HandlerThread handlerThread = new HandlerThread("asr");

    public NUISDKManager() {
        initialize();
    }

    public final NativeNui getNuiInstance() {
        return (NativeNui) this.nuiInstance.getValue();
    }

    public final void debugToast(String message) {
        if (AppInfo.INSTANCE.isDebug()) {
            ToastUtils.showToast$default(message, 0, 2, null);
        }
    }

    public final void initialize() {
        ASRLogger aSRLogger = ASRLogger.INSTANCE;
        aSRLogger.m78648d("nui sdk initialize start");
        if (this.isInit) {
            aSRLogger.m78648d("nui sdk already initialized");
            return;
        }
        String currToken = TokenRefresher.INSTANCE.getCurrToken();
        if (currToken == null) {
            debugToast("NUI SDK 初始化失败: token为空");
            aSRLogger.m78649e("nui sdk initialize failed, token is null");
            return;
        }
        int iInitialize = getNuiInstance().initialize((INativeFileTransCallback) this, genInitParams(currToken), Constants.LogLevel.LOG_LEVEL_VERBOSE, true);
        if (iInitialize != 0) {
            aSRLogger.m78649e("nui sdk initialize failed, ret=" + iInitialize);
            debugToast("NUI SDK 初始化失败: " + iInitialize);
            return;
        }
        aSRLogger.m78648d("nui sdk initialize success");
        this.handlerThread.start();
        this.handler = new Handler(this.handlerThread.getLooper());
        this.isInit = true;
        getNuiInstance().setParams(genConfigParams());
    }

    public final String genInitParams(String token) {
        try {
            HashMap map = new HashMap();
            map.put("app_key", "kvYJneYNCHvKClkU");
            map.put("token", token);
            map.put("url", "https://nls-gateway.cn-shanghai.aliyuncs.com/stream/v1/FlashRecognizer");
            StringBuilder sb = new StringBuilder();
            File externalCacheDir = AppInfo.getAppContext().getExternalCacheDir();
            sb.append(externalCacheDir != null ? externalCacheDir.getAbsolutePath() : null);
            sb.append("/debug");
            map.put("debug_path", sb.toString());
            map.put("log_track_level", String.valueOf(Constants.LogLevel.toInt(Constants.LogLevel.LOG_LEVEL_NONE)));
            map.put("service_mode", "1");
            map.put("device_id", AppInfo.INSTANCE.getUtdid());
            String jSONString = JSON.toJSONString(map);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            return jSONString;
        } catch (Exception unused) {
            return "";
        }
    }

    public final String genConfigParams() {
        HashMap map = new HashMap();
        map.put("nls_config", new HashMap());
        String jSONString = JSON.toJSONString(map);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        return jSONString;
    }

    public final void startTranscriber(@NotNull final String filePath, @NotNull final ASRResultCallback callback) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.isInit) {
            initialize();
            ASRLogger.INSTANCE.m78649e("nui sdk not initialized");
            return;
        }
        ASRLogger.INSTANCE.m78648d("file transcriber start, path=" + filePath);
        Handler handler = this.handler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            handler = null;
        }
        handler.post(new Runnable() { // from class: com.tmall.campus.asr.nui.NUISDKManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                NUISDKManager.startTranscriber$lambda$1(filePath, this, callback);
            }
        });
    }

    public static final void startTranscriber$lambda$1(String filePath, NUISDKManager this$0, ASRResultCallback callback) {
        Intrinsics.checkNotNullParameter(filePath, "$filePath");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        HashMap map = new HashMap();
        map.put("file_path", filePath);
        HashMap map2 = new HashMap();
        String fileExtensionFromPath = FileUtils.INSTANCE.getFileExtensionFromPath(filePath);
        if (fileExtensionFromPath == null) {
            fileExtensionFromPath = "wav";
        }
        map2.put("format", fileExtensionFromPath);
        map2.put(C4902f.f15119V, 16000);
        map.put("nls_config", map2);
        byte[] bArr = new byte[32];
        int iStartFileTranscriber = this$0.getNuiInstance().startFileTranscriber(JSON.toJSONString(map), bArr);
        this$0.taskCallbackMap.put(new String(bArr, Charsets.UTF_8), callback);
        ASRLogger.INSTANCE.m78648d("file transcriber ret=" + iStartFileTranscriber);
    }

    public final void release() {
        getNuiInstance().release();
    }

    @Override // com.alibaba.idst.nui.INativeFileTransCallback
    public void onFileTransEventCallback(@Nullable Constants.NuiEvent event, int resultCode, int finish, @Nullable AsrResult asrResult, @Nullable String taskId) {
        ASRLogger aSRLogger = ASRLogger.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("event=");
        sb.append(event);
        sb.append(" resultCode=");
        sb.append(resultCode);
        sb.append(" finish=");
        sb.append(finish);
        sb.append(" asrResult=");
        sb.append(asrResult != null ? asrResult.asrResult : null);
        sb.append(" task_id=");
        sb.append(taskId);
        aSRLogger.m78648d(sb.toString());
        if (event == Constants.NuiEvent.EVENT_FILE_TRANS_RESULT) {
            if (asrResult != null) {
                CampusASRResult campusASRResultCreateSuccess = CampusASRResult.INSTANCE.createSuccess(asrResult);
                ASRResultCallback aSRResultCallback = this.taskCallbackMap.get(taskId);
                if (aSRResultCallback != null) {
                    aSRResultCallback.onResult(campusASRResultCreateSuccess);
                    return;
                }
                return;
            }
            return;
        }
        if (event == Constants.NuiEvent.EVENT_ASR_ERROR) {
            CampusASRResult campusASRResultCreateFail = CampusASRResult.INSTANCE.createFail();
            ASRResultCallback aSRResultCallback2 = this.taskCallbackMap.get(taskId);
            if (aSRResultCallback2 != null) {
                aSRResultCallback2.onResult(campusASRResultCreateFail);
            }
        }
    }
}
