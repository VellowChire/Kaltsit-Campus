package com.tmall.campus.nfc;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.nfc.NdefMessage;
import android.nfc.NfcAdapter;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.wireless.security.SecExceptionCode;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.nfc.api.UserParseCardResponse;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.route.Router;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NfcDispatchActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0002J\u000e\u0010\u0017\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0014H\u0002J\u0012\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u000eH\u0014J\u0012\u0010\u001f\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010 \u001a\u00020\u000eH\u0014J\b\u0010!\u001a\u00020\u000eH\u0014J\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0014H\u0002J\b\u0010$\u001a\u00020\u000eH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/nfc/NfcDispatchActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "nfcAdapter", "Landroid/nfc/NfcAdapter;", "nfcDispatchViewModel", "Lcom/tmall/campus/nfc/NfcDispatchViewModel;", "getNfcDispatchViewModel", "()Lcom/tmall/campus/nfc/NfcDispatchViewModel;", "nfcDispatchViewModel$delegate", "Lkotlin/Lazy;", "pendingIntent", "Landroid/app/PendingIntent;", "dispatchNFCIntent", "", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "getLayoutId", "", "getTrackPageName", "", "handleMemberCodeUri", "target", "handleNdefRecords", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "oldJumpToMember", NativeModel.JSON_KEY_SCHEME, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", MessageID.onDestroy, "onNewIntent", MessageID.onPause, "onResume", "realJump", "handleTarget", "startWork", "Companion", "campus_nfc_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNfcDispatchActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NfcDispatchActivity.kt\ncom/tmall/campus/nfc/NfcDispatchActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,178:1\n1#2:179\n29#3:180\n29#3:181\n29#3:182\n*S KotlinDebug\n*F\n+ 1 NfcDispatchActivity.kt\ncom/tmall/campus/nfc/NfcDispatchActivity\n*L\n110#1:180\n152#1:181\n162#1:182\n*E\n"})
public final class NfcDispatchActivity extends BaseActivity {

    @Nullable
    public NfcAdapter nfcAdapter;

    /* JADX INFO: renamed from: nfcDispatchViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy nfcDispatchViewModel = LazyKt__LazyJVMKt.lazy(new Function0<NfcDispatchViewModel>() { // from class: com.tmall.campus.nfc.NfcDispatchActivity$nfcDispatchViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final NfcDispatchViewModel invoke() {
            return (NfcDispatchViewModel) new ViewModelProvider(this.this$0).get(NfcDispatchViewModel.class);
        }
    });
    public PendingIntent pendingIntent;

    /* JADX INFO: renamed from: com.tmall.campus.nfc.NfcDispatchActivity$handleNdefRecords$1 */
    /* JADX INFO: compiled from: NfcDispatchActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.nfc.NfcDispatchActivity", m86453f = "NfcDispatchActivity.kt", m86454i = {0}, m86455l = {SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA}, m86456m = "handleNdefRecords", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C225921 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C225921(Continuation<? super C225921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NfcDispatchActivity.this.handleNdefRecords(this);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return 0;
    }

    public final NfcDispatchViewModel getNfcDispatchViewModel() {
        return (NfcDispatchViewModel) this.nfcDispatchViewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        StatusBarUtil.setTranslucentStatus(this);
        this.nfcAdapter = NfcAdapter.getDefaultAdapter(this);
        Intent intent = new Intent(this, (Class<?>) NfcDispatchActivity.class);
        intent.addFlags(536870912);
        Unit unit = Unit.INSTANCE;
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, AMapEngineUtils.HALF_MAX_P20_WIDTH);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        this.pendingIntent = activity;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        NfcAdapter nfcAdapter = this.nfcAdapter;
        if (nfcAdapter != null) {
            PendingIntent pendingIntent = this.pendingIntent;
            if (pendingIntent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pendingIntent");
                pendingIntent = null;
            }
            nfcAdapter.enableForegroundDispatch(this, pendingIntent, null, null);
        }
        dispatchNFCIntent(getIntent());
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        dispatchNFCIntent(intent);
    }

    public static final void startWork$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        MutableLiveData<BaseResponse<UserParseCardResponse>> nfcCardInfo = getNfcDispatchViewModel().getNfcCardInfo();
        final Function1<BaseResponse<UserParseCardResponse>, Unit> function1 = new Function1<BaseResponse<UserParseCardResponse>, Unit>() { // from class: com.tmall.campus.nfc.NfcDispatchActivity.startWork.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<UserParseCardResponse> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x0085 A[Catch: Exception -> 0x0061, TryCatch #0 {Exception -> 0x0061, blocks: (B:9:0x0013, B:12:0x001c, B:15:0x0023, B:17:0x0044, B:19:0x004c, B:21:0x0058, B:24:0x0063, B:25:0x007c, B:26:0x0085, B:28:0x008d), top: B:34:0x0013 }] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke2(@Nullable BaseResponse<UserParseCardResponse> baseResponse) {
                UserParseCardResponse data;
                String jumpUrl = (baseResponse == null || (data = baseResponse.getData()) == null) ? null : data.getJumpUrl();
                if (baseResponse != null) {
                    try {
                        if (baseResponse.getIsSuccessful() && jumpUrl != null && !StringsKt__StringsJVMKt.isBlank(jumpUrl)) {
                            Uri uri = Uri.parse(jumpUrl);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                            Uri uriBuild = uri.buildUpon().appendQueryParameter("nfc", "1").build();
                            NfcDispatcher nfcDispatcher = NfcDispatcher.INSTANCE;
                            if (nfcDispatcher.isCoolLaunch()) {
                                UserParseCardResponse data2 = baseResponse.getData();
                                if (data2 != null && Intrinsics.areEqual(data2.getDirect(), Boolean.TRUE)) {
                                    NfcDispatchActivity nfcDispatchActivity = NfcDispatchActivity.this;
                                    Intrinsics.checkNotNull(uriBuild);
                                    nfcDispatcher.handle(nfcDispatchActivity, uriBuild);
                                } else {
                                    String string = uriBuild.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    nfcDispatcher.setPendingUri(string);
                                    Router.INSTANCE.navigation(NfcDispatchActivity.this, "/main/splash", new Pair[0]);
                                }
                            } else {
                                NfcDispatchActivity nfcDispatchActivity2 = NfcDispatchActivity.this;
                                Intrinsics.checkNotNull(uriBuild);
                                nfcDispatcher.handle(nfcDispatchActivity2, uriBuild);
                            }
                        } else if (NfcDispatcher.INSTANCE.isCoolLaunch()) {
                            Router.INSTANCE.navigation(NfcDispatchActivity.this, "/main/page", new Pair[0]);
                        }
                    } catch (Exception e) {
                        Logger.e$default(Logger.INSTANCE, "NFCDispatch", "parse jumpUrl " + jumpUrl + " fail: " + e.getMessage(), null, 4, null);
                    }
                }
                NfcDispatchActivity.this.finish();
            }
        };
        nfcCardInfo.observe(this, new Observer() { // from class: com.tmall.campus.nfc.NfcDispatchActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NfcDispatchActivity.startWork$lambda$1(function1, obj);
            }
        });
    }

    public final void dispatchNFCIntent(Intent intent) {
        NfcAdapter nfcAdapter = this.nfcAdapter;
        if (nfcAdapter == null || !nfcAdapter.isEnabled() || intent == null || !Intrinsics.areEqual(intent.getAction(), "android.nfc.action.NDEF_DISCOVERED")) {
            finish();
        } else {
            CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C225911(null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.nfc.NfcDispatchActivity$dispatchNFCIntent$1 */
    /* JADX INFO: compiled from: NfcDispatchActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.nfc.NfcDispatchActivity$dispatchNFCIntent$1", m86453f = "NfcDispatchActivity.kt", m86454i = {}, m86455l = {97}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C225911(Continuation<? super C225911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NfcDispatchActivity.this.new C225911(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NfcDispatchActivity nfcDispatchActivity = NfcDispatchActivity.this;
                this.label = 1;
                if (nfcDispatchActivity.handleNdefRecords(this) == coroutine_suspended) {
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e5 A[Catch: Exception -> 0x00d1, TryCatch #1 {Exception -> 0x00d1, blocks: (B:19:0x003c, B:21:0x0048, B:24:0x004d, B:26:0x00ca, B:37:0x00e5, B:31:0x00d4, B:34:0x00de, B:41:0x00f6, B:44:0x00fd, B:45:0x0101, B:46:0x0105), top: B:53:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleNdefRecords(Continuation<? super Unit> continuation) {
        C225921 c225921;
        NfcDispatchActivity nfcDispatchActivity;
        if (continuation instanceof C225921) {
            c225921 = (C225921) continuation;
            int i = c225921.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c225921.label = i - Integer.MIN_VALUE;
            } else {
                c225921 = new C225921(continuation);
            }
        }
        Object obj = c225921.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c225921.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                Parcelable[] parcelableArrayExtra = getIntent().getParcelableArrayExtra("android.nfc.extra.NDEF_MESSAGES");
                if (parcelableArrayExtra != null && parcelableArrayExtra.length != 0) {
                    Parcelable parcelable = parcelableArrayExtra[0];
                    Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type android.nfc.NdefMessage");
                    byte[] payload = ((NdefMessage) parcelable).getRecords()[0].getPayload();
                    Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                    String str = new String(payload, Charsets.UTF_8);
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                    Logger logger = Logger.INSTANCE;
                    Logger.d$default(logger, "NFCDispatch", "payload: " + str, null, 4, null);
                    String queryParameter = uri.getQueryParameter(NativeModel.JSON_KEY_SCHEME);
                    String queryParameter2 = uri.getQueryParameter("id");
                    uri.getQueryParameter("bizId");
                    uri.getQueryParameter(AlipayConstant.SSO_ALIPAY_UUID_KEY);
                    String queryParameter3 = uri.getQueryParameter("bizType");
                    String queryParameter4 = uri.getQueryParameter("mac");
                    logger.viewClick("page_nfc_dispatch", BlockEnum.NFC_PAYLOAD.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, str));
                    if (queryParameter2 == null || StringsKt__StringsJVMKt.isBlank(queryParameter2)) {
                        if (Intrinsics.areEqual(queryParameter3, "doorLock") && queryParameter4 != null && !StringsKt__StringsJVMKt.isBlank(queryParameter4)) {
                            NfcDispatchViewModel nfcDispatchViewModel = getNfcDispatchViewModel();
                            c225921.L$0 = this;
                            c225921.label = 1;
                            if (nfcDispatchViewModel.parseCard(str, c225921) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else if (queryParameter != null && !StringsKt__StringsJVMKt.isBlank(queryParameter)) {
                            oldJumpToMember(queryParameter);
                        } else {
                            realJump(str);
                        }
                    }
                }
                return Unit.INSTANCE;
            } catch (Exception e) {
                e = e;
                nfcDispatchActivity = this;
                Logger.d$default(Logger.INSTANCE, "NFCDispatch", "dispatchNFCIntent: " + e.getMessage(), null, 4, null);
                nfcDispatchActivity.finish();
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            nfcDispatchActivity = (NfcDispatchActivity) c225921.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e2) {
                e = e2;
                Logger.d$default(Logger.INSTANCE, "NFCDispatch", "dispatchNFCIntent: " + e.getMessage(), null, 4, null);
                nfcDispatchActivity.finish();
            }
        }
        return Unit.INSTANCE;
    }

    public final void oldJumpToMember(String scheme) throws UnsupportedEncodingException {
        String strDecode = URLDecoder.decode(scheme, "UTF-8");
        Logger.d$default(Logger.INSTANCE, "NFCDispatch", "target: " + strDecode, null, 4, null);
        String strHandleMemberCodeUri = handleMemberCodeUri(strDecode);
        if (strHandleMemberCodeUri == null || StringsKt__StringsJVMKt.isBlank(strHandleMemberCodeUri)) {
            finish();
        } else {
            realJump(strHandleMemberCodeUri);
        }
    }

    public final void realJump(String handleTarget) {
        NfcDispatcher nfcDispatcher = NfcDispatcher.INSTANCE;
        if (!nfcDispatcher.isCoolLaunch()) {
            Uri uri = Uri.parse(handleTarget);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            nfcDispatcher.handle(this, uri);
        } else {
            nfcDispatcher.setPendingUri(handleTarget);
            Router.INSTANCE.navigation(this, "/main/splash", new Pair[0]);
        }
        finish();
    }

    public final String handleMemberCodeUri(String target) {
        if (target == null || StringsKt__StringsJVMKt.isBlank(target)) {
            return null;
        }
        Uri uri = Uri.parse(target);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        return (StringsKt__StringsKt.contains$default((CharSequence) target, (CharSequence) "/main/page", false, 2, (Object) null) && Intrinsics.areEqual(uri.getQueryParameter("tab"), "membercode")) ? uri.buildUpon().appendQueryParameter("channel", "nfc").build().toString() : target;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        NfcAdapter nfcAdapter = this.nfcAdapter;
        if (nfcAdapter != null) {
            nfcAdapter.disableForegroundDispatch(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_nfc_dispatch";
    }
}
