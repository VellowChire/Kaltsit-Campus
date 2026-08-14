package com.tmall.campus.ainote.audio;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentManager;
import androidx.media.app.NotificationCompat;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.R$drawable;
import com.tmall.campus.ainote.R$string;
import com.tmall.campus.ainote.api.AINoteRepository;
import com.tmall.campus.ainote.audio.AudioTransService;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.asr.nui.RealtimeASRHelper;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ToastUtils;
import java.util.UUID;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AudioTransService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0087\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012*\u0001\u0006\u0018\u0000 K2\u00020\u0001:\u0001KB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020 2\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0014H\u0002J\b\u0010$\u001a\u00020\"H\u0002J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020'H\u0002J\"\u0010(\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010*\u001a\u00020\u001eH\u0002J\n\u0010+\u001a\u0004\u0018\u00010,H\u0002J\b\u0010-\u001a\u00020\u001eH\u0002J\b\u0010.\u001a\u00020\u001eH\u0002J\"\u0010/\u001a\u00020\u001e2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000fH\u0002J\u0012\u00100\u001a\u00020\u001e2\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0002J\b\u00101\u001a\u00020\u001eH\u0002J\u0012\u00102\u001a\u00020\u001e2\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0002J\u0014\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u00107\u001a\u00020\u001eH\u0016J\b\u00108\u001a\u00020\u001eH\u0016J\"\u00109\u001a\u00020:2\b\u00105\u001a\u0004\u0018\u0001062\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:H\u0016J\b\u0010=\u001a\u00020\u001eH\u0002J\b\u0010>\u001a\u00020\u001eH\u0002J\b\u0010?\u001a\u00020\u001eH\u0002J\b\u0010@\u001a\u00020\u001eH\u0002J\u0010\u0010A\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\rH\u0002J\b\u0010B\u001a\u00020\u001eH\u0002J\b\u0010C\u001a\u00020\u001eH\u0002J\u0012\u0010D\u001a\u00020\u001e2\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0002J\u001a\u0010E\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020\u00142\b\b\u0002\u0010G\u001a\u00020\u000fH\u0002J\u0018\u0010H\u001a\u00020\u001e2\u0006\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\u0014H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006L"}, m86443d2 = {"Lcom/tmall/campus/ainote/audio/AudioTransService;", "Landroid/app/Service;", "()V", "asrHelper", "Lcom/tmall/campus/asr/nui/RealtimeASRHelper;", "asrListener", "com/tmall/campus/ainote/audio/AudioTransService$asrListener$1", "Lcom/tmall/campus/ainote/audio/AudioTransService$asrListener$1;", "audioFocusChangeListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "audioFocusRequest", "Landroid/media/AudioFocusRequest;", "currentSentenceId", "", "currentSentenceTimestampMs", "", "durationGuardJob", "Lkotlinx/coroutines/Job;", "groupName", "hasWarnedRemainingSec", "", "mediaSession", "Landroid/support/v4/media/session/MediaSessionCompat;", "meetingJoinUrl", "noteId", "notificationJob", "pausedByAudioFocus", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "abandonAudioFocus", "", "buildNotification", "Landroid/app/Notification;", "buildPauseResumeAction", "Landroidx/core/app/NotificationCompat$Action;", "isPaused", "buildStopAction", "computeRecordedDurationMs", "state", "Lcom/tmall/campus/ainote/audio/AudioTransState;", "endTransTaskAsync", "audioDurationMs", "ensureNotificationChannel", "getAppIconBitmap", "Landroid/graphics/Bitmap;", "handlePause", "handleResume", "handleStart", "handleStop", "initMediaSession", "observeStateForNotification", "onBind", "Landroid/os/IBinder;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "onCreate", MessageID.onDestroy, "onStartCommand", "", "flags", "startId", "registerLogoutInterceptor", "releaseMediaSession", "requestAudioFocus", "startDurationGuard", "startStreamingAsr", "stopDurationGuard", "stopStreamingAsr", "updateMediaMetadata", "updatePlaybackState", "isPlaying", "positionMs", "upsertSegment", "text", "isFinal", "Companion", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAudioTransService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioTransService.kt\ncom/tmall/campus/ainote/audio/AudioTransService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,744:1\n1#2:745\n89#3,6:746\n*S KotlinDebug\n*F\n+ 1 AudioTransService.kt\ncom/tmall/campus/ainote/audio/AudioTransService\n*L\n641#1:746,6\n*E\n"})
public final class AudioTransService extends Service {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final long MAX_RECORD_DURATION_MS = ConfigUtils.readLongConfig("note_audio_duration_limit", 14400000);

    @Nullable
    public RealtimeASRHelper asrHelper;

    @Nullable
    public AudioFocusRequest audioFocusRequest;

    @Nullable
    public volatile String currentSentenceId;
    public volatile long currentSentenceTimestampMs;

    @Nullable
    public Job durationGuardJob;

    @Nullable
    public String groupName;
    public boolean hasWarnedRemainingSec;

    @Nullable
    public MediaSessionCompat mediaSession;

    @Nullable
    public String meetingJoinUrl;

    @Nullable
    public Job notificationJob;
    public volatile boolean pausedByAudioFocus;
    public long noteId = -1;

    @NotNull
    public final CoroutineScope serviceScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getMain().getImmediate()));

    @NotNull
    public final AudioManager.OnAudioFocusChangeListener audioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.tmall.campus.ainote.audio.AudioTransService$$ExternalSyntheticLambda0
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i) {
            AudioTransService.audioFocusChangeListener$lambda$0(this.f$0, i);
        }
    };

    @NotNull
    public final AudioTransService$asrListener$1 asrListener = new RealtimeASRHelper.Listener() { // from class: com.tmall.campus.ainote.audio.AudioTransService$asrListener$1
        @Override // com.tmall.campus.asr.nui.RealtimeASRHelper.Listener
        public void onStarted(@NotNull String taskId) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Logger.d$default(Logger.INSTANCE, "AudioTransService", "asr started, taskId=" + taskId, null, 4, null);
        }

        @Override // com.tmall.campus.asr.nui.RealtimeASRHelper.Listener
        public void onPartialResult(@NotNull String text, @NotNull String rawResponse) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
            Logger.d$default(Logger.INSTANCE, "AudioTransService", "asr partial result: " + text, null, 4, null);
            if (text.length() == 0) {
                return;
            }
            this.this$0.upsertSegment(text, false);
        }

        @Override // com.tmall.campus.asr.nui.RealtimeASRHelper.Listener
        public void onSentenceEnd(@NotNull String text, @NotNull String rawResponse) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
            Log.d("AudioTransService", "onSentenceEnd: text: " + text + ", rawResponse: " + rawResponse);
            if (text.length() > 0) {
                this.this$0.upsertSegment(text, true);
            }
            this.this$0.currentSentenceId = null;
        }

        @Override // com.tmall.campus.asr.nui.RealtimeASRHelper.Listener
        public void onCompleted() {
            Logger.d$default(Logger.INSTANCE, "AudioTransService", "asr completed", null, 4, null);
        }

        @Override // com.tmall.campus.asr.nui.RealtimeASRHelper.Listener
        public void onError(int code, @Nullable String message) {
            Logger.e$default(Logger.INSTANCE, "AudioTransService", "asr error code=" + code + " message=" + message, null, 4, null);
            AudioTransService.Companion companion = AudioTransService.INSTANCE;
            AudioTransService audioTransService = this.this$0;
            companion.stop(audioTransService, audioTransService.groupName);
        }
    };

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        return null;
    }

    /* JADX INFO: compiled from: AudioTransService.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0019\u001a\u00020\u0004J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ(\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u000bJ\u0018\u0010#\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/ainote/audio/AudioTransService$Companion;", "", "()V", "ACTION_PAUSE", "", "ACTION_RESUME", "ACTION_START", "ACTION_STOP", "CHANNEL_ID", "CUSTOM_ACTION_TERMINATE", "DURATION_CHECK_INTERVAL_MS", "", "EXTRA_GROUP_NAME", "EXTRA_MEETING_URL", "EXTRA_NOTE_ID", "INVALID_NOTE_ID", "MAX_RECORD_DURATION_MS", "NOTIFICATION_ID", "", "REQ_CODE_CONTENT", "REQ_CODE_PAUSE", "REQ_CODE_RESUME", "REQ_CODE_STOP", "TAG", "WARNING_BEFORE_END_MS", "formatDurationLimit", "pause", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "resume", "start", "groupName", "meetingJoinUrl", "noteId", DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX, "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final String formatDurationLimit() {
            long j = 60;
            long j2 = (AudioTransService.MAX_RECORD_DURATION_MS / ((long) 1000)) / j;
            long j3 = j2 / j;
            long j4 = j2 % j;
            StringBuilder sb = new StringBuilder();
            if (j3 > 0) {
                sb.append(j3 + "小时");
            }
            if (j4 > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(j4);
                sb2.append((char) 20998);
                sb.append(sb2.toString());
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final void start(@NotNull Context context, @Nullable String groupName, @NotNull String meetingJoinUrl, long noteId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(meetingJoinUrl, "meetingJoinUrl");
            Intent intent = new Intent(context, (Class<?>) AudioTransService.class);
            intent.setAction("com.tmall.campus.ainote.audio.action.START");
            intent.putExtra("group_name", groupName);
            intent.putExtra("meeting_join_url", meetingJoinUrl);
            intent.putExtra("note_id", noteId);
            ContextCompat.startForegroundService(context, intent);
        }

        public final void stop(@NotNull Context context, @Nullable String groupName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AudioTransService.class);
            intent.setAction("com.tmall.campus.ainote.audio.action.STOP");
            intent.putExtra("group_name", groupName);
            context.startService(intent);
        }

        public final void pause(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AudioTransService.class);
            intent.setAction("com.tmall.campus.ainote.audio.action.PAUSE");
            context.startService(intent);
        }

        public final void resume(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AudioTransService.class);
            intent.setAction("com.tmall.campus.ainote.audio.action.RESUME");
            context.startService(intent);
        }
    }

    public static final void audioFocusChangeListener$lambda$0(AudioTransService this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i == -2 || i == -1) {
            AudioTransState value = AudioTransRepository.INSTANCE.getState().getValue();
            if (!value.getIsRecording() || value.getIsPaused()) {
                return;
            }
            Logger.i$default(Logger.INSTANCE, "AudioTransService", "audio focus lost (" + i + "), auto pause", null, 4, null);
            this$0.pausedByAudioFocus = true;
            this$0.handlePause();
            return;
        }
        if (i == 1 && this$0.pausedByAudioFocus) {
            Logger.i$default(Logger.INSTANCE, "AudioTransService", "audio focus regained, auto resume", null, 4, null);
            this$0.pausedByAudioFocus = false;
            this$0.handleResume();
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ensureNotificationChannel();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -592830955:
                    if (action.equals("com.tmall.campus.ainote.audio.action.RESUME")) {
                        handleResume();
                        return 2;
                    }
                    break;
                case 741325802:
                    if (action.equals("com.tmall.campus.ainote.audio.action.STOP")) {
                        handleStop(intent.getStringExtra("group_name"));
                        return 2;
                    }
                    break;
                case 1502932718:
                    if (action.equals("com.tmall.campus.ainote.audio.action.PAUSE")) {
                        handlePause();
                        return 2;
                    }
                    break;
                case 1506250074:
                    if (action.equals("com.tmall.campus.ainote.audio.action.START")) {
                        String stringExtra = intent.getStringExtra("group_name");
                        String stringExtra2 = intent.getStringExtra("meeting_join_url");
                        if (stringExtra2 == null) {
                            stringExtra2 = "";
                        }
                        handleStart(stringExtra, stringExtra2, intent.getLongExtra("note_id", -1L));
                        return 2;
                    }
                    break;
            }
        }
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("unknown action: ");
        sb.append(intent != null ? intent.getAction() : null);
        Logger.w$default(logger, "AudioTransService", sb.toString(), null, 4, null);
        return 2;
    }

    @Override // android.app.Service
    public void onDestroy() {
        Logger.d$default(Logger.INSTANCE, "AudioTransService", MessageID.onDestroy, null, 4, null);
        stopDurationGuard();
        abandonAudioFocus();
        releaseMediaSession();
        CoroutineScopeKt.cancel$default(this.serviceScope, null, 1, null);
        super.onDestroy();
    }

    public final void handleStart(final String groupName, String meetingJoinUrl, long noteId) {
        initMediaSession();
        startForeground(19022, buildNotification(groupName));
        AudioTransRepository audioTransRepository = AudioTransRepository.INSTANCE;
        if (audioTransRepository.isSessionActive()) {
            Logger.d$default(Logger.INSTANCE, "AudioTransService", "session already active, skip restart", null, 4, null);
            return;
        }
        if (meetingJoinUrl.length() == 0 || noteId == -1) {
            Logger.e$default(Logger.INSTANCE, "AudioTransService", "handleStart aborted: meetingJoinUrl empty or invalid noteId=" + noteId, null, 4, null);
            stopForeground(true);
            stopSelf();
            return;
        }
        audioTransRepository.reset();
        audioTransRepository.updateState(new Function1<AudioTransState, AudioTransState>() { // from class: com.tmall.campus.ainote.audio.AudioTransService.handleStart.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final AudioTransState invoke(@NotNull AudioTransState it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.copy((MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 1) != 0 ? it.isRecording : true, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 2) != 0 ? it.isPaused : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 4) != 0 ? it.isStopping : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 8) != 0 ? it.startTimeMs : SystemClock.elapsedRealtime(), (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 16) != 0 ? it.pausedElapsedMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 32) != 0 ? it.groupName : groupName, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 64) != 0 ? it.completedNoteId : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 128) != 0 ? it.pendingEndTask : null);
            }
        });
        this.meetingJoinUrl = meetingJoinUrl;
        this.noteId = noteId;
        this.groupName = groupName;
        requestAudioFocus();
        updateMediaMetadata(groupName);
        updatePlaybackState$default(this, true, 0L, 2, null);
        startStreamingAsr(meetingJoinUrl);
        AudioTransFloatingWindow audioTransFloatingWindow = AudioTransFloatingWindow.INSTANCE;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        audioTransFloatingWindow.attach(application);
        ToastUtils.showToast$default(Resource.getString(R$string.audio_trans_use_tip, INSTANCE.formatDurationLimit()), 0, 2, null);
        startDurationGuard();
        observeStateForNotification(groupName);
        registerLogoutInterceptor();
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransService$observeStateForNotification$1 */
    /* JADX INFO: compiled from: AudioTransService.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransService$observeStateForNotification$1", m86453f = "AudioTransService.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $groupName;
        int label;
        final /* synthetic */ AudioTransService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211861(String str, AudioTransService audioTransService, Continuation<? super C211861> continuation) {
            super(2, continuation);
            this.$groupName = str;
            this.this$0 = audioTransService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211861(this.$groupName, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                StateFlow<AudioTransState> state = AudioTransRepository.INSTANCE.getState();
                final String str = this.$groupName;
                final AudioTransService audioTransService = this.this$0;
                FlowCollector<? super AudioTransState> flowCollector = new FlowCollector() { // from class: com.tmall.campus.ainote.audio.AudioTransService.observeStateForNotification.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AudioTransState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull AudioTransState audioTransState, @NotNull Continuation<? super Unit> continuation) {
                        if (!audioTransState.getIsRecording()) {
                            return Unit.INSTANCE;
                        }
                        String groupName = audioTransState.getGroupName();
                        if (groupName == null) {
                            groupName = str;
                        }
                        Notification notificationBuildNotification = audioTransService.buildNotification(groupName);
                        Ref.BooleanRef booleanRef2 = booleanRef;
                        if (!booleanRef2.element) {
                            audioTransService.updateMediaMetadata(groupName);
                            Object systemService = audioTransService.getSystemService(RemoteMessageConst.NOTIFICATION);
                            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                            ((NotificationManager) systemService).notify(19022, notificationBuildNotification);
                            return Unit.INSTANCE;
                        }
                        booleanRef2.element = false;
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (state.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void observeStateForNotification(String groupName) {
        Job job = this.notificationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.notificationJob = BuildersKt__Builders_commonKt.launch$default(this.serviceScope, null, null, new C211861(groupName, this, null), 3, null);
    }

    public final void handleStop(String groupName) {
        AudioTransRepository audioTransRepository = AudioTransRepository.INSTANCE;
        PendingEndTask pendingEndTask = audioTransRepository.getState().getValue().getPendingEndTask();
        if (pendingEndTask != null) {
            audioTransRepository.updateState(new Function1<AudioTransState, AudioTransState>() { // from class: com.tmall.campus.ainote.audio.AudioTransService.handleStop.1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final AudioTransState invoke(@NotNull AudioTransState it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.copy((MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 1) != 0 ? it.isRecording : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 2) != 0 ? it.isPaused : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 4) != 0 ? it.isStopping : true, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 8) != 0 ? it.startTimeMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 16) != 0 ? it.pausedElapsedMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 32) != 0 ? it.groupName : null, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 64) != 0 ? it.completedNoteId : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 128) != 0 ? it.pendingEndTask : null);
                }
            });
            endTransTaskAsync(pendingEndTask.getNoteId(), pendingEndTask.getAudioDurationMs(), pendingEndTask.getGroupName());
            stopSelf();
            return;
        }
        long jComputeRecordedDurationMs = computeRecordedDurationMs(audioTransRepository.getState().getValue());
        AudioTransFloatingWindow.INSTANCE.detach();
        UserCenter.INSTANCE.setLogoutInterceptor(null);
        Job job = this.notificationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.notificationJob = null;
        stopDurationGuard();
        abandonAudioFocus();
        releaseMediaSession();
        stopStreamingAsr();
        audioTransRepository.updateState(new Function1<AudioTransState, AudioTransState>() { // from class: com.tmall.campus.ainote.audio.AudioTransService.handleStop.2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final AudioTransState invoke(@NotNull AudioTransState it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.copy((MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 1) != 0 ? it.isRecording : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 2) != 0 ? it.isPaused : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 4) != 0 ? it.isStopping : true, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 8) != 0 ? it.startTimeMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 16) != 0 ? it.pausedElapsedMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 32) != 0 ? it.groupName : null, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 64) != 0 ? it.completedNoteId : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 128) != 0 ? it.pendingEndTask : null);
            }
        });
        endTransTaskAsync(this.noteId, jComputeRecordedDurationMs, groupName);
        this.meetingJoinUrl = null;
        this.noteId = -1L;
        this.groupName = null;
        stopForeground(true);
        stopSelf();
    }

    public final long computeRecordedDurationMs(AudioTransState state) {
        if (state.getIsPaused()) {
            return RangesKt___RangesKt.coerceAtLeast(state.getPausedElapsedMs(), 0L);
        }
        if (!state.getIsRecording() || state.getStartTimeMs() <= 0) {
            return 0L;
        }
        return RangesKt___RangesKt.coerceAtLeast(SystemClock.elapsedRealtime() - state.getStartTimeMs(), 0L);
    }

    public final void endTransTaskAsync(long noteId, long audioDurationMs, String groupName) {
        if (noteId != -1) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new C211801(noteId, audioDurationMs, groupName, null), 2, null);
        } else {
            Logger.w$default(Logger.INSTANCE, "AudioTransService", "endTransTaskAsync skip: invalid noteId", null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransService$endTransTaskAsync$1 */
    /* JADX INFO: compiled from: AudioTransService.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransService$endTransTaskAsync$1", m86453f = "AudioTransService.kt", m86454i = {0, 0, 1, 1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PTS_SYNCED_SEI_NOTIFICATION}, m86456m = "invokeSuspend", m86457n = {"maxRetry", "attempt", "maxRetry", "attempt"}, m86458s = {"I$0", "I$1", "I$0", "I$1"})
    public static final class C211801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $audioDurationMs;
        final /* synthetic */ String $groupName;
        final /* synthetic */ long $noteId;
        int I$0;
        int I$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211801(long j, long j2, String str, Continuation<? super C211801> continuation) {
            super(2, continuation);
            this.$noteId = j;
            this.$audioDurationMs = j2;
            this.$groupName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211801(this.$noteId, this.$audioDurationMs, this.$groupName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(7:45|51|17|18|55|19|(1:21)(9:22|23|(1:25)(1:26)|27|(2:31|32)|33|(2:40|(1:42))|43|(4:46|(1:48)|49|50)(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00c8, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00c9, code lost:
        
            r2 = r16;
            r1 = r17;
         */
        /* JADX WARN: Removed duplicated region for block: B:21:0x005b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x008e A[Catch: Exception -> 0x0038, TryCatch #1 {Exception -> 0x0038, blocks: (B:23:0x0060, B:25:0x008e, B:27:0x0098, B:29:0x00b0, B:31:0x00b6, B:12:0x0032), top: B:53:0x0032 }] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0111  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0125  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0129  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x010f -> B:43:0x0122). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x011f -> B:43:0x0122). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            Exception e;
            Object objEndAudioTransTask;
            BaseResponse baseResponse;
            int i7;
            int i8;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i9 = this.label;
            if (i9 == 0) {
                ResultKt.throwOnFailure(obj);
                i = 3;
                i2 = 1;
                AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
                long j = this.$noteId;
                long j2 = this.$audioDurationMs;
                String str = this.$groupName;
                this.I$0 = i;
                this.I$1 = i2;
                this.label = 1;
                i7 = i;
                i8 = i2;
                objEndAudioTransTask = aINoteRepository.endAudioTransTask(j, j2, str, this);
                if (objEndAudioTransTask != coroutine_suspended) {
                }
            } else if (i9 == 1) {
                i4 = this.I$1;
                i3 = this.I$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    objEndAudioTransTask = obj;
                } catch (Exception e2) {
                    e = e2;
                    Logger.e$default(Logger.INSTANCE, "AudioTransService", "endAudioTransTask failed, noteId=" + this.$noteId + ", durationMs=" + this.$audioDurationMs + ", attempt=" + i4 + ", msg=" + e.getMessage(), null, 4, null);
                    i5 = i4;
                    i6 = i3;
                    if (i5 < i6) {
                    }
                    i = i6;
                    if (i5 != i) {
                    }
                }
                baseResponse = (BaseResponse) objEndAudioTransTask;
                Logger logger = Logger.INSTANCE;
                StringBuilder sb = new StringBuilder();
                sb.append("endAudioTransTask done, noteId=");
                sb.append(this.$noteId);
                sb.append(", durationMs=");
                sb.append(this.$audioDurationMs);
                sb.append(", groupName=");
                sb.append(this.$groupName);
                sb.append(", success=");
                sb.append(baseResponse == null ? Boxing.boxBoolean(baseResponse.getIsSuccessful()) : null);
                sb.append(", attempt=");
                sb.append(i4);
                Logger.i$default(logger, "AudioTransService", sb.toString(), null, 4, null);
                if (baseResponse != null) {
                    AudioTransRepository audioTransRepository = AudioTransRepository.INSTANCE;
                    final long j3 = this.$noteId;
                    audioTransRepository.updateState(new Function1<AudioTransState, AudioTransState>() { // from class: com.tmall.campus.ainote.audio.AudioTransService.endTransTaskAsync.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final AudioTransState invoke(@NotNull AudioTransState it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return it.copy((MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 1) != 0 ? it.isRecording : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 2) != 0 ? it.isPaused : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 4) != 0 ? it.isStopping : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 8) != 0 ? it.startTimeMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 16) != 0 ? it.pausedElapsedMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 32) != 0 ? it.groupName : null, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 64) != 0 ? it.completedNoteId : j3, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 128) != 0 ? it.pendingEndTask : null);
                        }
                    });
                    return Unit.INSTANCE;
                }
                i5 = i4;
                i6 = i3;
                if (i5 < i6) {
                }
                i = i6;
                if (i5 != i) {
                }
            } else {
                if (i9 != 2) {
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                i5 = this.I$1;
                i6 = this.I$0;
                ResultKt.throwOnFailure(obj);
                i = i6;
                if (i5 != i) {
                    i2 = i5 + 1;
                    try {
                    } catch (Exception e3) {
                        e = e3;
                        i7 = i;
                        i8 = i2;
                    }
                    AINoteRepository aINoteRepository2 = AINoteRepository.INSTANCE;
                    long j4 = this.$noteId;
                    long j22 = this.$audioDurationMs;
                    String str2 = this.$groupName;
                    this.I$0 = i;
                    this.I$1 = i2;
                    this.label = 1;
                    i7 = i;
                    i8 = i2;
                    objEndAudioTransTask = aINoteRepository2.endAudioTransTask(j4, j22, str2, this);
                    if (objEndAudioTransTask != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i3 = i7;
                    i4 = i8;
                    baseResponse = (BaseResponse) objEndAudioTransTask;
                    Logger logger2 = Logger.INSTANCE;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("endAudioTransTask done, noteId=");
                    sb2.append(this.$noteId);
                    sb2.append(", durationMs=");
                    sb2.append(this.$audioDurationMs);
                    sb2.append(", groupName=");
                    sb2.append(this.$groupName);
                    sb2.append(", success=");
                    sb2.append(baseResponse == null ? Boxing.boxBoolean(baseResponse.getIsSuccessful()) : null);
                    sb2.append(", attempt=");
                    sb2.append(i4);
                    Logger.i$default(logger2, "AudioTransService", sb2.toString(), null, 4, null);
                    if (baseResponse != null && baseResponse.getIsSuccessful()) {
                        AudioTransRepository audioTransRepository2 = AudioTransRepository.INSTANCE;
                        final long j32 = this.$noteId;
                        audioTransRepository2.updateState(new Function1<AudioTransState, AudioTransState>() { // from class: com.tmall.campus.ainote.audio.AudioTransService.endTransTaskAsync.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final AudioTransState invoke(@NotNull AudioTransState it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                return it.copy((MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 1) != 0 ? it.isRecording : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 2) != 0 ? it.isPaused : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 4) != 0 ? it.isStopping : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 8) != 0 ? it.startTimeMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 16) != 0 ? it.pausedElapsedMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 32) != 0 ? it.groupName : null, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 64) != 0 ? it.completedNoteId : j32, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 128) != 0 ? it.pendingEndTask : null);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                    i5 = i4;
                    i6 = i3;
                    if (i5 < i6) {
                        this.I$0 = i6;
                        this.I$1 = i5;
                        this.label = 2;
                        if (DelayKt.delay(((long) i5) * 1000, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    i = i6;
                    if (i5 != i) {
                        final PendingEndTask pendingEndTask = new PendingEndTask(this.$noteId, this.$audioDurationMs, this.$groupName);
                        AudioTransRepository.INSTANCE.updateState(new Function1<AudioTransState, AudioTransState>() { // from class: com.tmall.campus.ainote.audio.AudioTransService.endTransTaskAsync.1.2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final AudioTransState invoke(@NotNull AudioTransState it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                return it.copy((MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 1) != 0 ? it.isRecording : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 2) != 0 ? it.isPaused : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 4) != 0 ? it.isStopping : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 8) != 0 ? it.startTimeMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 16) != 0 ? it.pausedElapsedMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 32) != 0 ? it.groupName : null, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 64) != 0 ? it.completedNoteId : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 128) != 0 ? it.pendingEndTask : pendingEndTask);
                            }
                        });
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(null);
                        this.label = 3;
                        if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransService$endTransTaskAsync$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: AudioTransService.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransService$endTransTaskAsync$1$3", m86453f = "AudioTransService.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass3(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ToastUtils.showToast$default(Resource.getString(R$string.audio_trans_end_task_failed), 0, 2, null);
                return Unit.INSTANCE;
            }
        }
    }

    public final void handlePause() {
        AudioTransRepository audioTransRepository = AudioTransRepository.INSTANCE;
        AudioTransState value = audioTransRepository.getState().getValue();
        if (!value.getIsRecording() || value.getIsPaused()) {
            Logger.d$default(Logger.INSTANCE, "AudioTransService", "handlePause skip, state=" + value, null, 4, null);
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - value.getStartTimeMs();
        RealtimeASRHelper realtimeASRHelper = this.asrHelper;
        if (realtimeASRHelper != null) {
            realtimeASRHelper.stop();
        }
        audioTransRepository.updateState(new Function1<AudioTransState, AudioTransState>() { // from class: com.tmall.campus.ainote.audio.AudioTransService.handlePause.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final AudioTransState invoke(@NotNull AudioTransState it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.copy((MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 1) != 0 ? it.isRecording : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 2) != 0 ? it.isPaused : true, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 4) != 0 ? it.isStopping : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 8) != 0 ? it.startTimeMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 16) != 0 ? it.pausedElapsedMs : jElapsedRealtime, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 32) != 0 ? it.groupName : null, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 64) != 0 ? it.completedNoteId : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 128) != 0 ? it.pendingEndTask : null);
            }
        });
        updatePlaybackState(false, jElapsedRealtime);
    }

    public final void handleResume() {
        AudioTransRepository audioTransRepository = AudioTransRepository.INSTANCE;
        AudioTransState value = audioTransRepository.getState().getValue();
        if (!value.getIsRecording() || !value.getIsPaused()) {
            Logger.d$default(Logger.INSTANCE, "AudioTransService", "handleResume skip, state=" + value, null, 4, null);
            return;
        }
        this.pausedByAudioFocus = false;
        RealtimeASRHelper realtimeASRHelper = this.asrHelper;
        if (realtimeASRHelper == null) {
            Logger.e$default(Logger.INSTANCE, "AudioTransService", "handleResume aborted: asrHelper is null", null, 4, null);
            handleStop(this.groupName);
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - value.getPausedElapsedMs();
        audioTransRepository.updateState(new Function1<AudioTransState, AudioTransState>() { // from class: com.tmall.campus.ainote.audio.AudioTransService.handleResume.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final AudioTransState invoke(@NotNull AudioTransState it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.copy((MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 1) != 0 ? it.isRecording : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 2) != 0 ? it.isPaused : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 4) != 0 ? it.isStopping : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 8) != 0 ? it.startTimeMs : jElapsedRealtime, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 16) != 0 ? it.pausedElapsedMs : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 32) != 0 ? it.groupName : null, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 64) != 0 ? it.completedNoteId : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED & 128) != 0 ? it.pendingEndTask : null);
            }
        });
        updatePlaybackState(true, value.getPausedElapsedMs());
        if (realtimeASRHelper.start()) {
            return;
        }
        Logger.e$default(Logger.INSTANCE, "AudioTransService", "asrHelper.start failed on resume", null, 4, null);
        handleStop(this.groupName);
    }

    public final void startStreamingAsr(String meetingJoinUrl) {
        RealtimeASRHelper realtimeASRHelper = new RealtimeASRHelper(this);
        this.asrHelper = realtimeASRHelper;
        realtimeASRHelper.setListener(this.asrListener);
        if (!realtimeASRHelper.init(new RealtimeASRHelper.Config(meetingJoinUrl, 0, null, false, false, 30, null))) {
            Logger.e$default(Logger.INSTANCE, "AudioTransService", "RealtimeASRHelper init failed", null, 4, null);
            this.asrHelper = null;
            handleStop(this.groupName);
        } else {
            if (realtimeASRHelper.start()) {
                return;
            }
            Logger.e$default(Logger.INSTANCE, "AudioTransService", "RealtimeASRHelper start failed", null, 4, null);
            realtimeASRHelper.release();
            this.asrHelper = null;
            handleStop(this.groupName);
        }
    }

    public final void stopStreamingAsr() {
        RealtimeASRHelper realtimeASRHelper = this.asrHelper;
        if (realtimeASRHelper != null) {
            realtimeASRHelper.setListener(null);
            realtimeASRHelper.stop();
            realtimeASRHelper.release();
        }
        this.asrHelper = null;
        this.currentSentenceId = null;
    }

    public final void startDurationGuard() {
        Job job = this.durationGuardJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.hasWarnedRemainingSec = false;
        this.durationGuardJob = BuildersKt__Builders_commonKt.launch$default(this.serviceScope, null, null, new C211881(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransService$startDurationGuard$1 */
    /* JADX INFO: compiled from: AudioTransService.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransService$startDurationGuard$1", m86453f = "AudioTransService.kt", m86454i = {0}, m86455l = {467}, m86456m = "invokeSuspend", m86457n = {"$this$launch"}, m86458s = {"L$0"})
    public static final class C211881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C211881(Continuation<? super C211881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C211881 c211881 = AudioTransService.this.new C211881(continuation);
            c211881.L$0 = obj;
            return c211881;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (CoroutineScopeKt.isActive(coroutineScope)) {
                AudioTransState value = AudioTransRepository.INSTANCE.getState().getValue();
                if (value.getIsRecording() && !value.getIsPaused()) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - value.getStartTimeMs();
                    if (!AudioTransService.this.hasWarnedRemainingSec && jElapsedRealtime >= AudioTransService.MAX_RECORD_DURATION_MS - 60000) {
                        AudioTransService.this.hasWarnedRemainingSec = true;
                        ToastUtils.showToast$default(Resource.getString(R$string.audio_trans_time_remaining_tip), 0, 2, null);
                    }
                    if (jElapsedRealtime >= AudioTransService.MAX_RECORD_DURATION_MS) {
                        Logger.i$default(Logger.INSTANCE, "AudioTransService", "max record duration reached, auto stop", null, 4, null);
                        AudioTransService audioTransService = AudioTransService.this;
                        audioTransService.handleStop(audioTransService.groupName);
                        return Unit.INSTANCE;
                    }
                }
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void stopDurationGuard() {
        Job job = this.durationGuardJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.durationGuardJob = null;
        this.hasWarnedRemainingSec = false;
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransService$registerLogoutInterceptor$1 */
    /* JADX INFO: compiled from: AudioTransService.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransService$registerLogoutInterceptor$1", m86453f = "AudioTransService.kt", m86454i = {0}, m86455l = {483}, m86456m = "invokeSuspend", m86457n = {"activity"}, m86458s = {"L$0"})
    public static final class C211871 extends SuspendLambda implements Function2<AppCompatActivity, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C211871(Continuation<? super C211871> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C211871 c211871 = new C211871(continuation);
            c211871.L$0 = obj;
            return c211871;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@Nullable AppCompatActivity appCompatActivity, @Nullable Continuation<? super Boolean> continuation) {
            return ((C211871) create(appCompatActivity, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean zBooleanValue = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final AppCompatActivity appCompatActivity = (AppCompatActivity) this.L$0;
                if (AudioTransRepository.INSTANCE.isSessionActive() && appCompatActivity != null) {
                    this.L$0 = appCompatActivity;
                    this.label = 1;
                    final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                    NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(com.tmall.campus.p1499ui.R$string.user_confirm_title), Resource.getString(R$string.audio_trans_logout_content), Resource.getString(R$string.audio_trans_logout_confirm), Resource.getString(R$string.audio_trans_logout_cancel));
                    normalConfirmDialogNewInstance.setContentGravity(GravityCompat.START);
                    ConfirmDialog onDismissListener = normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ainote.audio.AudioTransService$registerLogoutInterceptor$1$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            invoke(bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean z) {
                            if (!z) {
                                AudioTransService.INSTANCE.stop(appCompatActivity, AudioTransRepository.INSTANCE.getState().getValue().getGroupName());
                            }
                            Continuation<Boolean> continuation = safeContinuation;
                            Result.Companion companion = Result.INSTANCE;
                            continuation.resumeWith(Result.m87511constructorimpl(Boolean.valueOf(!z)));
                        }
                    });
                    FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    onDismissListener.show(supportFragmentManager, "LogoutRecordingIntercept");
                    obj = safeContinuation.getOrThrow();
                    if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(zBooleanValue);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
            return Boxing.boxBoolean(zBooleanValue);
        }
    }

    public final void registerLogoutInterceptor() {
        UserCenter.INSTANCE.setLogoutInterceptor(new C211871(null));
    }

    public final void upsertSegment(String text, boolean isFinal) {
        String string = this.currentSentenceId;
        if (string == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.currentSentenceId = string;
            this.currentSentenceTimestampMs = RangesKt___RangesKt.coerceAtLeast(SystemClock.elapsedRealtime() - AudioTransRepository.INSTANCE.getState().getValue().getStartTimeMs(), 0L);
        }
        AudioTransRepository.INSTANCE.upsertSegment(new TranscriptSegment(string, text, this.currentSentenceTimestampMs, isFinal));
        if (isFinal) {
            this.currentSentenceId = null;
        }
    }

    public final void requestAudioFocus() {
        Object systemService = getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(1).build()).setOnAudioFocusChangeListener(this.audioFocusChangeListener).build();
        this.audioFocusRequest = audioFocusRequestBuild;
        ((AudioManager) systemService).requestAudioFocus(audioFocusRequestBuild);
    }

    public final void abandonAudioFocus() {
        AudioFocusRequest audioFocusRequest = this.audioFocusRequest;
        if (audioFocusRequest != null) {
            Object systemService = getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).abandonAudioFocusRequest(audioFocusRequest);
        }
        this.audioFocusRequest = null;
        this.pausedByAudioFocus = false;
    }

    public final void initMediaSession() {
        if (this.mediaSession != null) {
            return;
        }
        MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(this, "AudioTransService");
        mediaSessionCompat.setCallback(new MediaSessionCompat.Callback() { // from class: com.tmall.campus.ainote.audio.AudioTransService$initMediaSession$1$1
            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public void onPlay() {
                this.this$0.handleResume();
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public void onPause() {
                this.this$0.handlePause();
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public void onStop() {
                AudioTransService audioTransService = this.this$0;
                audioTransService.handleStop(audioTransService.groupName);
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public void onCustomAction(@Nullable String action, @Nullable Bundle extras) {
                if (Intrinsics.areEqual(action, "com.tmall.campus.ainote.audio.action.TERMINATE")) {
                    AudioTransService audioTransService = this.this$0;
                    audioTransService.handleStop(audioTransService.groupName);
                }
            }
        });
        mediaSessionCompat.setActive(true);
        this.mediaSession = mediaSessionCompat;
    }

    public final void updateMediaMetadata(String groupName) {
        MediaSessionCompat mediaSessionCompat = this.mediaSession;
        if (mediaSessionCompat == null) {
            return;
        }
        MediaMetadataCompat.Builder builderPutString = new MediaMetadataCompat.Builder().putString(MediaMetadataCompat.METADATA_KEY_TITLE, Resource.getString(R$string.audio_trans_notification_title));
        if (groupName == null) {
            groupName = Resource.getString(R$string.audio_trans_notification_recording);
        }
        mediaSessionCompat.setMetadata(builderPutString.putString(MediaMetadataCompat.METADATA_KEY_ARTIST, groupName).putLong(MediaMetadataCompat.METADATA_KEY_DURATION, MAX_RECORD_DURATION_MS).build());
    }

    public static /* synthetic */ void updatePlaybackState$default(AudioTransService audioTransService, boolean z, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        audioTransService.updatePlaybackState(z, j);
    }

    public final void updatePlaybackState(boolean isPlaying, long positionMs) {
        MediaSessionCompat mediaSessionCompat = this.mediaSession;
        if (mediaSessionCompat == null) {
            return;
        }
        int i = isPlaying ? 3 : 2;
        mediaSessionCompat.setPlaybackState(new PlaybackStateCompat.Builder().setState(i, positionMs, isPlaying ? 1.0f : 0.0f).setActions(isPlaying ? 3L : 5L).addCustomAction(new PlaybackStateCompat.CustomAction.Builder("com.tmall.campus.ainote.audio.action.TERMINATE", Resource.getString(R$string.audio_trans_notification_action_stop), R$drawable.ic_notification_audio_stop).build()).build());
    }

    public final void releaseMediaSession() {
        MediaSessionCompat mediaSessionCompat = this.mediaSession;
        if (mediaSessionCompat != null) {
            mediaSessionCompat.setActive(false);
            mediaSessionCompat.release();
        }
        this.mediaSession = null;
    }

    public final Bitmap getAppIconBitmap() {
        try {
            Drawable applicationIcon = getPackageManager().getApplicationIcon(getApplicationInfo());
            Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
            if (applicationIcon instanceof BitmapDrawable) {
                return ((BitmapDrawable) applicationIcon).getBitmap();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            applicationIcon.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void ensureNotificationChannel() {
        Object systemService = getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("channel_ai_note_audio_trans");
        if (notificationChannel == null || notificationChannel.getImportance() < 4) {
            if (notificationChannel != null) {
                notificationManager.deleteNotificationChannel("channel_ai_note_audio_trans");
            }
            NotificationChannel notificationChannel2 = new NotificationChannel("channel_ai_note_audio_trans", Resource.getString(R$string.audio_trans_notification_channel_name), 4);
            notificationChannel2.setShowBadge(false);
            notificationChannel2.setLockscreenVisibility(1);
            notificationManager.createNotificationChannel(notificationChannel2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Notification buildNotification(String groupName) {
        boolean isPaused = AudioTransRepository.INSTANCE.getState().getValue().getIsPaused();
        Intent intent = new Intent(this, (Class<?>) AudioTransActivity.class);
        intent.putExtra("group_name", groupName);
        intent.setFlags(805306368);
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 201326592);
        if (isPaused) {
            groupName = Resource.getString(R$string.audio_trans_notification_text_paused);
        } else if (groupName != null) {
            if (!(!StringsKt__StringsJVMKt.isBlank(groupName))) {
                groupName = null;
            }
            if (groupName == null) {
            }
        } else {
            groupName = Resource.getString(R$string.audio_trans_notification_recording);
        }
        NotificationCompat.MediaStyle showActionsInCompactView = new NotificationCompat.MediaStyle().setShowActionsInCompactView(0, 1);
        MediaSessionCompat mediaSessionCompat = this.mediaSession;
        if (mediaSessionCompat != null) {
            showActionsInCompactView.setMediaSession(mediaSessionCompat.getSessionToken());
        }
        Notification notificationBuild = new NotificationCompat.Builder(this, "channel_ai_note_audio_trans").setSmallIcon(com.tmall.campus.p1499ui.R$drawable.ic_ai_listen_note).setLargeIcon(getAppIconBitmap()).setContentTitle(Resource.getString(R$string.audio_trans_notification_title)).setContentText(groupName).setOngoing(true).setOnlyAlertOnce(true).setPriority(1).setVisibility(1).setCategory(androidx.core.app.NotificationCompat.CATEGORY_TRANSPORT).setContentIntent(activity).addAction(buildPauseResumeAction(isPaused)).addAction(buildStopAction()).setStyle(showActionsInCompactView).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        notificationBuild.flags |= 34;
        return notificationBuild;
    }

    public final NotificationCompat.Action buildPauseResumeAction(boolean isPaused) {
        int i;
        String str = isPaused ? "com.tmall.campus.ainote.audio.action.RESUME" : "com.tmall.campus.ainote.audio.action.PAUSE";
        if (isPaused) {
            i = R$string.audio_trans_notification_action_resume;
        } else {
            i = R$string.audio_trans_notification_action_pause;
        }
        String string = Resource.getString(i);
        int i2 = isPaused ? R$drawable.ic_audio_trans_play : R$drawable.ic_audio_trans_pause;
        int i3 = isPaused ? 3 : 2;
        Intent intent = new Intent(this, (Class<?>) AudioTransService.class);
        intent.setAction(str);
        return new NotificationCompat.Action(i2, string, PendingIntent.getService(this, i3, intent, 201326592));
    }

    public final NotificationCompat.Action buildStopAction() {
        Intent intent = new Intent(this, (Class<?>) AudioTransService.class);
        intent.setAction("com.tmall.campus.ainote.audio.action.STOP");
        return new NotificationCompat.Action(R$drawable.ic_notification_audio_stop, Resource.getString(R$string.audio_trans_notification_action_stop), PendingIntent.getService(this, 1, intent, 201326592));
    }
}
