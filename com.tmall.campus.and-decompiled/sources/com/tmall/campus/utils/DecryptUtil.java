package com.tmall.campus.utils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DecryptUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/utils/DecryptUtil;", "", "()V", "decryptUserId", "", "userId", "encryptUserId", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class DecryptUtil {

    @NotNull
    public static final DecryptUtil INSTANCE = new DecryptUtil();

    @Nullable
    public final String decryptUserId(@Nullable String userId) throws UnsupportedEncodingException {
        if (userId == null) {
            return null;
        }
        return AESUtils.INSTANCE.decrypt(URLDecoder.decode(userId, "UTF-8"));
    }

    @Nullable
    public final String encryptUserId(@Nullable String userId) {
        if (userId == null) {
            return null;
        }
        return URLEncoder.encode(AESUtils.INSTANCE.encrypt(userId), "UTF-8");
    }
}
