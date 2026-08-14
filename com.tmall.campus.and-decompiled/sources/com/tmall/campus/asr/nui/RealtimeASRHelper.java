package com.tmall.campus.asr.nui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.idst.nui.AsrResult;
import com.alibaba.idst.nui.Constants;
import com.alibaba.idst.nui.INativeNuiCallback;
import com.alibaba.idst.nui.KwsResult;
import com.alibaba.idst.nui.NativeNui;
import com.anythink.core.common.p157m.C4902f;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.asr.nui.RealtimeASRHelper;
import com.tmall.campus.asr.utils.ASRLogger;
import com.tmall.campus.utils.AppInfo;
import java.io.File;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RealtimeASRHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010*\u0001\u0013\u0018\u0000 (2\u00020\u0001:\u0003()*B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\bH\u0003J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0018\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001bH\u0002J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\bH\u0002J\u000e\u0010\"\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010#\u001a\u00020\u0018J\b\u0010$\u001a\u00020\u0018H\u0002J\u0010\u0010%\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010&\u001a\u00020\nJ\u0006\u0010'\u001a\u00020\u0018R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, m86443d2 = {"Lcom/tmall/campus/asr/nui/RealtimeASRHelper;", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "audioRecord", "Landroid/media/AudioRecord;", WeexContainerFragment.KEY_CONFIG, "Lcom/tmall/campus/asr/nui/RealtimeASRHelper$Config;", "dialogRunning", "", "handler", "Landroid/os/Handler;", "handlerThread", "Landroid/os/HandlerThread;", "initialized", "listener", "Lcom/tmall/campus/asr/nui/RealtimeASRHelper$Listener;", "nuiCallback", "com/tmall/campus/asr/nui/RealtimeASRHelper$nuiCallback$1", "Lcom/tmall/campus/asr/nui/RealtimeASRHelper$nuiCallback$1;", "nuiInstance", "Lcom/alibaba/idst/nui/NativeNui;", "ensureAudioRecord", "", "cfg", "extractHeaderField", "", "response", "key", "extractPayloadResult", "genInitParams", "debugPath", "genParams", "init", "release", "releaseAudioRecord", "setListener", "start", DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX, "Companion", "Config", "Listener", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class RealtimeASRHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public AudioRecord audioRecord;

    @Nullable
    public Config config;

    @NotNull
    public final Context context;
    public volatile boolean dialogRunning;
    public Handler handler;

    @NotNull
    public final HandlerThread handlerThread;
    public volatile boolean initialized;

    @Nullable
    public Listener listener;

    @NotNull
    public final RealtimeASRHelper$nuiCallback$1 nuiCallback;

    @NotNull
    public final NativeNui nuiInstance;

    /* JADX INFO: compiled from: RealtimeASRHelper.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\bH\u0016¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/asr/nui/RealtimeASRHelper$Listener;", "", "onCompleted", "", MessageID.onError, "code", "", "message", "", "onPartialResult", "text", "rawResponse", "onSentenceEnd", "onStarted", "taskId", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface Listener {
        void onCompleted();

        void onError(int code, @Nullable String message);

        void onPartialResult(@NotNull String text, @NotNull String rawResponse);

        void onSentenceEnd(@NotNull String text, @NotNull String rawResponse);

        void onStarted(@NotNull String taskId);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.tmall.campus.asr.nui.RealtimeASRHelper$nuiCallback$1] */
    public RealtimeASRHelper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.nuiInstance = new NativeNui();
        this.handlerThread = new HandlerThread("RealtimeAsr");
        this.nuiCallback = new INativeNuiCallback() { // from class: com.tmall.campus.asr.nui.RealtimeASRHelper$nuiCallback$1

            /* JADX INFO: compiled from: RealtimeASRHelper.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                public static final /* synthetic */ int[] $EnumSwitchMapping$1;

                static {
                    int[] iArr = new int[Constants.NuiEvent.values().length];
                    try {
                        iArr[Constants.NuiEvent.EVENT_TRANSCRIBER_STARTED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Constants.NuiEvent.EVENT_SENTENCE_END.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Constants.NuiEvent.EVENT_ASR_PARTIAL_RESULT.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[Constants.NuiEvent.EVENT_TRANSCRIBER_COMPLETE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[Constants.NuiEvent.EVENT_ASR_ERROR.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[Constants.NuiEvent.EVENT_MIC_ERROR.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                    int[] iArr2 = new int[Constants.AudioState.values().length];
                    try {
                        iArr2[Constants.AudioState.STATE_OPEN.ordinal()] = 1;
                    } catch (NoSuchFieldError unused7) {
                    }
                    try {
                        iArr2[Constants.AudioState.STATE_CLOSE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused8) {
                    }
                    try {
                        iArr2[Constants.AudioState.STATE_PAUSE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused9) {
                    }
                    $EnumSwitchMapping$1 = iArr2;
                }
            }

            @Override // com.alibaba.idst.nui.INativeNuiCallback
            public void onNuiAudioRMSChanged(float value) {
            }

            @Override // com.alibaba.idst.nui.INativeNuiCallback
            public void onNuiLogTrackCallback(@Nullable Constants.LogLevel level, @Nullable String log) {
            }

            @Override // com.alibaba.idst.nui.INativeNuiCallback
            public void onNuiVprEventCallback(@Nullable Constants.NuiVprEvent event) {
            }

            @Override // com.alibaba.idst.nui.INativeNuiCallback
            public void onNuiEventCallback(@Nullable Constants.NuiEvent event, int resultCode, int arg2, @Nullable KwsResult kwsResult, @Nullable AsrResult asrResult) {
                String str;
                String str2;
                ASRLogger.INSTANCE.m78648d("event=" + event + " resultCode=" + resultCode + " arg2=" + arg2 + " kwsResult=" + kwsResult + " asrResult=" + asrResult);
                switch (event == null ? -1 : WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
                    case 1:
                        String strExtractHeaderField = this.this$0.extractHeaderField(asrResult != null ? asrResult.allResponse : null, "task_id");
                        str = strExtractHeaderField != null ? strExtractHeaderField : "";
                        RealtimeASRHelper.Listener listener = this.this$0.listener;
                        if (listener != null) {
                            listener.onStarted(str);
                        }
                        break;
                    case 2:
                        str2 = asrResult != null ? asrResult.asrResult : null;
                        str = str2 != null ? str2 : "";
                        RealtimeASRHelper.Listener listener2 = this.this$0.listener;
                        if (listener2 != null) {
                            listener2.onSentenceEnd(this.this$0.extractPayloadResult(str), str);
                        }
                        break;
                    case 3:
                        str2 = asrResult != null ? asrResult.asrResult : null;
                        str = str2 != null ? str2 : "";
                        RealtimeASRHelper.Listener listener3 = this.this$0.listener;
                        if (listener3 != null) {
                            listener3.onPartialResult(this.this$0.extractPayloadResult(str), str);
                        }
                        break;
                    case 4:
                        this.this$0.dialogRunning = false;
                        RealtimeASRHelper.Listener listener4 = this.this$0.listener;
                        if (listener4 != null) {
                            listener4.onCompleted();
                        }
                        break;
                    case 5:
                    case 6:
                        this.this$0.dialogRunning = false;
                        RealtimeASRHelper.Listener listener5 = this.this$0.listener;
                        if (listener5 != null) {
                            listener5.onError(resultCode, asrResult != null ? asrResult.asrResult : null);
                        }
                        break;
                }
            }

            @Override // com.alibaba.idst.nui.INativeNuiCallback
            public int onNuiNeedAudioData(@NotNull byte[] buffer, int len) {
                Intrinsics.checkNotNullParameter(buffer, "buffer");
                AudioRecord audioRecord = this.this$0.audioRecord;
                if (audioRecord != null && audioRecord.getState() == 1) {
                    return audioRecord.read(buffer, 0, len);
                }
                return -1;
            }

            @Override // com.alibaba.idst.nui.INativeNuiCallback
            public void onNuiAudioStateChanged(@Nullable Constants.AudioState state) {
                ASRLogger.INSTANCE.m78648d("onNuiAudioStateChanged: " + state);
                int i = state == null ? -1 : WhenMappings.$EnumSwitchMapping$1[state.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.this$0.releaseAudioRecord();
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    try {
                        AudioRecord audioRecord = this.this$0.audioRecord;
                        if (audioRecord != null) {
                            audioRecord.stop();
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                try {
                    AudioRecord audioRecord2 = this.this$0.audioRecord;
                    if (audioRecord2 != null) {
                        audioRecord2.startRecording();
                    }
                } catch (Exception e) {
                    ASRLogger.INSTANCE.m78649e("audioRecord startRecording error: " + e.getMessage());
                }
            }
        };
    }

    /* JADX INFO: compiled from: RealtimeASRHelper.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0004R\u0017\u0010\u0014\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/asr/nui/RealtimeASRHelper$Config;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "meetingJoinUrl", "Ljava/lang/String;", "getMeetingJoinUrl", "sampleRate", "I", "getSampleRate", "format", "getFormat", "enableReconnection", "Z", "getEnableReconnection", "()Z", "saveWav", "getSaveWav", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZZ)V", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class Config {
        public final boolean enableReconnection;

        @NotNull
        public final String format;

        @NotNull
        public final String meetingJoinUrl;
        public final int sampleRate;
        public final boolean saveWav;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.meetingJoinUrl, config.meetingJoinUrl) && this.sampleRate == config.sampleRate && Intrinsics.areEqual(this.format, config.format) && this.enableReconnection == config.enableReconnection && this.saveWav == config.saveWav;
        }

        public int hashCode() {
            return (((((((this.meetingJoinUrl.hashCode() * 31) + Integer.hashCode(this.sampleRate)) * 31) + this.format.hashCode()) * 31) + Boolean.hashCode(this.enableReconnection)) * 31) + Boolean.hashCode(this.saveWav);
        }

        @NotNull
        public String toString() {
            return "Config(meetingJoinUrl=" + this.meetingJoinUrl + ", sampleRate=" + this.sampleRate + ", format=" + this.format + ", enableReconnection=" + this.enableReconnection + ", saveWav=" + this.saveWav + DinamicTokenizer.TokenRPR;
        }

        public Config(@NotNull String meetingJoinUrl, int i, @NotNull String format, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(meetingJoinUrl, "meetingJoinUrl");
            Intrinsics.checkNotNullParameter(format, "format");
            this.meetingJoinUrl = meetingJoinUrl;
            this.sampleRate = i;
            this.format = format;
            this.enableReconnection = z;
            this.saveWav = z2;
        }

        @NotNull
        public final String getMeetingJoinUrl() {
            return this.meetingJoinUrl;
        }

        public final int getSampleRate() {
            return this.sampleRate;
        }

        public /* synthetic */ Config(String str, int i, String str2, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? 16000 : i, (i2 & 4) != 0 ? "pcm" : str2, (i2 & 8) != 0 ? true : z, (i2 & 16) != 0 ? false : z2);
        }

        @NotNull
        public final String getFormat() {
            return this.format;
        }

        public final boolean getEnableReconnection() {
            return this.enableReconnection;
        }

        public final boolean getSaveWav() {
            return this.saveWav;
        }
    }

    /* JADX INFO: compiled from: RealtimeASRHelper.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/asr/nui/RealtimeASRHelper$Companion;", "", "()V", "waveFrameBytes", "", "sampleRate", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final int waveFrameBytes(int sampleRate) {
            return (sampleRate * 40) / 1000;
        }
    }

    public final void setListener(@Nullable Listener listener) {
        this.listener = listener;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean init(@NotNull Config config) {
        String str;
        String absolutePath;
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.initialized) {
            ASRLogger.INSTANCE.m78648d("RealtimeAsrEngine already initialized, skip");
            this.config = config;
            return true;
        }
        if (!this.handlerThread.isAlive()) {
            this.handlerThread.start();
        }
        this.handler = new Handler(this.handlerThread.getLooper());
        File externalCacheDir = this.context.getExternalCacheDir();
        if (externalCacheDir == null || (absolutePath = externalCacheDir.getAbsolutePath()) == null) {
            str = "";
        } else {
            str = absolutePath + "/realtime_asr";
            if (str == null) {
            }
        }
        int iInitialize = this.nuiInstance.initialize((INativeNuiCallback) this.nuiCallback, genInitParams(config, str), Constants.LogLevel.LOG_LEVEL_DEBUG, true);
        if (iInitialize != 0) {
            ASRLogger.INSTANCE.m78649e("RealtimeAsrEngine initialize failed, ret=" + iInitialize);
            return false;
        }
        this.config = config;
        this.initialized = true;
        ASRLogger.INSTANCE.m78648d("RealtimeAsrEngine initialize success");
        return true;
    }

    public final boolean start() {
        if (!this.initialized) {
            ASRLogger.INSTANCE.m78649e("RealtimeAsrEngine not initialized");
            return false;
        }
        final Config config = this.config;
        if (config == null) {
            ASRLogger.INSTANCE.m78649e("RealtimeAsrEngine missing config");
            return false;
        }
        if (this.dialogRunning) {
            ASRLogger.INSTANCE.m78648d("RealtimeAsrEngine already running");
            return true;
        }
        ensureAudioRecord(config);
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord == null || audioRecord.getState() != 1) {
            ASRLogger.INSTANCE.m78649e("AudioRecord init failed");
            releaseAudioRecord();
            return false;
        }
        Handler handler = this.handler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            handler = null;
        }
        handler.post(new Runnable() { // from class: com.tmall.campus.asr.nui.RealtimeASRHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RealtimeASRHelper.start$lambda$1(this.f$0, config);
            }
        });
        return true;
    }

    public static final void start$lambda$1(RealtimeASRHelper this$0, Config cfg) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(cfg, "$cfg");
        this$0.nuiInstance.setParams(this$0.genParams(cfg));
        int iStartDialog = this$0.nuiInstance.startDialog(Constants.VadMode.TYPE_P2T, "{}");
        ASRLogger.INSTANCE.m78648d("startDialog ret=" + iStartDialog);
        if (iStartDialog != 0) {
            Listener listener = this$0.listener;
            if (listener != null) {
                listener.onError(iStartDialog, "startDialog failed");
                return;
            }
            return;
        }
        this$0.dialogRunning = true;
    }

    public final void stop() {
        if (this.dialogRunning) {
            Handler handler = this.handler;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
                handler = null;
            }
            handler.post(new Runnable() { // from class: com.tmall.campus.asr.nui.RealtimeASRHelper$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    RealtimeASRHelper.stop$lambda$2(this.f$0);
                }
            });
        }
    }

    public static final void stop$lambda$2(RealtimeASRHelper this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int iStopDialog = this$0.nuiInstance.stopDialog();
        ASRLogger.INSTANCE.m78648d("stopDialog ret=" + iStopDialog);
    }

    public final void release() {
        try {
            if (this.dialogRunning) {
                this.nuiInstance.stopDialog();
            }
            this.nuiInstance.release();
        } catch (Exception e) {
            ASRLogger.INSTANCE.m78649e("release error: " + e.getMessage());
        }
        releaseAudioRecord();
        this.handlerThread.quitSafely();
        this.initialized = false;
        this.dialogRunning = false;
        ASRLogger.INSTANCE.m78648d("RealtimeAsrEngine released");
    }

    @SuppressLint({"MissingPermission"})
    public final void ensureAudioRecord(Config cfg) {
        if (this.audioRecord != null) {
            return;
        }
        this.audioRecord = new AudioRecord(0, cfg.getSampleRate(), 16, 2, INSTANCE.waveFrameBytes(cfg.getSampleRate()) * 4);
    }

    public final void releaseAudioRecord() {
        try {
            AudioRecord audioRecord = this.audioRecord;
            if (audioRecord != null) {
                audioRecord.stop();
            }
        } catch (Exception unused) {
        }
        AudioRecord audioRecord2 = this.audioRecord;
        if (audioRecord2 != null) {
            audioRecord2.release();
        }
        this.audioRecord = null;
    }

    public final String genInitParams(Config cfg, String debugPath) {
        HashMap map = new HashMap();
        map.put("app_key", "default");
        map.put("token", "default");
        map.put("url", cfg.getMeetingJoinUrl());
        map.put("save_wav", String.valueOf(cfg.getSaveWav()));
        map.put("debug_path", debugPath);
        map.put("log_track_level", String.valueOf(Constants.LogLevel.toInt(Constants.LogLevel.LOG_LEVEL_NONE)));
        map.put("device_id", AppInfo.INSTANCE.getUtdid());
        map.put("service_mode", "1");
        map.put("stash_partial_result", "false");
        map.put("enable_reconnection", String.valueOf(cfg.getEnableReconnection()));
        String jSONString = JSON.toJSONString(map);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        return jSONString;
    }

    public final String genParams(Config cfg) {
        HashMap map = new HashMap();
        map.put(C4902f.f15119V, Integer.valueOf(cfg.getSampleRate()));
        map.put("sr_format", cfg.getFormat());
        HashMap map2 = new HashMap();
        map2.put("nls_config", map);
        map2.put("service_type", 4);
        String jSONString = JSON.toJSONString(map2);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        return jSONString;
    }

    public final String extractHeaderField(String response, String key) {
        if (response == null || response.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject = JSON.parseObject(response).getJSONObject(ProtocolConst.VAL_POSITION_HEADER);
            if (jSONObject != null) {
                return jSONObject.getString(key);
            }
            return null;
        } catch (Exception e) {
            ASRLogger.INSTANCE.m78649e("extractHeaderField error: " + e.getMessage());
            return null;
        }
    }

    public final String extractPayloadResult(String response) {
        if (response.length() == 0) {
            return "";
        }
        try {
            JSONObject jSONObject = JSON.parseObject(response).getJSONObject("payload");
            String string = jSONObject != null ? jSONObject.getString("result") : null;
            return string == null ? "" : string;
        } catch (Exception e) {
            ASRLogger.INSTANCE.m78649e("extractPayloadResult error: " + e.getMessage());
            return "";
        }
    }
}
