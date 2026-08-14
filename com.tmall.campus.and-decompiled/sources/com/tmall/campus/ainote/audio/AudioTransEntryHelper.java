package com.tmall.campus.ainote.audio;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.os.BundleKt;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import com.tmall.campus.ainote.AINoteViewModel;
import com.tmall.campus.ainote.CreateTaskResult;
import com.tmall.campus.ainote.api.AINoteRepository;
import com.tmall.campus.ainote.bean.NoteTransTask;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.permission.PermissionManager;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.R$string;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.route.Router;
import com.tmall.campus.utils.ToastUtils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AudioTransEntryHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\"\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0002J\"\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bJ\"\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0002J\"\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ainote/audio/AudioTransEntryHelper;", "", "()V", "checkPermissionAndCreate", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "courseName", "", "createTaskAndNavigate", "endExistingTask", "existingNoteId", "", "groupName", "forceCreateAndNavigate", "launch", "navigateTo", "task", "Lcom/tmall/campus/ainote/bean/NoteTransTask;", "showConflictDialog", "showDenyGuideDialog", "Landroid/app/Activity;", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAudioTransEntryHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioTransEntryHelper.kt\ncom/tmall/campus/ainote/audio/AudioTransEntryHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
public final class AudioTransEntryHelper {

    @NotNull
    public static final AudioTransEntryHelper INSTANCE = new AudioTransEntryHelper();

    /* JADX INFO: compiled from: AudioTransEntryHelper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PermissionState.values().length];
            try {
                iArr[PermissionState.ALLOWED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PermissionState.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PermissionState.DENY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void launch$default(AudioTransEntryHelper audioTransEntryHelper, FragmentActivity fragmentActivity, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        audioTransEntryHelper.launch(fragmentActivity, str);
    }

    public final void launch(@NotNull FragmentActivity activity, @Nullable String courseName) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (AudioTransRepository.INSTANCE.isSessionActive()) {
            Router.INSTANCE.navigation(activity, "/ainote/recording", new Pair[0]);
        } else {
            checkPermissionAndCreate(activity, courseName);
        }
    }

    public final void checkPermissionAndCreate(final FragmentActivity activity, final String courseName) {
        int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(activity, PermissionManager.INSTANCE.getRecordAudioPermissions()).ordinal()];
        if (i == 1) {
            createTaskAndNavigate(activity, courseName);
        } else if (i == 2) {
            RTPermissions.requestRecordAudio(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ainote.audio.AudioTransEntryHelper.checkPermissionAndCreate.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        AudioTransEntryHelper.INSTANCE.createTaskAndNavigate(activity, courseName);
                    }
                }
            });
        } else {
            if (i != 3) {
                return;
            }
            showDenyGuideDialog(activity);
        }
    }

    public final void showDenyGuideDialog(final Activity activity) {
        FragmentManager supportFragmentManager;
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null) {
            return;
        }
        NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(R$string.audio_guide_title), Resource.getString(R$string.permission_record_audio_content), null, null, 12, null);
        normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ainote.audio.AudioTransEntryHelper$showDenyGuideDialog$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    JumpPathUtils.openSettings(activity);
                }
            }
        });
        normalConfirmDialogNewInstance$default.show(supportFragmentManager, "audio_record_permission");
    }

    public final void createTaskAndNavigate(FragmentActivity activity, String courseName) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, null, new C211741(activity instanceof BaseActivity ? (BaseActivity) activity : null, (AINoteViewModel) new ViewModelProvider(activity).get(AINoteViewModel.class), courseName, activity, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransEntryHelper$createTaskAndNavigate$1 */
    /* JADX INFO: compiled from: AudioTransEntryHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransEntryHelper$createTaskAndNavigate$1", m86453f = "AudioTransEntryHelper.kt", m86454i = {}, m86455l = {66}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ BaseActivity $baseActivity;
        final /* synthetic */ String $courseName;
        final /* synthetic */ AINoteViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211741(BaseActivity baseActivity, AINoteViewModel aINoteViewModel, String str, FragmentActivity fragmentActivity, Continuation<? super C211741> continuation) {
            super(2, continuation);
            this.$baseActivity = baseActivity;
            this.$viewModel = aINoteViewModel;
            this.$courseName = str;
            this.$activity = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211741(this.$baseActivity, this.$viewModel, this.$courseName, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BaseActivity baseActivity = this.$baseActivity;
                    if (baseActivity != null) {
                        baseActivity.showLoading();
                    }
                    AINoteViewModel aINoteViewModel = this.$viewModel;
                    String str = this.$courseName;
                    this.label = 1;
                    obj = aINoteViewModel.createTransTask(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CreateTaskResult createTaskResult = (CreateTaskResult) obj;
                if (createTaskResult instanceof CreateTaskResult.Success) {
                    AudioTransEntryHelper.INSTANCE.navigateTo(this.$activity, ((CreateTaskResult.Success) createTaskResult).getTask(), this.$courseName);
                } else if (createTaskResult instanceof CreateTaskResult.StreamingExist) {
                    AudioTransEntryHelper.INSTANCE.showConflictDialog(this.$activity, ((CreateTaskResult.StreamingExist) createTaskResult).getExistingNoteId(), this.$courseName);
                } else if (createTaskResult instanceof CreateTaskResult.Failed) {
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                }
                return Unit.INSTANCE;
            } finally {
                BaseActivity baseActivity2 = this.$baseActivity;
                if (baseActivity2 != null) {
                    baseActivity2.hideLoading();
                }
            }
        }
    }

    public final void showConflictDialog(final FragmentActivity activity, final long existingNoteId, final String groupName) {
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(com.tmall.campus.ainote.R$string.audio_trans_conflict_title), Resource.getString(com.tmall.campus.ainote.R$string.audio_trans_conflict_content), Resource.getString(com.tmall.campus.ainote.R$string.audio_trans_conflict_confirm), Resource.getString(com.tmall.campus.p1499ui.R$string.btn_negative_text));
        normalConfirmDialogNewInstance.setContentGravity(GravityCompat.START);
        ConfirmDialog onDismissListener = normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ainote.audio.AudioTransEntryHelper.showConflictDialog.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    AudioTransEntryHelper.INSTANCE.forceCreateAndNavigate(activity, existingNoteId, groupName);
                } else {
                    AudioTransEntryHelper.INSTANCE.endExistingTask(activity, existingNoteId, groupName);
                }
            }
        });
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onDismissListener.show(supportFragmentManager, (String) null);
    }

    public final void forceCreateAndNavigate(FragmentActivity activity, long existingNoteId, String courseName) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, null, new C211761(activity instanceof BaseActivity ? (BaseActivity) activity : null, (AINoteViewModel) new ViewModelProvider(activity).get(AINoteViewModel.class), existingNoteId, courseName, activity, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransEntryHelper$forceCreateAndNavigate$1 */
    /* JADX INFO: compiled from: AudioTransEntryHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransEntryHelper$forceCreateAndNavigate$1", m86453f = "AudioTransEntryHelper.kt", m86454i = {}, m86455l = {98}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ BaseActivity $baseActivity;
        final /* synthetic */ String $courseName;
        final /* synthetic */ long $existingNoteId;
        final /* synthetic */ AINoteViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211761(BaseActivity baseActivity, AINoteViewModel aINoteViewModel, long j, String str, FragmentActivity fragmentActivity, Continuation<? super C211761> continuation) {
            super(2, continuation);
            this.$baseActivity = baseActivity;
            this.$viewModel = aINoteViewModel;
            this.$existingNoteId = j;
            this.$courseName = str;
            this.$activity = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211761(this.$baseActivity, this.$viewModel, this.$existingNoteId, this.$courseName, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BaseActivity baseActivity = this.$baseActivity;
                    if (baseActivity != null) {
                        baseActivity.showLoading();
                    }
                    AINoteViewModel aINoteViewModel = this.$viewModel;
                    long j = this.$existingNoteId;
                    String str = this.$courseName;
                    this.label = 1;
                    obj = aINoteViewModel.forceCreateTransTask(j, str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CreateTaskResult createTaskResult = (CreateTaskResult) obj;
                if (createTaskResult instanceof CreateTaskResult.Success) {
                    AudioTransEntryHelper.INSTANCE.navigateTo(this.$activity, ((CreateTaskResult.Success) createTaskResult).getTask(), this.$courseName);
                } else {
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                }
                return Unit.INSTANCE;
            } finally {
                BaseActivity baseActivity2 = this.$baseActivity;
                if (baseActivity2 != null) {
                    baseActivity2.hideLoading();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ainote.audio.AudioTransEntryHelper$endExistingTask$1 */
    /* JADX INFO: compiled from: AudioTransEntryHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ainote.audio.AudioTransEntryHelper$endExistingTask$1", m86453f = "AudioTransEntryHelper.kt", m86454i = {}, m86455l = {112}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $existingNoteId;
        final /* synthetic */ String $groupName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211751(long j, String str, Continuation<? super C211751> continuation) {
            super(2, continuation);
            this.$existingNoteId = j;
            this.$groupName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211751(this.$existingNoteId, this.$groupName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AINoteRepository aINoteRepository = AINoteRepository.INSTANCE;
                long j = this.$existingNoteId;
                String str = this.$groupName;
                this.label = 1;
                if (aINoteRepository.endAudioTransTask(j, 0L, str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void endExistingTask(FragmentActivity activity, long existingNoteId, String groupName) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, null, new C211751(existingNoteId, groupName, null), 3, null);
    }

    public final void navigateTo(FragmentActivity activity, NoteTransTask task, String groupName) {
        String meetingJoinUrl = task.getMeetingJoinUrl();
        String noteId = task.getNoteId();
        Long longOrNull = noteId != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(noteId) : null;
        if (meetingJoinUrl != null && meetingJoinUrl.length() != 0 && longOrNull != null) {
            String groupName2 = task.getGroupName();
            if (groupName2 != null) {
                groupName = groupName2;
            }
            Router.navigation$default(Router.INSTANCE, activity, "/ainote/recording", BundleKt.bundleOf(TuplesKt.m86450to("meeting_url", meetingJoinUrl), TuplesKt.m86450to("note_id", longOrNull), TuplesKt.m86450to("group_name", groupName)), null, 8, null);
            return;
        }
        ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
    }
}
