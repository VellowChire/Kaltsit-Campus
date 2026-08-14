package com.tmall.common.community;

import android.annotation.SuppressLint;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.luck.picture.lib.config.PictureMimeType;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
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
@Metadata(m86442d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 K2\u00020\u0001:\u0002KLB\u0007¢\u0006\u0004\bJ\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u001f\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020\u00022\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b$\u0010\u000fJ\u0017\u0010&\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010%¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b,\u0010\u000fJ\u000f\u0010-\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b-\u0010\nJ\r\u0010.\u001a\u00020\u0002¢\u0006\u0004\b.\u0010\u0004J\r\u0010/\u001a\u00020\u0010¢\u0006\u0004\b/\u00100R\u0016\u00101\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00102R\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010H\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006M"}, m86443d2 = {"Lcom/tmall/common/community/VoiceRecorder;", "", "", "initRecordDirectory", "()V", "Ljava/io/File;", "createRecordFile", "()Ljava/io/File;", "", "startRecordingInternal", "()Ljava/lang/String;", "setupAutoStop", "cancelAutoStop", "startRecordingCoroutine", "writeAudioDataToFile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isAutoStop", "stopRecordingInternal", "(Z)Ljava/lang/String;", "releaseAudioRecord", "Ljava/io/FileOutputStream;", "out", "", "totalAudioLen", "writeWavHeader", "(Ljava/io/FileOutputStream;I)V", FileSchemeHandler.SCHEME, "fixWavHeaderIfNeeded", "(Ljava/io/File;)V", "updateWavHeader", "(Ljava/io/File;I)V", "Lkotlin/Function1;", "listener", "requestMicrophonePermission", "(Lkotlin/jvm/functions/Function1;)V", "requestMicrophonePermissionSuspend", "Lcom/tmall/common/community/VoiceRecorder$RecordingListener;", "setRecordingListener", "(Lcom/tmall/common/community/VoiceRecorder$RecordingListener;)V", "", "maxDuration", "startRecording", "(J)Ljava/lang/String;", "startRecordingWithPermission", "stopRecording", "cancelRecording", "checkMicrophonePermission", "()Z", "MAX_RECORD_DURATION", "J", "RECORD_PATH", "Ljava/lang/String;", "Landroid/media/AudioRecord;", "audioRecord", "Landroid/media/AudioRecord;", "isRecording", "Z", "Lkotlinx/coroutines/Job;", "recordingJob", "Lkotlinx/coroutines/Job;", "currentRecordFile", "Ljava/io/File;", "bufferSize", "I", "recordingStartTime", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "autoStopRunnable", "Ljava/lang/Runnable;", "recordingListener", "Lcom/tmall/common/community/VoiceRecorder$RecordingListener;", "<init>", "Companion", "RecordingListener", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SuppressLint({"MissingPermission"})
@SourceDebugExtension({"SMAP\nVoiceRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoiceRecorder.kt\ncom/tmall/common/community/VoiceRecorder\n+ 2 Runnable.kt\nkotlinx/coroutines/RunnableKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,666:1\n17#2:667\n1#3:668\n*S KotlinDebug\n*F\n+ 1 VoiceRecorder.kt\ncom/tmall/common/community/VoiceRecorder\n*L\n260#1:667\n*E\n"})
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
    public long MAX_RECORD_DURATION = 20000;

    @NotNull
    public final String RECORD_PATH = AppInfo.getAppContext().getExternalCacheDir() + "/voice_record";

    @NotNull
    public final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: VoiceRecorder.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0006H&J$\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bH&¨\u0006\r"}, m86443d2 = {"Lcom/tmall/common/community/VoiceRecorder$RecordingListener;", "", "onPermissionDenied", "", "onRecordingError", "error", "", "onRecordingStart", "filePath", "onRecordingStop", "success", "", "isAutoStop", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface RecordingListener {
        void onPermissionDenied();

        void onRecordingError(@NotNull String error);

        void onRecordingStart(@NotNull String filePath);

        void onRecordingStop(@Nullable String filePath, boolean success, boolean isAutoStop);
    }

    /* JADX INFO: renamed from: com.tmall.common.community.VoiceRecorder$startRecordingWithPermission$1 */
    /* JADX INFO: compiled from: VoiceRecorder.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.VoiceRecorder", m86453f = "VoiceRecorder.kt", m86454i = {0}, m86455l = {176}, m86456m = "startRecordingWithPermission", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C231201 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C231201(Continuation<? super C231201> continuation) {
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

    /* JADX INFO: renamed from: com.tmall.common.community.VoiceRecorder$writeAudioDataToFile$1 */
    /* JADX INFO: compiled from: VoiceRecorder.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.VoiceRecorder", m86453f = "VoiceRecorder.kt", m86454i = {0, 0, 0, 0}, m86455l = {com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_PROBESIZE}, m86456m = "writeAudioDataToFile", m86457n = {"this", "audioData", "fileOutputStream", "totalBytes"}, m86458s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class C231211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C231211(Continuation<? super C231211> continuation) {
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
        Runnable runnable = new Runnable() { // from class: com.tmall.common.community.VoiceRecorder$setupAutoStop$$inlined$Runnable$1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (this.this$0.isRecording) {
                    Log.d("VoiceRecorder", "setupAutoStop: 录音达到最大时长(" + this.this$0.MAX_RECORD_DURATION + "ms)，自动停止");
                    this.this$0.stopRecordingInternal(true);
                }
            }
        };
        this.autoStopRunnable = runnable;
        Handler handler = this.mainHandler;
        Intrinsics.checkNotNull(runnable);
        handler.postDelayed(runnable, this.MAX_RECORD_DURATION);
    }

    public VoiceRecorder() {
        initRecordDirectory();
        int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
        this.bufferSize = minBufferSize;
        if (minBufferSize == -2 || minBufferSize == -1) {
            Log.d("VoiceRecorder", "无法获取音频缓冲区大小");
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
            Log.d("VoiceRecorder", "initRecordDirectory: 录音目录初始化完成: " + this.RECORD_PATH);
        } catch (Exception e) {
            Log.e("VoiceRecorder", "initRecordDirectory: 创建录音目录失败: " + e.getMessage());
        }
    }

    public final File createRecordFile() {
        try {
            File file = new File(this.RECORD_PATH, "voice_record_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + PictureMimeType.WAV);
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (!FileUtils.create(file)) {
                return null;
            }
            Log.d("VoiceRecorder", "createRecordFile: 创建录音文件: " + file.getAbsolutePath());
            return file;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final String startRecording(long maxDuration) {
        if (this.isRecording) {
            File file = this.currentRecordFile;
            if (file != null) {
                return file.getAbsolutePath();
            }
            return null;
        }
        this.MAX_RECORD_DURATION = maxDuration;
        if (!checkMicrophonePermission()) {
            requestMicrophonePermission(new Function1<Boolean, Unit>() { // from class: com.tmall.common.community.VoiceRecorder.startRecording.1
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
                        VoiceRecorder.this.startRecordingInternal();
                        return;
                    }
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startRecordingWithPermission(@NotNull Continuation<? super String> continuation) {
        C231201 c231201;
        VoiceRecorder voiceRecorder;
        if (continuation instanceof C231201) {
            c231201 = (C231201) continuation;
            int i = c231201.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c231201.label = i - Integer.MIN_VALUE;
            } else {
                c231201 = new C231201(continuation);
            }
        }
        Object objRequestMicrophonePermissionSuspend = c231201.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c231201.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRequestMicrophonePermissionSuspend);
            if (this.isRecording) {
                File file = this.currentRecordFile;
                if (file != null) {
                    return file.getAbsolutePath();
                }
                return null;
            }
            if (!checkMicrophonePermission()) {
                c231201.L$0 = this;
                c231201.label = 1;
                objRequestMicrophonePermissionSuspend = requestMicrophonePermissionSuspend(c231201);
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
            voiceRecorder = (VoiceRecorder) c231201.L$0;
            ResultKt.throwOnFailure(objRequestMicrophonePermissionSuspend);
        }
        if (((Boolean) objRequestMicrophonePermissionSuspend).booleanValue()) {
            return voiceRecorder.startRecordingInternal();
        }
        RecordingListener recordingListener = voiceRecorder.recordingListener;
        if (recordingListener != null) {
            recordingListener.onPermissionDenied();
        }
        return null;
    }

    public final String startRecordingInternal() {
        try {
            File fileCreateRecordFile = createRecordFile();
            this.currentRecordFile = fileCreateRecordFile;
            if (fileCreateRecordFile == null) {
                RecordingListener recordingListener = this.recordingListener;
                if (recordingListener != null) {
                    recordingListener.onRecordingError("创建录音文件失败");
                }
                return null;
            }
            AudioRecord audioRecord = new AudioRecord(1, 16000, 16, 2, this.bufferSize);
            this.audioRecord = audioRecord;
            if (audioRecord.getState() != 1) {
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
            String absolutePath = file != null ? file.getAbsolutePath() : null;
            if (absolutePath == null) {
                RecordingListener recordingListener3 = this.recordingListener;
                if (recordingListener3 != null) {
                    recordingListener3.onRecordingError("录音文件路径为空");
                }
                releaseAudioRecord();
                return null;
            }
            Log.d("VoiceRecorder", "startRecordingInternal: 开始录音: " + absolutePath);
            RecordingListener recordingListener4 = this.recordingListener;
            if (recordingListener4 != null) {
                recordingListener4.onRecordingStart(absolutePath);
            }
            startRecordingCoroutine();
            setupAutoStop();
            return absolutePath;
        } catch (Exception e) {
            String str = "开始录音异常: " + e.getMessage();
            RecordingListener recordingListener5 = this.recordingListener;
            if (recordingListener5 != null) {
                recordingListener5.onRecordingError(str);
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

    /* JADX INFO: renamed from: com.tmall.common.community.VoiceRecorder$startRecordingCoroutine$1 */
    /* JADX INFO: compiled from: VoiceRecorder.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.VoiceRecorder$startRecordingCoroutine$1", m86453f = "VoiceRecorder.kt", m86454i = {}, m86455l = {com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS, com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_READ_CACHE_MODE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C231191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C231191(Continuation<? super C231191> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return VoiceRecorder.this.new C231191(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C231191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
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

        /* JADX INFO: renamed from: com.tmall.common.community.VoiceRecorder$startRecordingCoroutine$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: VoiceRecorder.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.common.community.VoiceRecorder$startRecordingCoroutine$1$1", m86453f = "VoiceRecorder.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: $e */
            final /* synthetic */ Exception f71546$e;
            int label;
            final /* synthetic */ VoiceRecorder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VoiceRecorder voiceRecorder, Exception exc, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = voiceRecorder;
                this.f71546$e = exc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.f71546$e, continuation);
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
                    recordingListener.onRecordingError("录音过程中发生错误: " + this.f71546$e.getMessage());
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void startRecordingCoroutine() {
        this.recordingJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C231191(null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object writeAudioDataToFile(Continuation<? super Unit> continuation) throws Throwable {
        C231211 c231211;
        FileOutputStream fileOutputStream;
        VoiceRecorder voiceRecorder;
        byte[] bArr;
        FileOutputStream fileOutputStream2;
        Ref.IntRef intRef;
        if (continuation instanceof C231211) {
            c231211 = (C231211) continuation;
            int i = c231211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c231211.label = i - Integer.MIN_VALUE;
            } else {
                c231211 = new C231211(continuation);
            }
        }
        Object obj = c231211.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c231211.label;
        FileOutputStream fileOutputStream3 = null;
        try {
            if (i2 == 0) {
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
                    intRef = new Ref.IntRef();
                } catch (IOException e2) {
                    e = e2;
                    Log.e("VoiceRecorder", "写入录音文件异常: " + e.getMessage());
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream3 = fileOutputStream;
                    if (fileOutputStream3 != null) {
                        try {
                            fileOutputStream3.close();
                        } catch (IOException e3) {
                            Log.e("VoiceRecorder", "关闭文件流异常: " + e3.getMessage());
                        }
                    }
                    throw th;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                intRef = (Ref.IntRef) c231211.L$3;
                fileOutputStream2 = (FileOutputStream) c231211.L$2;
                bArr = (byte[]) c231211.L$1;
                voiceRecorder = (VoiceRecorder) c231211.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (IOException e4) {
                    e = e4;
                    Log.e("VoiceRecorder", "写入录音文件异常: " + e.getMessage());
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream3 = fileOutputStream2;
                    if (fileOutputStream3 != null) {
                    }
                    throw th;
                }
            }
            while (voiceRecorder.isRecording && !Thread.currentThread().isInterrupted()) {
                AudioRecord audioRecord = voiceRecorder.audioRecord;
                int i3 = audioRecord != null ? audioRecord.read(bArr, 0, voiceRecorder.bufferSize) : 0;
                if (i3 <= 0) {
                    if (i3 == -3) {
                        break;
                    }
                    if (i3 == -2) {
                        break;
                    }
                } else {
                    fileOutputStream2.write(bArr, 0, i3);
                    intRef.element += i3;
                }
                c231211.L$0 = voiceRecorder;
                c231211.L$1 = bArr;
                c231211.L$2 = fileOutputStream2;
                c231211.L$3 = intRef;
                c231211.label = 1;
                if (YieldKt.yield(c231211) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            fileOutputStream2.flush();
            fileOutputStream2.close();
            Log.d("VoiceRecorder", "writeAudioDataToFile: 录音循环结束，准备更新WAV文件头，totalBytes=" + intRef.element);
            int i4 = intRef.element;
            if (i4 > 0) {
                File file = voiceRecorder.currentRecordFile;
                if (file != null) {
                    voiceRecorder.updateWavHeader(file, i4);
                }
                Log.i("VoiceRecorder", "录音数据写入完成，总字节数: " + intRef.element);
            } else {
                Log.e("VoiceRecorder", "录音数据为空，总字节数: " + intRef.element);
            }
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Nullable
    public final String stopRecording() {
        return stopRecordingInternal(false);
    }

    public final void cancelRecording() {
        if (this.isRecording) {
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
                        file.delete();
                    }
                    System.currentTimeMillis();
                    RecordingListener recordingListener = this.recordingListener;
                    if (recordingListener != null) {
                        recordingListener.onRecordingStop(null, false, false);
                    }
                } catch (Exception e) {
                    String str = "取消录音异常: " + e.getMessage();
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
    }

    public final String stopRecordingInternal(boolean isAutoStop) throws Throwable {
        File file;
        if (!this.isRecording) {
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
            File file2 = this.currentRecordFile;
            String absolutePath = file2 != null ? file2.getAbsolutePath() : null;
            File file3 = this.currentRecordFile;
            if (file3 != null && file3.exists()) {
                File file4 = this.currentRecordFile;
                if ((file4 != null ? file4.length() : 0L) > 0) {
                    z = true;
                }
            }
            if (z && (file = this.currentRecordFile) != null) {
                fixWavHeaderIfNeeded(file);
            }
            System.currentTimeMillis();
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
        } catch (Exception unused) {
        }
    }

    public final void writeWavHeader(FileOutputStream out, int totalAudioLen) throws IOException {
        int i = totalAudioLen + 36;
        out.write(new byte[]{82, 73, 70, 70, (byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255), 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, (byte) 1, 0, -128, 62, 0, 0, (byte) 0, (byte) 125, (byte) 0, (byte) 0, (byte) 2, 0, (byte) 16, 0, 100, 97, 116, 97, (byte) (totalAudioLen & 255), (byte) ((totalAudioLen >> 8) & 255), (byte) ((totalAudioLen >> 16) & 255), (byte) ((totalAudioLen >> 24) & 255)}, 0, 44);
    }

    public final void fixWavHeaderIfNeeded(File file) throws Throwable {
        try {
            int length = (int) file.length();
            if (length <= 44) {
                Log.e("VoiceRecorder", "fixWavHeaderIfNeeded: 文件太小，无法修复: " + length + "bytes");
                return;
            }
            int i = length - 44;
            Log.d("VoiceRecorder", "fixWavHeaderIfNeeded: 开始修复WAV文件头, 文件大小=" + length + "bytes, 音频数据大小=" + i + "bytes");
            RandomAccessFile randomAccessFile = null;
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                int i2 = length - 8;
                try {
                    randomAccessFile2.seek(4L);
                    randomAccessFile2.write(i2 & 255);
                    randomAccessFile2.write((i2 >> 8) & 255);
                    randomAccessFile2.write((i2 >> 16) & 255);
                    randomAccessFile2.write((i2 >> 24) & 255);
                    randomAccessFile2.seek(40L);
                    randomAccessFile2.write(i & 255);
                    randomAccessFile2.write((i >> 8) & 255);
                    randomAccessFile2.write((i >> 16) & 255);
                    randomAccessFile2.write((i >> 24) & 255);
                    randomAccessFile2.getFD().sync();
                    Log.d("VoiceRecorder", "fixWavHeaderIfNeeded: WAV文件头修复成功");
                    try {
                        randomAccessFile2.close();
                    } catch (Exception e) {
                        Log.e("VoiceRecorder", "fixWavHeaderIfNeeded: 关闭RandomAccessFile失败: " + e.getMessage());
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception e2) {
                            Log.e("VoiceRecorder", "fixWavHeaderIfNeeded: 关闭RandomAccessFile失败: " + e2.getMessage());
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            Log.e("VoiceRecorder", "fixWavHeaderIfNeeded: 修复WAV文件头异常: " + e3.getMessage());
        }
    }

    public final void updateWavHeader(File file, int totalAudioLen) throws Throwable {
        StringBuilder sb;
        RandomAccessFile randomAccessFile;
        int i;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "rw");
                i = totalAudioLen + 36;
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            Log.d("VoiceRecorder", "updateWavHeader: 开始更新WAV文件头, totalAudioLen=" + totalAudioLen + ", totalDataLen=" + i);
            randomAccessFile.seek(4L);
            randomAccessFile.write(i & 255);
            randomAccessFile.write((i >> 8) & 255);
            randomAccessFile.write((i >> 16) & 255);
            randomAccessFile.write((i >> 24) & 255);
            randomAccessFile.seek(40L);
            randomAccessFile.write(totalAudioLen & 255);
            randomAccessFile.write((totalAudioLen >> 8) & 255);
            randomAccessFile.write((totalAudioLen >> 16) & 255);
            randomAccessFile.write((totalAudioLen >> 24) & 255);
            randomAccessFile.getFD().sync();
            Log.d("VoiceRecorder", "updateWavHeader: 更新WAV文件头成功, totalAudioLen=" + totalAudioLen + ", totalDataLen=" + i);
            try {
                randomAccessFile.close();
            } catch (Exception e2) {
                e = e2;
                sb = new StringBuilder();
                sb.append("updateWavHeader: 关闭RandomAccessFile失败: ");
                sb.append(e.getMessage());
                Log.e("VoiceRecorder", sb.toString());
            }
        } catch (Exception e3) {
            e = e3;
            randomAccessFile2 = randomAccessFile;
            Log.e("VoiceRecorder", "updateWavHeader: 更新WAV文件头异常: " + e.getMessage());
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (Exception e4) {
                    e = e4;
                    sb = new StringBuilder();
                    sb.append("updateWavHeader: 关闭RandomAccessFile失败: ");
                    sb.append(e.getMessage());
                    Log.e("VoiceRecorder", sb.toString());
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (Exception e5) {
                    Log.e("VoiceRecorder", "updateWavHeader: 关闭RandomAccessFile失败: " + e5.getMessage());
                }
            }
            throw th;
        }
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
}
