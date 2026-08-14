package com.tmall.campus.ainote.audio;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.didi.drouter.router.IRouterInterceptor;
import com.didi.drouter.router.Request;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.permission.PermissionManager;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.R$string;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AudioRecordPermissionInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/ainote/audio/AudioRecordPermissionInterceptor;", "Lcom/didi/drouter/router/IRouterInterceptor;", "()V", "handle", "", "request", "Lcom/didi/drouter/router/Request;", "showDenyGuideDialog", "activity", "Landroid/app/Activity;", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AudioRecordPermissionInterceptor implements IRouterInterceptor {

    /* JADX INFO: compiled from: AudioRecordPermissionInterceptor.kt */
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

    @Override // com.didi.drouter.router.IRouterInterceptor
    public void handle(@NotNull final Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Context context = request.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            request.getInterceptor().onInterrupt();
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(activity, PermissionManager.INSTANCE.getRecordAudioPermissions()).ordinal()];
        if (i == 1) {
            request.getInterceptor().onContinue();
        } else if (i == 2) {
            RTPermissions.requestRecordAudio(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ainote.audio.AudioRecordPermissionInterceptor.handle.1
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
                        request.getInterceptor().onContinue();
                    } else {
                        request.getInterceptor().onInterrupt();
                    }
                }
            });
        } else {
            if (i != 3) {
                return;
            }
            showDenyGuideDialog(activity, request);
        }
    }

    public final void showDenyGuideDialog(final Activity activity, final Request request) {
        NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(R$string.audio_guide_title), Resource.getString(R$string.permission_record_audio_content), null, null, 12, null);
        normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ainote.audio.AudioRecordPermissionInterceptor$showDenyGuideDialog$dialog$1$1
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
                request.getInterceptor().onInterrupt();
            }
        });
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        FragmentManager supportFragmentManager = appCompatActivity != null ? appCompatActivity.getSupportFragmentManager() : null;
        if (supportFragmentManager == null) {
            request.getInterceptor().onInterrupt();
        } else {
            normalConfirmDialogNewInstance$default.show(supportFragmentManager, "audio_record_permission");
        }
    }
}
