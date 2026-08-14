package com.tmall.campus.and.share;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.didi.drouter.annotation.Service;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.tmall.campus.and.share.cipher.ShareCipherInfo;
import com.tmall.campus.and.share.cipher.ShareCipherService;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.BaseLoadingDialogFragment;
import com.tmall.campus.route.share.ICipherShare;
import com.tmall.campus.route.share.PostVote;
import com.tmall.campus.route.share.ShareData;
import com.tmall.campus.route.share.ShareInfo;
import com.tmall.campus.route.share.ShareType;
import com.tmall.campus.utils.ToastUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Service(function = {ICipherShare.class})
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010\u0007Jx\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0002\u0010\u0016¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/and/share/ShareProvider;", "Lcom/tmall/campus/route/share/ICipherShare;", "()V", "createLoadingDialogShow", "Landroidx/fragment/app/DialogFragment;", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sharePanel", "", "shareLinkBusinessType", "", "jumpUrl", "businessParam", "shareSource", "coverType", "uid", "nickname", "avatar", "postId", "postVote", "Lcom/tmall/campus/route/share/PostVote;", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/route/share/PostVote;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ShareProvider implements ICipherShare {

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareProvider$sharePanel$2 */
    /* JADX INFO: compiled from: ShareProvider.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareProvider$sharePanel$2", m86453f = "ShareProvider.kt", m86454i = {2}, m86455l = {43, 63, 59, 63, 63, 63}, m86456m = "invokeSuspend", m86457n = {MUSConstants.ARIA_ROLE_DIALOG}, m86458s = {"L$0"})
    public static final class C212942 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ String $avatar;
        final /* synthetic */ String $businessParam;
        final /* synthetic */ String $coverType;
        final /* synthetic */ String $jumpUrl;
        final /* synthetic */ String $nickname;
        final /* synthetic */ String $postId;
        final /* synthetic */ PostVote $postVote;
        final /* synthetic */ String $shareLinkBusinessType;
        final /* synthetic */ String $shareSource;
        final /* synthetic */ String $uid;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212942(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, String str5, String str6, String str7, PostVote postVote, String str8, String str9, Continuation<? super C212942> continuation) {
            super(2, continuation);
            this.$activity = fragmentActivity;
            this.$shareLinkBusinessType = str;
            this.$jumpUrl = str2;
            this.$businessParam = str3;
            this.$coverType = str4;
            this.$uid = str5;
            this.$nickname = str6;
            this.$avatar = str7;
            this.$postVote = postVote;
            this.$postId = str8;
            this.$shareSource = str9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ShareProvider.this.new C212942(this.$activity, this.$shareLinkBusinessType, this.$jumpUrl, this.$businessParam, this.$coverType, this.$uid, this.$nickname, this.$avatar, this.$postVote, this.$postId, this.$shareSource, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212942) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Not initialized variable reg: 5, insn: 0x0125: INVOKE 
  (r3v3 ?? I:com.tmall.campus.and.share.ShareProvider$sharePanel$2$2)
  (r5 I:androidx.fragment.app.DialogFragment)
  (r4 I:kotlin.coroutines.Continuation)
 DIRECT call: com.tmall.campus.and.share.ShareProvider.sharePanel.2.2.<init>(androidx.fragment.app.DialogFragment, kotlin.coroutines.Continuation):void A[MD:(androidx.fragment.app.DialogFragment, kotlin.coroutines.Continuation<? super com.tmall.campus.and.share.ShareProvider$sharePanel$2$2>):void (m)], block:B:38:0x011f */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x013d: INVOKE 
  (r6v0 ?? I:com.tmall.campus.and.share.ShareProvider$sharePanel$2$2)
  (r5 I:androidx.fragment.app.DialogFragment)
  (r4 I:kotlin.coroutines.Continuation)
 DIRECT call: com.tmall.campus.and.share.ShareProvider.sharePanel.2.2.<init>(androidx.fragment.app.DialogFragment, kotlin.coroutines.Continuation):void A[MD:(androidx.fragment.app.DialogFragment, kotlin.coroutines.Continuation<? super com.tmall.campus.and.share.ShareProvider$sharePanel$2$2>):void (m)], block:B:43:0x0137 */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00e8 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00fd A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0113 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r5v0, types: [androidx.fragment.app.DialogFragment] */
        /* JADX WARN: Type inference failed for: r5v1, types: [androidx.fragment.app.DialogFragment] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            ?? anonymousClass2;
            ?? anonymousClass22;
            Object objCreateLoadingDialogShow;
            DialogFragment dialogFragment;
            APICall<ShareCipherInfo> aPICallCipherCreate;
            APIResponse<ShareCipherInfo> aPIResponseExecute;
            ShareCipherInfo shareCipherInfoBody;
            MainCoroutineDispatcher main;
            AnonymousClass1 anonymousClass1;
            MainCoroutineDispatcher main2;
            AnonymousClass2 anonymousClass23;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                } catch (Exception unused) {
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                    MainCoroutineDispatcher main3 = Dispatchers.getMain();
                    AnonymousClass2 anonymousClass24 = new AnonymousClass2(anonymousClass22, null);
                    this.L$0 = null;
                    this.label = 5;
                    if (BuildersKt.withContext(main3, anonymousClass24, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        ShareProvider shareProvider = ShareProvider.this;
                        FragmentActivity fragmentActivity = this.$activity;
                        this.label = 1;
                        objCreateLoadingDialogShow = shareProvider.createLoadingDialogShow(fragmentActivity, this);
                        if (objCreateLoadingDialogShow == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        dialogFragment = (DialogFragment) objCreateLoadingDialogShow;
                        aPICallCipherCreate = ((ShareCipherService) APICenter.get().create(ShareCipherService.class)).cipherCreate(this.$shareLinkBusinessType, this.$jumpUrl, this.$businessParam);
                        if (aPICallCipherCreate != null && (aPIResponseExecute = aPICallCipherCreate.execute()) != null && (shareCipherInfoBody = aPIResponseExecute.body()) != null) {
                            ShareData shareData = new ShareData(shareCipherInfoBody.getShareLinkTitle(), shareCipherInfoBody.getShareLinkDesc(), shareCipherInfoBody.getShareLinkImage(), shareCipherInfoBody.getShareLinkUrl(), shareCipherInfoBody.getCipher(), ShareType.POST.getType(), null, null, this.$jumpUrl, 128, null);
                            shareData.setCoverType(this.$coverType);
                            shareData.setUid(this.$uid);
                            shareData.setNickname(this.$nickname);
                            shareData.setAvatar(this.$avatar);
                            shareData.setPostVote(this.$postVote);
                            shareData.setPostId(this.$postId);
                            ShareInfo shareInfo = new ShareInfo("panel", shareData, this.$shareSource, false, 8, null);
                            main = Dispatchers.getMain();
                            anonymousClass1 = new AnonymousClass1(this.$activity, shareInfo, null);
                            this.L$0 = dialogFragment;
                            this.label = 3;
                            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            main2 = Dispatchers.getMain();
                            anonymousClass23 = new AnonymousClass2(dialogFragment, null);
                            this.L$0 = null;
                            this.label = 4;
                            if (BuildersKt.withContext(main2, anonymousClass23, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        Unit unit = Unit.INSTANCE;
                        MainCoroutineDispatcher main4 = Dispatchers.getMain();
                        AnonymousClass2 anonymousClass25 = new AnonymousClass2(dialogFragment, null);
                        this.L$0 = unit;
                        this.label = 2;
                        return BuildersKt.withContext(main4, anonymousClass25, this) != coroutine_suspended ? coroutine_suspended : unit;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        objCreateLoadingDialogShow = obj;
                        dialogFragment = (DialogFragment) objCreateLoadingDialogShow;
                        aPICallCipherCreate = ((ShareCipherService) APICenter.get().create(ShareCipherService.class)).cipherCreate(this.$shareLinkBusinessType, this.$jumpUrl, this.$businessParam);
                        if (aPICallCipherCreate != null) {
                            ShareData shareData2 = new ShareData(shareCipherInfoBody.getShareLinkTitle(), shareCipherInfoBody.getShareLinkDesc(), shareCipherInfoBody.getShareLinkImage(), shareCipherInfoBody.getShareLinkUrl(), shareCipherInfoBody.getCipher(), ShareType.POST.getType(), null, null, this.$jumpUrl, 128, null);
                            shareData2.setCoverType(this.$coverType);
                            shareData2.setUid(this.$uid);
                            shareData2.setNickname(this.$nickname);
                            shareData2.setAvatar(this.$avatar);
                            shareData2.setPostVote(this.$postVote);
                            shareData2.setPostId(this.$postId);
                            ShareInfo shareInfo2 = new ShareInfo("panel", shareData2, this.$shareSource, false, 8, null);
                            main = Dispatchers.getMain();
                            anonymousClass1 = new AnonymousClass1(this.$activity, shareInfo2, null);
                            this.L$0 = dialogFragment;
                            this.label = 3;
                            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                            }
                            main2 = Dispatchers.getMain();
                            anonymousClass23 = new AnonymousClass2(dialogFragment, null);
                            this.L$0 = null;
                            this.label = 4;
                            if (BuildersKt.withContext(main2, anonymousClass23, this) == coroutine_suspended) {
                            }
                            return Unit.INSTANCE;
                        }
                        Unit unit2 = Unit.INSTANCE;
                        MainCoroutineDispatcher main42 = Dispatchers.getMain();
                        AnonymousClass2 anonymousClass252 = new AnonymousClass2(dialogFragment, null);
                        this.L$0 = unit2;
                        this.label = 2;
                        if (BuildersKt.withContext(main42, anonymousClass252, this) != coroutine_suspended) {
                        }
                        break;
                    case 2:
                        Unit unit3 = (Unit) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        return unit3;
                    case 3:
                        dialogFragment = (DialogFragment) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        main2 = Dispatchers.getMain();
                        anonymousClass23 = new AnonymousClass2(dialogFragment, null);
                        this.L$0 = null;
                        this.label = 4;
                        if (BuildersKt.withContext(main2, anonymousClass23, this) == coroutine_suspended) {
                        }
                        return Unit.INSTANCE;
                    case 4:
                    case 5:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    case 6:
                        Throwable th = (Throwable) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        throw th;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                MainCoroutineDispatcher main5 = Dispatchers.getMain();
                AnonymousClass2 anonymousClass26 = new AnonymousClass2(anonymousClass2, null);
                this.L$0 = th2;
                this.label = 6;
                if (BuildersKt.withContext(main5, anonymousClass26, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw th2;
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareProvider$sharePanel$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ShareProvider.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareProvider$sharePanel$2$1", m86453f = "ShareProvider.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FragmentActivity $activity;
            final /* synthetic */ ShareInfo $shareInfo;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FragmentActivity fragmentActivity, ShareInfo shareInfo, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$activity = fragmentActivity;
                this.$shareInfo = shareInfo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$activity, this.$shareInfo, continuation);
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
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ShareUtils.INSTANCE.shareTextPanel(this.$activity, this.$shareInfo);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareProvider$sharePanel$2$2, reason: invalid class name */
        /* JADX INFO: compiled from: ShareProvider.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareProvider$sharePanel$2$2", m86453f = "ShareProvider.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ DialogFragment $dialog;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(DialogFragment dialogFragment, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$dialog = dialogFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(this.$dialog, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$dialog.dismiss();
                return Unit.INSTANCE;
            }
        }
    }

    @Override // com.tmall.campus.route.share.ICipherShare
    @Nullable
    public Object sharePanel(@NotNull FragmentActivity fragmentActivity, @NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable PostVote postVote, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C212942(fragmentActivity, str, str2, str3, str5, str6, str7, str8, postVote, str9, str4, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareProvider$createLoadingDialogShow$2 */
    /* JADX INFO: compiled from: ShareProvider.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/ui/widget/dialog/BaseLoadingDialogFragment;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareProvider$createLoadingDialogShow$2", m86453f = "ShareProvider.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212932 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseLoadingDialogFragment>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212932(FragmentActivity fragmentActivity, Continuation<? super C212932> continuation) {
            super(2, continuation);
            this.$activity = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212932(this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super BaseLoadingDialogFragment> continuation) {
            return ((C212932) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseLoadingDialogFragment baseLoadingDialogFragmentNewInstance$default = BaseLoadingDialogFragment.Companion.newInstance$default(BaseLoadingDialogFragment.INSTANCE, Resource.getString(com.tmall.campus.p1499ui.R$string.post_share_loading), false, 2, null);
            FragmentManager supportFragmentManager = this.$activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            baseLoadingDialogFragmentNewInstance$default.show(supportFragmentManager, "ShareLoading");
            return baseLoadingDialogFragmentNewInstance$default;
        }
    }

    public final Object createLoadingDialogShow(FragmentActivity fragmentActivity, Continuation<? super DialogFragment> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C212932(fragmentActivity, null), continuation);
    }
}
