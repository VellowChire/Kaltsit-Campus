package com.tmall.campus.nfc;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentFilter;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.didi.drouter.annotation.Router;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.campus.utils.ToastUtils;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import mtopsdk.network.impl.ResponseProtocolType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NfcReadWaterCardCodeActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/nfc/readWaterCardCode")
@Metadata(m86442d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u000b\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\b\u0010\u001a\u001a\u00020\u0010H\u0002J\u0012\u0010\u001b\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u0010H\u0014J\u0012\u0010\u001f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010 \u001a\u00020\u0010H\u0014J\b\u0010!\u001a\u00020\u0010H\u0014R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/nfc/NfcReadWaterCardCodeActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "btn", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getBtn", "()Landroid/widget/TextView;", "btn$delegate", "Lkotlin/Lazy;", "lifecycleCallback", "com/tmall/campus/nfc/NfcReadWaterCardCodeActivity$lifecycleCallback$1", "Lcom/tmall/campus/nfc/NfcReadWaterCardCodeActivity$lifecycleCallback$1;", "nfcAdapter", "Landroid/nfc/NfcAdapter;", "dispatchNFCIntent", "", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "getLayoutId", "", "getTrackPageName", "", "handleNdefRecords", WeexContainerFragment.KEY_INIT_DATA, "initView", "nfcReady", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", MessageID.onDestroy, "onNewIntent", MessageID.onPause, "onResume", "Companion", "campus_nfc_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NfcReadWaterCardCodeActivity extends BaseActivity {

    /* JADX INFO: renamed from: btn$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy btn = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.nfc.NfcReadWaterCardCodeActivity$btn$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.btn);
        }
    });

    @NotNull
    public final NfcReadWaterCardCodeActivity$lifecycleCallback$1 lifecycleCallback = new AppLifecycle.LifecycleCallback() { // from class: com.tmall.campus.nfc.NfcReadWaterCardCodeActivity$lifecycleCallback$1
        @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
        public void onBackground() {
            this.this$0.finish();
        }
    };

    @Nullable
    public NfcAdapter nfcAdapter;

    @Nullable
    /* JADX INFO: renamed from: getTrackPageName, reason: collision with other method in class */
    public Void m87410getTrackPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    public /* bridge */ /* synthetic */ String getTrackPageName() {
        return (String) m87410getTrackPageName();
    }

    public final TextView getBtn() {
        return (TextView) this.btn.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        requestWindowFeature(1);
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = (int) Resource.getDimens(R$dimen.dp_300);
            attributes.gravity = 80;
            window.setAttributes(attributes);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(this);
        this.nfcAdapter = defaultAdapter;
        if (defaultAdapter == null) {
            String string = getString(R$string.nfc_not_support);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtils.showToast$default(string, 0, 2, null);
            setResult(-1, new Intent().putExtra("reason", -2));
            finish();
            return;
        }
        if (defaultAdapter == null || !defaultAdapter.isEnabled()) {
            setResult(-1, new Intent().putExtra("reason", -3));
            finish();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_nfc_read;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        AppLifecycle.INSTANCE.registerAppLifecycleCallback(this.lifecycleCallback);
        getBtn().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.nfc.NfcReadWaterCardCodeActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NfcReadWaterCardCodeActivity.initView$lambda$0(this.f$0, view);
            }
        });
    }

    public static final void initView$lambda$0(NfcReadWaterCardCodeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        NfcAdapter nfcAdapter = this$0.nfcAdapter;
        if (nfcAdapter != null) {
            nfcAdapter.disableForegroundDispatch(this$0);
        }
        this$0.finish();
    }

    public final void nfcReady() {
        Intent intent = new Intent(this, (Class<?>) NfcReadWaterCardCodeActivity.class);
        intent.addFlags(536870912);
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 0);
        IntentFilter[] intentFilterArr = {new IntentFilter("android.nfc.action.TAG_DISCOVERED")};
        NfcAdapter nfcAdapter = this.nfcAdapter;
        if (nfcAdapter != null) {
            nfcAdapter.enableForegroundDispatch(this, activity, intentFilterArr, null);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        nfcReady();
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
        AppLifecycle.INSTANCE.unregisterAppLifecycleCallback(this.lifecycleCallback);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        dispatchNFCIntent(intent);
    }

    private final void dispatchNFCIntent(Intent intent) {
        NfcAdapter nfcAdapter = this.nfcAdapter;
        if (nfcAdapter == null || !nfcAdapter.isEnabled() || intent == null || !Intrinsics.areEqual(intent.getAction(), "android.nfc.action.TAG_DISCOVERED")) {
            setResult(-1, new Intent().putExtra("reason", -4));
            finish();
        } else {
            handleNdefRecords(intent);
        }
    }

    public final void handleNdefRecords(Intent intent) {
        try {
            Tag tag = (Tag) intent.getParcelableExtra("android.nfc.extra.TAG");
            if (tag == null) {
                finish();
                setResult(-1, new Intent().putExtra("reason", -4));
                return;
            }
            byte[] id = tag.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(id, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new Function1<Byte, CharSequence>() { // from class: com.tmall.campus.nfc.NfcReadWaterCardCodeActivity$handleNdefRecords$id$1
                @NotNull
                public final CharSequence invoke(byte b) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    return str;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Byte b) {
                    return invoke(b.byteValue());
                }
            }, 30, (Object) null);
            Logger.d$default(Logger.INSTANCE, "NfcReadActivity", ResponseProtocolType.f78465ID + strJoinToString$default, null, 4, null);
            setResult(-1, new Intent().putExtra("id", strJoinToString$default));
            finish();
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "NfcReadActivity", "dispatchNFCIntent: " + e.getMessage(), null, 4, null);
            setResult(-1, new Intent().putExtra("reason", -4));
            finish();
        }
    }
}
