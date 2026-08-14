package com.tmall.campus.profile.p1496ui.profilepost;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.luck.picture.lib.PictureSelectorPreviewFragment;
import com.luck.picture.lib.basic.PictureSelector;
import com.luck.picture.lib.interfaces.OnInjectActivityPreviewListener;
import com.luck.picture.lib.widget.PreviewTitleBar;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.preview.DXTemplatePreviewActivity;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.ResponseException;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.fileuploader.FileUploader;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.photoselector.GlideEngine;
import com.tmall.campus.photoselector.PhotoPreviewUtil;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.photoselector.previewphoto.CustomPreviewFragment;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.api.ProfileApiService;
import com.tmall.campus.profile.p1496ui.profilepost.UserBGPreviewFragment;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserBGPreviewFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\u000e\u0010\n\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\fJ\u0012\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0016\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/UserBGPreviewFragment;", "Lcom/tmall/campus/photoselector/previewphoto/CustomPreviewFragment;", "()V", "changeBgBtn", "Landroid/widget/FrameLayout;", "showEdit", "", "Ljava/lang/Boolean;", "getResourceId", "", "onChangeBackground", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "uploadBackgroundImage", "cropPath", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nUserBGPreviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserBGPreviewFragment.kt\ncom/tmall/campus/profile/ui/profilepost/UserBGPreviewFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
public final class UserBGPreviewFragment extends CustomPreviewFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public FrameLayout changeBgBtn;

    @Nullable
    public Boolean showEdit = Boolean.FALSE;

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.UserBGPreviewFragment$onChangeBackground$1 */
    /* JADX INFO: compiled from: UserBGPreviewFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.UserBGPreviewFragment", m86453f = "UserBGPreviewFragment.kt", m86454i = {0}, m86455l = {76}, m86456m = "onChangeBackground", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C227791 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C227791(Continuation<? super C227791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserBGPreviewFragment.this.onChangeBackground(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.UserBGPreviewFragment$uploadBackgroundImage$1 */
    /* JADX INFO: compiled from: UserBGPreviewFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.UserBGPreviewFragment", m86453f = "UserBGPreviewFragment.kt", m86454i = {}, m86455l = {84}, m86456m = "uploadBackgroundImage", m86457n = {}, m86458s = {})
    public static final class C227821 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C227821(Continuation<? super C227821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserBGPreviewFragment.this.uploadBackgroundImage(null, this);
        }
    }

    /* JADX INFO: compiled from: UserBGPreviewFragment.kt */
    @Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/UserBGPreviewFragment$Companion;", "", "()V", "DIR_USER_BACKGROUND", "", "KEY_SHOW_EDIT", "X_RATIO", "", "Y_RATIO", DXTemplatePreviewActivity.PREVIEW_DINAMIC_MODULE, "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", XQRichTextView.IMAGE_URL, "resizeUrlList", "", "showEdit", "", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void preview(@NotNull Context context, @NotNull String imageUrl, @Nullable List<String> resizeUrlList, final boolean showEdit) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            PictureSelector.create(context).openPreview().isPreviewFullScreenMode(false).setImageEngine(GlideEngine.INSTANCE.createGlideEngine()).setInjectActivityPreviewFragment(new OnInjectActivityPreviewListener() { // from class: com.tmall.campus.profile.ui.profilepost.UserBGPreviewFragment$Companion$$ExternalSyntheticLambda0
                @Override // com.luck.picture.lib.interfaces.OnInjectActivityPreviewListener
                public final PictureSelectorPreviewFragment onInjectPreviewFragment() {
                    return UserBGPreviewFragment.Companion.preview$lambda$1(showEdit);
                }
            }).startActivityPreview(0, false, PhotoPreviewUtil.INSTANCE.getLocalMediaList(CollectionsKt__CollectionsJVMKt.listOf(imageUrl), resizeUrlList));
        }

        public static final PictureSelectorPreviewFragment preview$lambda$1(boolean z) {
            UserBGPreviewFragment userBGPreviewFragment = new UserBGPreviewFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("showEdit", z);
            userBGPreviewFragment.setArguments(bundle);
            return userBGPreviewFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.showEdit = arguments != null ? Boolean.valueOf(arguments.getBoolean("showEdit")) : null;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            StatusBarUtil.setTranslucentStatus(activity);
            StatusBarUtil.INSTANCE.setStatusBarDarkTheme(activity, false);
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorPreviewFragment, com.luck.picture.lib.basic.PictureCommonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R$id.change_bg_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.changeBgBtn = (FrameLayout) viewFindViewById;
        FrameLayout frameLayout = null;
        if (Intrinsics.areEqual(this.showEdit, Boolean.TRUE)) {
            FrameLayout frameLayout2 = this.changeBgBtn;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("changeBgBtn");
                frameLayout2 = null;
            }
            ViewExtensionsKt.visible(frameLayout2);
        } else {
            FrameLayout frameLayout3 = this.changeBgBtn;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("changeBgBtn");
                frameLayout3 = null;
            }
            ViewExtensionsKt.gone(frameLayout3);
        }
        FrameLayout frameLayout4 = this.changeBgBtn;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changeBgBtn");
        } else {
            frameLayout = frameLayout4;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.profilepost.UserBGPreviewFragment.onViewCreated.1
            {
                super(0);
            }

            /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.UserBGPreviewFragment$onViewCreated$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: UserBGPreviewFragment.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.UserBGPreviewFragment$onViewCreated$1$1", m86453f = "UserBGPreviewFragment.kt", m86454i = {}, m86455l = {71}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ UserBGPreviewFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(UserBGPreviewFragment userBGPreviewFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = userBGPreviewFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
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
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        UserBGPreviewFragment userBGPreviewFragment = this.this$0;
                        this.label = 1;
                        if (userBGPreviewFragment.onChangeBackground(this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CoroutineExtensionsKt.launch$default(UserBGPreviewFragment.this, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(UserBGPreviewFragment.this, null), 2, (Object) null);
            }
        });
        PreviewTitleBar titleBar = this.titleBar;
        Intrinsics.checkNotNullExpressionValue(titleBar, "titleBar");
        ViewExtensionsKt.gone(titleBar);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onChangeBackground(Continuation<? super Unit> continuation) {
        C227791 c227791;
        UserBGPreviewFragment userBGPreviewFragment;
        String str;
        if (continuation instanceof C227791) {
            c227791 = (C227791) continuation;
            int i = c227791.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c227791.label = i - Integer.MIN_VALUE;
            } else {
                c227791 = new C227791(continuation);
            }
        }
        C227791 c2277912 = c227791;
        Object objCropPic = c2277912.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2277912.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCropPic);
            FragmentActivity activity = getActivity();
            if (activity == null) {
                userBGPreviewFragment = this;
                str = null;
                if (str != null || str.length() == 0) {
                    return Unit.INSTANCE;
                }
                FragmentActivity activity2 = userBGPreviewFragment.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                CoroutineExtensionsKt.launch$default(AppInfo.getAppContext(), (CoroutineContext) null, (CoroutineStart) null, userBGPreviewFragment.new C227802(str, null), 3, (Object) null);
                return Unit.INSTANCE;
            }
            PhotoSelector photoSelector = PhotoSelector.INSTANCE;
            c2277912.L$0 = this;
            c2277912.label = 1;
            objCropPic = photoSelector.cropPic(activity, 25.0f, 16.0f, (56 & 8) != 0 ? Resource.getString(R$string.camera_and_storage_permission_title) : null, (56 & 16) != 0 ? Resource.getString(R$string.camera_and_storage_permission_content) : null, (56 & 32) != 0 ? Resource.getString(R$string.camera_and_storage_permission_content) : null, c2277912);
            if (objCropPic == coroutine_suspended) {
                return coroutine_suspended;
            }
            userBGPreviewFragment = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            userBGPreviewFragment = (UserBGPreviewFragment) c2277912.L$0;
            ResultKt.throwOnFailure(objCropPic);
        }
        str = (String) objCropPic;
        if (str != null) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.UserBGPreviewFragment$onChangeBackground$2 */
    /* JADX INFO: compiled from: UserBGPreviewFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.UserBGPreviewFragment$onChangeBackground$2", m86453f = "UserBGPreviewFragment.kt", m86454i = {}, m86455l = {79}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227802 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cropPath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227802(String str, Continuation<? super C227802> continuation) {
            super(2, continuation);
            this.$cropPath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UserBGPreviewFragment.this.new C227802(this.$cropPath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227802) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserBGPreviewFragment userBGPreviewFragment = UserBGPreviewFragment.this;
                String str = this.$cropPath;
                this.label = 1;
                obj = userBGPreviewFragment.uploadBackgroundImage(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                String string = UserBGPreviewFragment.this.getString(com.tmall.campus.profile.R$string.user_bg_update_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ToastUtils.showToast$default(string, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object uploadBackgroundImage(String str, Continuation<? super Boolean> continuation) {
        C227821 c227821;
        OssResult ossResult;
        APIResponse<UpdateBackgroundResult> aPIResponseExecute;
        UpdateBackgroundResult updateBackgroundResultBody;
        String backgroundImage;
        if (continuation instanceof C227821) {
            c227821 = (C227821) continuation;
            int i = c227821.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c227821.label = i - Integer.MIN_VALUE;
            } else {
                c227821 = new C227821(continuation);
            }
        }
        C227821 c2278212 = c227821;
        Object objUpload = c2278212.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2278212.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objUpload);
                FileUploader fileUploader = FileUploader.INSTANCE;
                c2278212.label = 1;
                objUpload = fileUploader.upload(str, true, true, "user/post/background", c2278212);
                if (objUpload == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objUpload);
            }
            ossResult = (OssResult) objUpload;
        } catch (ResponseException e) {
            MtopResponseExtensionsKt.handleResponseException(e, "FAIL_SERV_BACKGROUND_IMAGE_CRO_ERROR");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (ossResult == null) {
            return Boxing.boxBoolean(false);
        }
        String objectKey = ossResult.getObjectKey();
        if (objectKey != null && objectKey.length() != 0) {
            APICall<UpdateBackgroundResult> aPICallUpdateUserBackground = ((ProfileApiService) APICenter.get().create(ProfileApiService.class)).updateUserBackground(objectKey);
            if (aPICallUpdateUserBackground == null || (aPIResponseExecute = aPICallUpdateUserBackground.execute()) == null || (updateBackgroundResultBody = aPIResponseExecute.body()) == null || (backgroundImage = updateBackgroundResultBody.getBackgroundImage()) == null) {
                return Boxing.boxBoolean(false);
            }
            if (backgroundImage.length() > 0) {
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new UserBackgroundUpdateEvent(backgroundImage), false, false, 4, null);
                return Boxing.boxBoolean(true);
            }
        }
        return Boxing.boxBoolean(false);
    }

    @Override // com.luck.picture.lib.PictureSelectorPreviewFragment, com.luck.picture.lib.basic.PictureCommonFragment, com.luck.picture.lib.basic.IPictureSelectorCommonEvent
    public int getResourceId() {
        return R$layout.fragment_user_background;
    }
}
