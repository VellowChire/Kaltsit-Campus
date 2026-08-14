package com.tmall.campus.permission;

import com.tmall.campus.configcenter.ConfigUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PrivacyLinkProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/permission/PrivacyLinkProvider;", "", "", "getUserServiceLink", "()Ljava/lang/String;", "getPrivacyLink", "<init>", "()V", "campus_permission_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PrivacyLinkProvider {

    @NotNull
    public static final PrivacyLinkProvider INSTANCE = new PrivacyLinkProvider();

    @NotNull
    public final String getUserServiceLink() {
        return ConfigUtils.readStringConfig("user_agreement_url", "");
    }

    @NotNull
    public final String getPrivacyLink() {
        return ConfigUtils.readStringConfig("privacy_policy_url", "");
    }
}
