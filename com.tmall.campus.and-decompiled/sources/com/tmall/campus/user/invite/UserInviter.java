package com.tmall.campus.user.invite;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserLogger;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import mtopsdk.mtop.domain.EnvModeEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserInviter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\f\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/user/invite/UserInviter;", "", "", "clipboard", "", "process", "(Ljava/lang/String;)Z", "inviteCode", "openInviteCodeBindPage", "text", "isInviteCode", "isShowInviteCodePage", "()Z", "isShowBindPage", "Z", "setShowBindPage", "(Z)V", "<init>", "()V", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class UserInviter {

    @NotNull
    public static final UserInviter INSTANCE = new UserInviter();
    public static volatile boolean isShowBindPage;

    public final boolean process(@Nullable String clipboard) {
        if (!AppInfo.INSTANCE.isFirstLaunch()) {
            UserLogger.INSTANCE.m78665d("not first launch, skip process invite code");
            return false;
        }
        if (clipboard == null || clipboard.length() == 0) {
            UserLogger.INSTANCE.m78665d("clipboard data is empty");
            return false;
        }
        if (!isInviteCode(clipboard)) {
            UserLogger.INSTANCE.m78665d("not invite code, skip");
            return false;
        }
        UserLogger.INSTANCE.m78665d("invite code: " + clipboard);
        return openInviteCodeBindPage(clipboard);
    }

    public final boolean isInviteCode(String text) {
        return new Regex(ConfigUtils.readStringConfig("config_invite_code_pattern", "^(\\d{8}|\\d{5})$")).matches(text);
    }

    public final boolean isShowInviteCodePage() {
        return ((Boolean) KVPreferences.INSTANCE.get("isShowBindCode", Boolean.FALSE)).booleanValue();
    }

    public final boolean openInviteCodeBindPage(@Nullable String inviteCode) {
        if (isShowBindPage) {
            UserLogger.INSTANCE.m78665d("invite code page has been displayed, skip");
            return false;
        }
        if (isShowInviteCodePage()) {
            isShowBindPage = true;
            UserLogger.INSTANCE.m78665d("invite code page has been displayed, skip");
            return false;
        }
        String stringConfig = ConfigUtils.readStringConfig(AppInfo.INSTANCE.getEnv() == EnvModeEnum.ONLINE.getEnvMode() ? "bind_invite_code_url" : "bind_invite_code_url_pre", "");
        if (stringConfig.length() == 0) {
            return false;
        }
        Uri.Builder builderBuildUpon = Uri.parse(stringConfig).buildUpon();
        if (!TextUtils.isEmpty(inviteCode)) {
            builderBuildUpon = builderBuildUpon.appendQueryParameter("code", inviteCode).appendQueryParameter("source", "signUp");
        } else {
            builderBuildUpon.appendQueryParameter("source", "signUp");
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Activity top2 = ActivityStack.INSTANCE.getTop();
        if (top2 != null) {
            RouterExtensionsKt.navigateToWebView(top2, string);
        }
        isShowBindPage = true;
        KVPreferences.INSTANCE.put("isShowBindCode", Boolean.TRUE);
        UserLogger.INSTANCE.m78665d("open invite code page, url: " + string);
        return true;
    }
}
