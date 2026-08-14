package com.tmall.campus.community.widget;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.route.LocalUrls;
import com.tmall.campus.route.Router;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: WidgetDispatchActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\u000e\u001a\u00020\u0004H\u0002¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/community/widget/WidgetDispatchActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "dispatchIntent", "", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "handleWidgetRoutePath", "", FileProvider.ATTR_PATH, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "openMainActivity", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nWidgetDispatchActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetDispatchActivity.kt\ncom/tmall/campus/community/widget/WidgetDispatchActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1#2:89\n*E\n"})
public final class WidgetDispatchActivity extends AppCompatActivity {

    @NotNull
    public static final String aiAssistantUrl;

    @NotNull
    public static final String aiFortuneUrl;

    static {
        LocalUrls localUrls = LocalUrls.INSTANCE;
        aiAssistantUrl = localUrls.getAIAssistantUrl();
        aiFortuneUrl = localUrls.getAIFortuneTellingUrl();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dispatchIntent(getIntent());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        dispatchIntent(intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void dispatchIntent(Intent intent) {
        String block;
        WidgetLogger widgetLogger = WidgetLogger.INSTANCE;
        String[] strArr = new String[3];
        strArr[0] = "dispatchIntent";
        strArr[1] = String.valueOf(intent != null ? intent.getStringExtra("route_path") : null);
        strArr[2] = String.valueOf(intent != null ? intent.getStringExtra("question") : null);
        widgetLogger.report("WidgetDispatchActivity", strArr);
        if (intent == null) {
            openMainActivity();
            return;
        }
        String stringExtra = intent.getStringExtra("widget_type");
        if (stringExtra == null) {
            block = "unKnown";
        } else {
            int iHashCode = stringExtra.hashCode();
            if (iHashCode != -1491158195) {
                if (iHashCode != -319419889) {
                    if (iHashCode == 121407036 && stringExtra.equals("AI_FORTUNE_TELLING")) {
                        block = BlockEnum.FORTUNE_TELLING_WIDGET.getBlock();
                    }
                } else if (stringExtra.equals("AI_ASSISTANT_SMALL")) {
                    block = BlockEnum.ASSISTANT_WIDGET_2X2.getBlock();
                }
            } else if (stringExtra.equals("AI_ASSISTANT_MEDIUM")) {
                block = BlockEnum.ASSISTANT_WIDGET_4X2.getBlock();
            }
        }
        Logger logger = Logger.INSTANCE;
        String stringExtra2 = intent.getStringExtra("question");
        logger.viewClick("page_widget_dispatch", block, stringExtra2 != null ? UTDataUtil.INSTANCE.getArgsData(null, stringExtra2) : null);
        String stringExtra3 = intent.getStringExtra("route_path");
        if (stringExtra3 == null || StringsKt__StringsJVMKt.isBlank(stringExtra3)) {
            openMainActivity();
            return;
        }
        String strHandleWidgetRoutePath = handleWidgetRoutePath(intent, stringExtra3);
        WidgetDispatcher widgetDispatcher = WidgetDispatcher.INSTANCE;
        if (widgetDispatcher.isCoolLaunch()) {
            widgetDispatcher.setPendingUri(strHandleWidgetRoutePath);
            widgetLogger.report("WidgetDispatchActivity", "dispatchIntent", "coolLaunch");
            Router.INSTANCE.navigation(this, "/main/splash", new Pair[0]);
        } else {
            widgetLogger.report("WidgetDispatchActivity", "dispatchIntent", "hotLaunch");
            Uri uri = Uri.parse(strHandleWidgetRoutePath);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            widgetDispatcher.handle(this, uri);
        }
        finish();
    }

    private final void openMainActivity() {
        Router.INSTANCE.navigation(this, "/main/splash", new Pair[0]);
        finish();
    }

    public final String handleWidgetRoutePath(Intent intent, String path) {
        if (!Intrinsics.areEqual(path, "/web/ai/assistant")) {
            return Intrinsics.areEqual(path, "/web/ai/fortune") ? aiFortuneUrl : path;
        }
        String stringExtra = intent.getStringExtra("question");
        Uri.Builder builderBuildUpon = Uri.parse(aiAssistantUrl).buildUpon();
        if (stringExtra != null && !StringsKt__StringsJVMKt.isBlank(stringExtra)) {
            builderBuildUpon.appendQueryParameter("question", URLEncoder.encode(stringExtra, "UTF-8"));
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
