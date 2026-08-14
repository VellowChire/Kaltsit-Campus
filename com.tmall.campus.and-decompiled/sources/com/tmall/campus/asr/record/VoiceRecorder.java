package com.tmall.campus.asr.record;

import android.annotation.SuppressLint;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresPermission;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.luck.picture.lib.config.PictureMimeType;
import com.tmall.campus.asr.utils.ASRLogger;
import com.tmall.campus.permission.PermissionManager;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.FileUtils;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.YieldKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoiceRecorder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 P2\u00020\u0001:\u0002PQB\u0007¢\u0006\u0004\bO\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u001f\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010&\u001a\u00020\u00022\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b(\u0010\u000fJ\u001f\u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b1\u0010\nJ\u0012\u00102\u001a\u0004\u0018\u00010\bH\u0087@¢\u0006\u0004\b2\u0010\u000fJ\u000f\u00103\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b3\u0010\nJ\r\u00104\u001a\u00020\u0002¢\u0006\u0004\b4\u0010\u0004R\u0014\u00105\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001e\u0010K\u001a\n\u0018\u00010Ij\u0004\u0018\u0001`J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006R"}, m86443d2 = {"Lcom/tmall/campus/asr/record/VoiceRecorder;", "", "", "initRecordDirectory", "()V", "Ljava/io/File;", "createRecordFile", "()Ljava/io/File;", "", "startRecordingInternal", "()Ljava/lang/String;", "setupAutoStop", "cancelAutoStop", "startRecordingCoroutine", "writeAudioDataToFile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isAutoStop", "stopRecordingInternal", "(Z)Ljava/lang/String;", "releaseAudioRecord", "Ljava/io/FileOutputStream;", "out", "", "totalAudioLen", "writeWavHeader", "(Ljava/io/FileOutputStream;I)V", FileSchemeHandler.SCHEME, "updateWavHeader", "(Ljava/io/File;I)V", "value", "", "intToByteArray", "(I)[B", "checkMicrophonePermission", "()Z", "Lkotlin/Function1;", "listener", "requestMicrophonePermission", "(Lkotlin/jvm/functions/Function1;)V", "requestMicrophonePermissionSuspend", "audioData", "readBytes", "", "calculateVolume", "([BI)D", "Lcom/tmall/campus/asr/record/VoiceRecorder$RecordingListener;", "setRecordingListener", "(Lcom/tmall/campus/asr/record/VoiceRecorder$RecordingListener;)V", "startRecording", "startRecordingWithPermission", "stopRecording", "cancelRecording", "RECORD_PATH", "Ljava/lang/String;", "Landroid/media/AudioRecord;", "audioRecord", "Landroid/media/AudioRecord;", "isRecording", "Z", "Lkotlinx/coroutines/Job;", "recordingJob", "Lkotlinx/coroutines/Job;", "currentRecordFile", "Ljava/io/File;", "bufferSize", "I", "", "recordingStartTime", "J", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "autoStopRunnable", "Ljava/lang/Runnable;", "recordingListener", "Lcom/tmall/campus/asr/record/VoiceRecorder$RecordingListener;", "<init>", "Companion", "RecordingListener", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nVoiceRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoiceRecorder.kt\ncom/tmall/campus/asr/record/VoiceRecorder\n+ 2 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,610:1\n17#2:611\n*S KotlinDebug\n*F\n+ 1 VoiceRecorder.kt\ncom/tmall/campus/asr/record/VoiceRecorder\n*L\n242#1:611\n*E\n"})
public final class VoiceRecorder {

    @Nullable
    public AudioRecord audioRecord;

    @Nullable
    public Runnable autoStopRunnable;
    public int bufferSize;

    @Nullable
    public File currentRecordFile;
    public boolean isRecording;

    @Nullable
    public Job recordingJob;

    @Nullable
    public RecordingListener recordingListener;
    public long recordingStartTime;

    @NotNull
    public final String RECORD_PATH = AppInfo.getAppContext().getExternalCacheDir() + "/voice_record";

    @NotNull
    public final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: VoiceRecorder.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0006H&J$\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/asr/record/VoiceRecorder$RecordingListener;", "", "onPermissionDenied", "", "onRecordingError", "error", "", "onRecordingStart", "filePath", "onRecordingStop", "success", "", "isAutoStop", "onVolumeChanged", "volume", "", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface RecordingListener {
        void onPermissionDenied();

        void onRecordingError(@NotNull String error);

        void onRecordingStart(@NotNull String filePath);

        void onRecordingStop(@Nullable String filePath, boolean success, boolean isAutoStop);

        void onVolumeChanged(double volume);
    }

    /* JADX INFO: renamed from: com.tmall.campus.asr.record.VoiceRecorder$startRecordingWithPermission$1 */
    /* JADX INFO: compiled from: VoiceRecorder.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.asr.record.VoiceRecorder", m86453f = "VoiceRecorder.kt", m86454i = {0}, m86455l = {166}, m86456m = "startRecordingWithPermission", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C213371 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C213371(Continuation<? super C213371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceRecorder.this.startRecordingWithPermission(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.asr.record.VoiceRecorder$writeAudioDataToFile$1 */
    /* JADX INFO: compiled from: VoiceRecorder.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.asr.record.VoiceRecorder", m86453f = "VoiceRecorder.kt", m86454i = {0, 0, 0, 0, 1, 1, 1, 1}, m86455l = {301, 313}, m86456m = "writeAudioDataToFile", m86457n = {"this", "audioData", "fileOutputStream", "totalBytes", "this", "audioData", "fileOutputStream", "totalBytes"}, m86458s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"})
    public static final class C213381 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C213381(Continuation<? super C213381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceRecorder.this.writeAudioDataToFile(this);
        }
    }

    public final void setupAutoStop() {
        Runnable runnable = new Runnable() { // from class: com.tmall.campus.asr.record.VoiceRecorder$setupAutoStop$$inlined$Runnable$1
            @Override // java.lang.Runnable
            public final void run() {
                if (this.this$0.isRecording) {
                    ASRLogger.INSTANCE.m78650i("录音达到最大时长(20000ms)，自动停止");
                    this.this$0.stopRecordingInternal(true);
                }
            }
        };
        this.autoStopRunnable = runnable;
        Handler handler = this.mainHandler;
        Intrinsics.checkNotNull(runnable);
        handler.postDelayed(runnable, 20000L);
    }

    public VoiceRecorder() {
        initRecordDirectory();
        int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
        this.bufferSize = minBufferSize;
        if (minBufferSize == -2 || minBufferSize == -1) {
            ASRLogger.INSTANCE.m78649e("无法获取音频缓冲区大小");
        }
    }

    public final void setRecordingListener(@Nullable RecordingListener listener) {
        this.recordingListener = listener;
    }

    public final void initRecordDirectory() {
        try {
            File file = new File(this.RECORD_PATH);
            if (!file.exists()) {
                file.mkdirs();
            }
            ASRLogger.INSTANCE.m78650i("录音目录初始化完成: " + this.RECORD_PATH);
        } catch (Exception e) {
            ASRLogger.INSTANCE.m78649e("创建录音目录失败: " + e.getMessage());
        }
    }

    public final File createRecordFile() {
        try {
            File file = new File(this.RECORD_PATH, "voice_record_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + PictureMimeType.WAV);
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (FileUtils.create(file)) {
                ASRLogger.INSTANCE.m78650i("创建录音文件: " + file.getAbsolutePath());
                return file;
            }
            ASRLogger.INSTANCE.m78649e("创建录音文件失败");
            return null;
        } catch (Exception e) {
            ASRLogger.INSTANCE.m78649e("创建录音文件异常: " + e.getMessage());
            return null;
        }
    }

    @Nullable
    public final String startRecording() {
        if (this.isRecording) {
            ASRLogger.INSTANCE.m78648d("录音已在进行中");
            File file = this.currentRecordFile;
            if (file != null) {
                return file.getAbsolutePath();
            }
            return null;
        }
        if (!checkMicrophonePermission()) {
            ASRLogger.INSTANCE.m78648d("麦克风权限未授予，开始申请权限");
            requestMicrophonePermission(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.asr.record.VoiceRecorder.startRecording.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    if (z) {
                        ASRLogger.INSTANCE.m78650i("麦克风权限申请成功，开始录音");
                        VoiceRecorder.this.startRecordingInternal();
                        return;
                    }
                    ASRLogger.INSTANCE.m78649e("麦克风权限申请被拒绝");
                    RecordingListener recordingListener = VoiceRecorder.this.recordingListener;
                    if (recordingListener != null) {
                        recordingListener.onPermissionDenied();
                    }
                }
            });
            return null;
        }
        return startRecordingInternal();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @RequiresPermission("android.permission.RECORD_AUDIO")
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startRecordingWithPermission(@NotNull Continuation<? super String> continuation) {
        C213371 c213371;
        VoiceRecorder voiceRecorder;
        if (continuation instanceof C213371) {
            c213371 = (C213371) continuation;
            int i = c213371.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c213371.label = i - Integer.MIN_VALUE;
            } else {
                c213371 = new C213371(continuation);
            }
        }
        Object objRequestMicrophonePermissionSuspend = c213371.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c213371.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRequestMicrophonePermissionSuspend);
            if (this.isRecording) {
                ASRLogger.INSTANCE.m78648d("录音已在进行中");
                File file = this.currentRecordFile;
                if (file != null) {
                    return file.getAbsolutePath();
                }
                return null;
            }
            if (!checkMicrophonePermission()) {
                ASRLogger.INSTANCE.m78648d("麦克风权限未授予，开始申请权限");
                c213371.L$0 = this;
                c213371.label = 1;
                objRequestMicrophonePermissionSuspend = requestMicrophonePermissionSuspend(c213371);
                if (objRequestMicrophonePermissionSuspend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                voiceRecorder = this;
            } else {
                return startRecordingInternal();
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            voiceRecorder = (VoiceRecorder) c213371.L$0;
            ResultKt.throwOnFailure(objRequestMicrophonePermissionSuspend);
        }
        if (((Boolean) objRequestMicrophonePermissionSuspend).booleanValue()) {
            ASRLogger.INSTANCE.m78650i("麦克风权限申请成功，开始录音");
            return voiceRecorder.startRecordingInternal();
        }
        ASRLogger.INSTANCE.m78649e("麦克风权限申请被拒绝");
        RecordingListener recordingListener = voiceRecorder.recordingListener;
        if (recordingListener != null) {
            recordingListener.onPermissionDenied();
        }
        return null;
    }

    @SuppressLint({"MissingPermission"})
    public final String startRecordingInternal() {
        try {
            File fileCreateRecordFile = createRecordFile();
            this.currentRecordFile = fileCreateRecordFile;
            if (fileCreateRecordFile == null) {
                ASRLogger.INSTANCE.m78649e("创建录音文件失败");
                RecordingListener recordingListener = this.recordingListener;
                if (recordingListener != null) {
                    recordingListener.onRecordingError("创建录音文件失败");
                }
                return null;
            }
            AudioRecord audioRecord = new AudioRecord(1, 16000, 16, 2, this.bufferSize);
            this.audioRecord = audioRecord;
            if (audioRecord.getState() != 1) {
                ASRLogger.INSTANCE.m78649e("AudioRecord初始化失败");
                RecordingListener recordingListener2 = this.recordingListener;
                if (recordingListener2 != null) {
                    recordingListener2.onRecordingError("AudioRecord初始化失败");
                }
                releaseAudioRecord();
                return null;
            }
            AudioRecord audioRecord2 = this.audioRecord;
            if (audioRecord2 != null) {
                audioRecord2.startRecording();
            }
            this.isRecording = true;
            this.recordingStartTime = System.currentTimeMillis();
            File file = this.currentRecordFile;
            Intrinsics.checkNotNull(file);
            String absolutePath = file.getAbsolutePath();
            ASRLogger.INSTANCE.m78650i("开始录音: " + absolutePath);
            RecordingListener recordingListener3 = this.recordingListener;
            if (recordingListener3 != null) {
                Intrinsics.checkNotNull(absolutePath);
                recordingListener3.onRecordingStart(absolutePath);
            }
            startRecordingCoroutine();
            setupAutoStop();
            return absolutePath;
        } catch (Exception e) {
            String str = "开始录音异常: " + e.getMessage();
            ASRLogger.INSTANCE.m78649e(str);
            RecordingListener recordingListener4 = this.recordingListener;
            if (recordingListener4 != null) {
                recordingListener4.onRecordingError(str);
            }
            releaseAudioRecord();
            return null;
        }
    }

    public final void cancelAutoStop() {
        Runnable runnable = this.autoStopRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
            this.autoStopRunnable = null;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.asr.record.VoiceRecorder$startRecordingCoroutine$1 */
    /* JADX INFO: compiled from: VoiceRecorder.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.asr.record.VoiceRecorder$startRecordingCoroutine$1", m86453f = "VoiceRecorder.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 270}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C213361(Continuation<? super C213361> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VoiceRecorder.this.new C213361(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
                ASRLogger.INSTANCE.m78649e("录音协程异常: " + e.getMessage());
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(VoiceRecorder.this, e, null);
                this.label = 2;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VoiceRecorder voiceRecorder = VoiceRecorder.this;
                this.label = 1;
                if (voiceRecorder.writeAudioDataToFile(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.asr.record.VoiceRecorder$startRecordingCoroutine$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: VoiceRecorder.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.asr.record.VoiceRecorder$startRecordingCoroutine$1$1", m86453f = "VoiceRecorder.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: $e */
            final /* synthetic */ Exception f71446$e;
            int label;
            final /* synthetic */ VoiceRecorder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VoiceRecorder voiceRecorder, Exception exc, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = voiceRecorder;
                this.f71446$e = exc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.f71446$e, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecordingListener recordingListener = this.this$0.recordingListener;
                    if (recordingListener == null) {
                        return null;
                    }
                    recordingListener.onRecordingError("录音过程中发生错误: " + this.f71446$e.getMessage());
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void startRecordingCoroutine() {
        this.recordingJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C213361(null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0079 A[Catch: all -> 0x003d, IOException -> 0x0041, TryCatch #6 {IOException -> 0x0041, all -> 0x003d, blocks: (B:13:0x0038, B:28:0x0075, B:30:0x0079, B:32:0x0083, B:34:0x0087, B:37:0x0091, B:47:0x00ca, B:42:0x00b6, B:45:0x00c1, B:50:0x00db, B:22:0x005b), top: B:74:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087 A[Catch: all -> 0x003d, IOException -> 0x0041, TryCatch #6 {IOException -> 0x0041, all -> 0x003d, blocks: (B:13:0x0038, B:28:0x0075, B:30:0x0079, B:32:0x0083, B:34:0x0087, B:37:0x0091, B:47:0x00ca, B:42:0x00b6, B:45:0x00c1, B:50:0x00db, B:22:0x005b), top: B:74:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091 A[Catch: all -> 0x003d, IOException -> 0x0041, TryCatch #6 {IOException -> 0x0041, all -> 0x003d, blocks: (B:13:0x0038, B:28:0x0075, B:30:0x0079, B:32:0x0083, B:34:0x0087, B:37:0x0091, B:47:0x00ca, B:42:0x00b6, B:45:0x00c1, B:50:0x00db, B:22:0x005b), top: B:74:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e3 A[Catch: all -> 0x0103, IOException -> 0x0105, TRY_ENTER, TryCatch #2 {all -> 0x0103, blocks: (B:52:0x00e3, B:57:0x0107, B:64:0x0126, B:65:0x0141, B:25:0x0067), top: B:74:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0107 A[Catch: all -> 0x0103, IOException -> 0x0105, TRY_LEAVE, TryCatch #2 {all -> 0x0103, blocks: (B:52:0x00e3, B:57:0x0107, B:64:0x0126, B:65:0x0141, B:25:0x0067), top: B:74:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00d8 -> B:14:0x003b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object writeAudioDataToFile(Continuation<? super Unit> continuation) throws Throwable {
        C213381 c213381;
        FileOutputStream fileOutputStream;
        VoiceRecorder voiceRecorder;
        byte[] bArr;
        FileOutputStream fileOutputStream2;
        int i;
        int i2;
        if (continuation instanceof C213381) {
            c213381 = (C213381) continuation;
            int i3 = c213381.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c213381.label = i3 - Integer.MIN_VALUE;
            } else {
                c213381 = new C213381(continuation);
            }
        }
        Object obj = c213381.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c213381.label;
        FileOutputStream fileOutputStream3 = null;
        try {
            try {
                if (i4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    byte[] bArr2 = new byte[this.bufferSize];
                    try {
                        fileOutputStream = new FileOutputStream(this.currentRecordFile);
                    } catch (IOException e) {
                        e = e;
                    }
                    try {
                        writeWavHeader(fileOutputStream, 0);
                        voiceRecorder = this;
                        bArr = bArr2;
                        fileOutputStream2 = fileOutputStream;
                        i = 0;
                        if (voiceRecorder.isRecording) {
                        }
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        if (i > 0) {
                        }
                        return Unit.INSTANCE;
                    } catch (IOException e2) {
                        e = e2;
                        ASRLogger.INSTANCE.m78649e("写入录音文件异常: " + e.getMessage());
                        throw e;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream3 = fileOutputStream;
                        if (fileOutputStream3 != null) {
                            try {
                                fileOutputStream3.close();
                            } catch (IOException e3) {
                                ASRLogger.INSTANCE.m78649e("关闭文件流异常: " + e3.getMessage());
                            }
                        }
                        throw th;
                    }
                }
                if (i4 == 1) {
                    i2 = c213381.I$0;
                    fileOutputStream2 = (FileOutputStream) c213381.L$2;
                    bArr = (byte[]) c213381.L$1;
                    voiceRecorder = (VoiceRecorder) c213381.L$0;
                    ResultKt.throwOnFailure(obj);
                    c213381.L$0 = voiceRecorder;
                    c213381.L$1 = bArr;
                    c213381.L$2 = fileOutputStream2;
                    c213381.I$0 = i2;
                    c213381.label = 2;
                    if (YieldKt.yield(c213381) == coroutine_suspended) {
                    }
                    i = i2;
                    if (voiceRecorder.isRecording) {
                    }
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    if (i > 0) {
                    }
                    return Unit.INSTANCE;
                }
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = c213381.I$0;
                fileOutputStream2 = (FileOutputStream) c213381.L$2;
                bArr = (byte[]) c213381.L$1;
                voiceRecorder = (VoiceRecorder) c213381.L$0;
                ResultKt.throwOnFailure(obj);
                i = i2;
                if (voiceRecorder.isRecording && !Thread.currentThread().isInterrupted()) {
                    AudioRecord audioRecord = voiceRecorder.audioRecord;
                    int i5 = audioRecord == null ? audioRecord.read(bArr, 0, voiceRecorder.bufferSize) : 0;
                    if (i5 > 0) {
                        fileOutputStream2.write(bArr, 0, i5);
                        i += i5;
                        double dCalculateVolume = voiceRecorder.calculateVolume(bArr, i5);
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        C213392 c213392 = voiceRecorder.new C213392(dCalculateVolume, null);
                        c213381.L$0 = voiceRecorder;
                        c213381.L$1 = bArr;
                        c213381.L$2 = fileOutputStream2;
                        c213381.I$0 = i;
                        c213381.label = 1;
                        if (BuildersKt.withContext(main, c213392, c213381) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i5 == -3) {
                        ASRLogger.INSTANCE.m78649e("AudioRecord读取错误: ERROR_INVALID_OPERATION");
                    } else if (i5 == -2) {
                        ASRLogger.INSTANCE.m78649e("AudioRecord读取错误: ERROR_BAD_VALUE");
                    }
                    i2 = i;
                    c213381.L$0 = voiceRecorder;
                    c213381.L$1 = bArr;
                    c213381.L$2 = fileOutputStream2;
                    c213381.I$0 = i2;
                    c213381.label = 2;
                    if (YieldKt.yield(c213381) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = i2;
                    if (voiceRecorder.isRecording) {
                        AudioRecord audioRecord2 = voiceRecorder.audioRecord;
                        if (audioRecord2 == null) {
                        }
                        if (i5 > 0) {
                        }
                        i2 = i;
                        c213381.L$0 = voiceRecorder;
                        c213381.L$1 = bArr;
                        c213381.L$2 = fileOutputStream2;
                        c213381.I$0 = i2;
                        c213381.label = 2;
                        if (YieldKt.yield(c213381) == coroutine_suspended) {
                        }
                        i = i2;
                        if (voiceRecorder.isRecording) {
                        }
                    }
                }
                fileOutputStream2.flush();
                fileOutputStream2.close();
                if (i > 0) {
                    File file = voiceRecorder.currentRecordFile;
                    Intrinsics.checkNotNull(file);
                    voiceRecorder.updateWavHeader(file, i);
                    ASRLogger.INSTANCE.m78650i("录音数据写入完成，总字节数: " + i);
                } else {
                    ASRLogger.INSTANCE.m78649e("录音数据为空，总字节数: " + i);
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e4) {
            e = e4;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream3 = fileOutputStream2;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.asr.record.VoiceRecorder$writeAudioDataToFile$2 */
    /* JADX INFO: compiled from: VoiceRecorder.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.asr.record.VoiceRecorder$writeAudioDataToFile$2", m86453f = "VoiceRecorder.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213392 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ double $volume;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C213392(double d, Continuation<? super C213392> continuation) {
            super(2, continuation);
            this.$volume = d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VoiceRecorder.this.new C213392(this.$volume, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213392) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                RecordingListener recordingListener = VoiceRecorder.this.recordingListener;
                if (recordingListener == null) {
                    return null;
                }
                recordingListener.onVolumeChanged(this.$volume);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Nullable
    public final String stopRecording() {
        return stopRecordingInternal(false);
    }

    public final void cancelRecording() {
        if (!this.isRecording) {
            ASRLogger.INSTANCE.m78648d("当前没有在录音，无需取消");
            return;
        }
        try {
            try {
                this.isRecording = false;
                cancelAutoStop();
                Job job = this.recordingJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, null, 1, null);
                }
                this.recordingJob = null;
                AudioRecord audioRecord = this.audioRecord;
                if (audioRecord != null) {
                    audioRecord.stop();
                }
                releaseAudioRecord();
                File file = this.currentRecordFile;
                if (file != null && file.exists()) {
                    boolean zDelete = file.delete();
                    ASRLogger.INSTANCE.m78650i("删除录音文件: " + file.getAbsolutePath() + ", 成功: " + zDelete);
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - this.recordingStartTime;
                ASRLogger.INSTANCE.m78650i("录音已取消, 时长: " + jCurrentTimeMillis + "ms");
                RecordingListener recordingListener = this.recordingListener;
                if (recordingListener != null) {
                    recordingListener.onRecordingStop(null, false, false);
                }
            } catch (Exception e) {
                String str = "取消录音异常: " + e.getMessage();
                ASRLogger.INSTANCE.m78649e(str);
                RecordingListener recordingListener2 = this.recordingListener;
                if (recordingListener2 != null) {
                    recordingListener2.onRecordingError(str);
                }
                releaseAudioRecord();
            }
            this.currentRecordFile = null;
        } catch (Throwable th) {
            this.currentRecordFile = null;
            throw th;
        }
    }

    public final String stopRecordingInternal(boolean isAutoStop) {
        if (!this.isRecording) {
            ASRLogger.INSTANCE.m78648d("当前没有在录音");
            return null;
        }
        boolean z = false;
        try {
            this.isRecording = false;
            cancelAutoStop();
            Job job = this.recordingJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, null, 1, null);
            }
            this.recordingJob = null;
            AudioRecord audioRecord = this.audioRecord;
            if (audioRecord != null) {
                audioRecord.stop();
            }
            releaseAudioRecord();
            File file = this.currentRecordFile;
            String absolutePath = file != null ? file.getAbsolutePath() : null;
            File file2 = this.currentRecordFile;
            if (file2 != null && file2.exists()) {
                File file3 = this.currentRecordFile;
                if ((file3 != null ? file3.length() : 0L) > 0) {
                    z = true;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.recordingStartTime;
            ASRLogger.INSTANCE.m78650i("录音结束: " + absolutePath + ", 成功: " + z + ", 时长: " + jCurrentTimeMillis + "ms, 自动停止: " + isAutoStop);
            RecordingListener recordingListener = this.recordingListener;
            if (recordingListener != null) {
                recordingListener.onRecordingStop(absolutePath, z, isAutoStop);
            }
            if (z) {
                return absolutePath;
            }
            return null;
        } catch (Exception e) {
            String str = "结束录音异常: " + e.getMessage();
            ASRLogger.INSTANCE.m78649e(str);
            RecordingListener recordingListener2 = this.recordingListener;
            if (recordingListener2 != null) {
                recordingListener2.onRecordingError(str);
            }
            releaseAudioRecord();
            return null;
        }
    }

    public final void releaseAudioRecord() {
        try {
            AudioRecord audioRecord = this.audioRecord;
            if (audioRecord != null) {
                audioRecord.release();
            }
            this.audioRecord = null;
        } catch (Exception e) {
            ASRLogger.INSTANCE.m78649e("释放AudioRecord异常: " + e.getMessage());
        }
    }

    public final void writeWavHeader(FileOutputStream out, int totalAudioLen) throws IOException {
        int i = totalAudioLen + 36;
        out.write(new byte[]{82, 73, 70, 70, (byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255), 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, (byte) 1, 0, -128, 62, 0, 0, (byte) 0, (byte) 125, (byte) 0, (byte) 0, (byte) 2, 0, (byte) 16, 0, 100, 97, 116, 97, (byte) (totalAudioLen & 255), (byte) ((totalAudioLen >> 8) & 255), (byte) ((totalAudioLen >> 16) & 255), (byte) ((totalAudioLen >> 24) & 255)}, 0, 44);
    }

    public final void updateWavHeader(File file, int totalAudioLen) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(4L);
            randomAccessFile.write(intToByteArray(totalAudioLen + 36));
            randomAccessFile.seek(40L);
            randomAccessFile.write(intToByteArray(totalAudioLen));
            randomAccessFile.close();
        } catch (Exception e) {
            ASRLogger.INSTANCE.m78649e("更新WAV文件头异常: " + e.getMessage());
        }
    }

    public final byte[] intToByteArray(int value) {
        return new byte[]{(byte) (value & 255), (byte) ((value >> 8) & 255), (byte) ((value >> 16) & 255), (byte) ((value >> 24) & 255)};
    }

    public final boolean checkMicrophonePermission() {
        return RTPermissions.checkPermission(AppInfo.getAppContext(), PermissionManager.INSTANCE.getRecordAudioPermissions());
    }

    public final void requestMicrophonePermission(Function1<? super Boolean, Unit> listener) {
        RTPermissions.requestRecordAudio(listener);
    }

    public final Object requestMicrophonePermissionSuspend(Continuation<? super Boolean> continuation) {
        return RTPermissions.requestRecordAudio(continuation);
    }

    public final double calculateVolume(byte[] audioData, int readBytes) {
        double dAbs;
        int i = 0;
        IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, readBytes), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            dAbs = 0.0d;
            while (true) {
                if (first + 1 < readBytes) {
                    dAbs += Math.abs((short) ((audioData[r8] << 8) | (audioData[first] & 255)));
                    i++;
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        } else {
            dAbs = 0.0d;
        }
        if (i > 0) {
            return dAbs / ((double) i);
        }
        return 0.0d;
    }
}
