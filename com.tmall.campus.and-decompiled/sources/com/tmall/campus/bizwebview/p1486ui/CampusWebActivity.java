package com.tmall.campus.bizwebview.p1486ui;

import com.didi.drouter.annotation.Router;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.webview.base.WebViewActivity;
import com.tmall.campus.webview.event.StandardEventDispatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: CampusWebActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/web/open")
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/ui/CampusWebActivity;", "Lcom/tmall/campus/webview/base/WebViewActivity;", "()V", "isUTPageTrackEnabled", "", "needDetectScreenshot", "onBackPressed", "", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCampusWebActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusWebActivity.kt\ncom/tmall/campus/bizwebview/ui/CampusWebActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n1#2:24\n*E\n"})
public final class CampusWebActivity extends WebViewActivity {
    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public boolean isUTPageTrackEnabled() {
        return false;
    }

    @Override // com.tmall.campus.webview.base.WebViewActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        String stringExtra = getIntent().getStringExtra("cancelEvent");
        if (stringExtra != null) {
            StandardEventDispatcher.INSTANCE.sendWebCancelEvent(stringExtra);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseScreenshotActivity
    public boolean needDetectScreenshot() {
        if (!super.needDetectScreenshot()) {
            return false;
        }
        String url = getUrl();
        return url == null || !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) LocalUrlConfig.getFeedbackUrl$default(LocalUrlConfig.INSTANCE, null, 1, null), false, 2, (Object) null);
    }
}
