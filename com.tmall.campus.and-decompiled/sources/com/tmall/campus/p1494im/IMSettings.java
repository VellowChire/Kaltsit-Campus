package com.tmall.campus.p1494im;

import com.tmall.campus.configcenter.ConfigUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IMSettings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/im/IMSettings;", "", "", "getLongLinkAddress", "()Ljava/lang/String;", "getFileUploadService", "getMediaHost", "<init>", "()V", "campus_im_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class IMSettings {

    @NotNull
    public static final IMSettings INSTANCE = new IMSettings();

    @NotNull
    public final String getLongLinkAddress() {
        return ConfigUtils.readStringConfig("im_long_link_address", "");
    }

    @NotNull
    public final String getFileUploadService() {
        return ConfigUtils.readStringConfig("im_file_upload_service", "");
    }

    @NotNull
    public final String getMediaHost() {
        return ConfigUtils.readStringConfig("im_media_host", "");
    }
}
