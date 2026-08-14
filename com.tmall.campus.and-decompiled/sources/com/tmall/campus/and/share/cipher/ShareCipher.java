package com.tmall.campus.and.share.cipher;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.tmall.campus.and.share.ShareView;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ClipboardUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareCipher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/and/share/cipher/ShareCipher;", "", "", "clipboard", "", "process", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/and/share/cipher/ShareCipherInfo;", "cipherInfo", "", "showCipherDialog", "(Lcom/tmall/campus/and/share/cipher/ShareCipherInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<init>", "()V", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ShareCipher {

    @NotNull
    public static final ShareCipher INSTANCE = new ShareCipher();

    /* JADX INFO: renamed from: com.tmall.campus.and.share.cipher.ShareCipher$process$2 */
    /* JADX INFO: compiled from: ShareCipher.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.cipher.ShareCipher$process$2", m86453f = "ShareCipher.kt", m86454i = {}, m86455l = {51}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213122 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $clipboard;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C213122(String str, Continuation<? super C213122> continuation) {
            super(2, continuation);
            this.$clipboard = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C213122(this.$clipboard, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C213122) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<ShareCipherInfo> aPIResponseExecute;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.$clipboard;
                    if (str != null && str.length() != 0) {
                        if (!ConfigUtils.readBoolConfig("share_cipher_reflow_enable", true)) {
                            Logger.d$default(Logger.INSTANCE, "ShareCipher", "share cipher is disable, skip!", null, 4, null);
                            return Boxing.boxBoolean(false);
                        }
                        if (Intrinsics.areEqual(ShareView.INSTANCE.getLastShareCipher(), this.$clipboard)) {
                            Logger.d$default(Logger.INSTANCE, "ShareCipher", "self share cipher, skip", null, 4, null);
                            return Boxing.boxBoolean(false);
                        }
                        String stringConfig = ConfigUtils.readStringConfig("share_cipher_regex_rule", "");
                        Logger logger = Logger.INSTANCE;
                        Logger.d$default(logger, "ShareCipher", "start process share cipher, clipboard: " + this.$clipboard + ", regex rule: " + stringConfig, null, 4, null);
                        Regex regex = new Regex(stringConfig);
                        if (!regex.matches(this.$clipboard)) {
                            Logger.d$default(logger, "ShareCipher", "clipboard not match regex rule: " + regex, null, 4, null);
                            return Boxing.boxBoolean(false);
                        }
                        ClipboardUtil.INSTANCE.clearClipboard(AppInfo.getAppContext());
                        APICall<ShareCipherInfo> aPICallCipherAnalyze = ((ShareCipherService) APICenter.get().create(ShareCipherService.class)).cipherAnalyze(this.$clipboard);
                        ShareCipherInfo shareCipherInfoBody = (aPICallCipherAnalyze == null || (aPIResponseExecute = aPICallCipherAnalyze.execute()) == null) ? null : aPIResponseExecute.body();
                        if (shareCipherInfoBody == null) {
                            Logger.d$default(logger, "ShareCipher", "server cipher info is null!", null, 4, null);
                            return Boxing.boxBoolean(false);
                        }
                        ShareCipher shareCipher = ShareCipher.INSTANCE;
                        this.label = 1;
                        if (shareCipher.showCipherDialog(shareCipherInfoBody, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Boxing.boxBoolean(false);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(true);
            } catch (Exception e) {
                Logger.d$default(Logger.INSTANCE, "ShareCipher", "get share cipher info failed: " + e.getMessage(), null, 4, null);
                return Boxing.boxBoolean(false);
            }
        }
    }

    @Nullable
    public final Object process(@Nullable String str, @NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C213122(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.cipher.ShareCipher$showCipherDialog$2 */
    /* JADX INFO: compiled from: ShareCipher.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.cipher.ShareCipher$showCipherDialog$2", m86453f = "ShareCipher.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213132 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ShareCipherInfo $cipherInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C213132(ShareCipherInfo shareCipherInfo, Continuation<? super C213132> continuation) {
            super(2, continuation);
            this.$cipherInfo = shareCipherInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C213132(this.$cipherInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213132) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Activity top2 = ActivityStack.INSTANCE.getTop();
            AppCompatActivity appCompatActivity = top2 instanceof AppCompatActivity ? (AppCompatActivity) top2 : null;
            if (appCompatActivity == null) {
                Logger.w$default(Logger.INSTANCE, "ShareCipher", "no activity in stack, skip to show cipher dialog!", null, 4, null);
                return Unit.INSTANCE;
            }
            ShareCipherDialog shareCipherDialogCreate = ShareCipherDialog.INSTANCE.create(this.$cipherInfo);
            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            shareCipherDialogCreate.show(supportFragmentManager, "ShareCipher");
            return Unit.INSTANCE;
        }
    }

    public final Object showCipherDialog(ShareCipherInfo shareCipherInfo, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C213132(shareCipherInfo, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
