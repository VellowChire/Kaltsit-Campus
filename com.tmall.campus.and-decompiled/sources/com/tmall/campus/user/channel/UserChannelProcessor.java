package com.tmall.campus.user.channel;

import android.net.Uri;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.UserLogger;
import com.tmall.campus.user.biz.UserApiService;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ClipboardUtil;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserChannelProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0019\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/user/channel/UserChannelProcessor;", "Lkotlin/Function0;", "", "Lcom/tmall/campus/user/LoginActionHandler;", "", "clipboard", "", "process", "(Ljava/lang/String;)Z", "invoke", "()V", "text", "isChannelLink", "channelLink", "processChannel", "(Ljava/lang/String;)V", "processAfterLogin", "channel", "Lkotlinx/coroutines/Job;", "updateChannel", "(Ljava/lang/String;)Lkotlinx/coroutines/Job;", "<init>", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class UserChannelProcessor implements Function0<Unit> {

    @NotNull
    public static final UserChannelProcessor INSTANCE = new UserChannelProcessor();

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final boolean process(@Nullable String clipboard) {
        if (((Boolean) KVPreferences.INSTANCE.get("user_channel_updated", Boolean.FALSE)).booleanValue()) {
            UserLogger.INSTANCE.m78665d("user channel is updated.");
            return false;
        }
        if (clipboard == null || clipboard.length() == 0) {
            UserLogger.INSTANCE.m78665d("clipboard data is empty");
            return false;
        }
        if (!isChannelLink(clipboard)) {
            UserLogger.INSTANCE.m78665d("not channel link, skip");
            return false;
        }
        processChannel(clipboard);
        processAfterLogin();
        return true;
    }

    public final boolean isChannelLink(String text) {
        return new Regex(ConfigUtils.readStringConfig("config_channel_link_pattern", "^.*(invokeApp).*$")).matches(text);
    }

    public final void processChannel(String channelLink) {
        String queryParameter = Uri.parse(channelLink).getQueryParameter("channel");
        if (queryParameter == null || queryParameter.length() == 0) {
            return;
        }
        KVPreferences.INSTANCE.put("user_channel", queryParameter);
        UserLogger.INSTANCE.m78665d("save clipboard user channel: " + queryParameter);
    }

    public final void processAfterLogin() {
        UserCenter userCenter = UserCenter.INSTANCE;
        if (userCenter.isLoginSync()) {
            updateChannel((String) KVPreferences.INSTANCE.get("user_channel", ""));
        } else {
            userCenter.registerActionHandler(LoginAction.NOTIFY_LOGIN_SUCCESS, this);
        }
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public void invoke2() {
        String str = (String) KVPreferences.INSTANCE.get("user_channel", "");
        if (str.length() == 0) {
            return;
        }
        updateChannel(str);
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.channel.UserChannelProcessor$updateChannel$1 */
    /* JADX INFO: compiled from: UserChannelProcessor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.channel.UserChannelProcessor$updateChannel$1", m86453f = "UserChannelProcessor.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $channel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C229991(String str, Continuation<? super C229991> continuation) {
            super(2, continuation);
            this.$channel = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229991(this.$channel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229991) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<UpdateChannelResult> aPIResponseExecute;
            UpdateChannelResult updateChannelResultBody;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserLogger userLogger = UserLogger.INSTANCE;
            userLogger.m78665d("start update user channel: " + this.$channel);
            try {
                APICall<UpdateChannelResult> aPICallUpdateChannel = ((UserApiService) APICenter.get().create(UserApiService.class)).updateChannel(this.$channel);
                Boolean result = (aPICallUpdateChannel == null || (aPIResponseExecute = aPICallUpdateChannel.execute()) == null || (updateChannelResultBody = aPIResponseExecute.body()) == null) ? null : updateChannelResultBody.getResult();
                userLogger.m78665d("user channel: " + this.$channel + " update result: " + result);
                if (Intrinsics.areEqual(result, Boxing.boxBoolean(true))) {
                    KVPreferences kVPreferences = KVPreferences.INSTANCE;
                    kVPreferences.remove("user_channel");
                    kVPreferences.put("user_channel_updated", Boxing.boxBoolean(true));
                    ClipboardUtil.INSTANCE.clearClipboard(AppInfo.getAppContext());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }
    }

    public final Job updateChannel(String channel) {
        return CoroutineExtensionsKt.launch$default(AppInfo.getAppContext(), Dispatchers.getIO(), (CoroutineStart) null, new C229991(channel, null), 2, (Object) null);
    }
}
