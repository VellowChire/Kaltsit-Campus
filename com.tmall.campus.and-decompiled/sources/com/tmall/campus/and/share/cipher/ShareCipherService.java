package com.tmall.campus.and.share.cipher;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareCipherService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J4\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\b\b\u0001\u0010\b\u001a\u00020\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0006H'¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/and/share/cipher/ShareCipherService;", "", "cipherAnalyze", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/and/share/cipher/ShareCipherInfo;", "cipher", "", "cipherCreate", "shareLinkBusinessType", "originalUrl", "businessParam", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface ShareCipherService {
    @API(value = "mtop.tmall.campus.guide.user.share.cipher.analyze", version = "1.0")
    @Nullable
    APICall<ShareCipherInfo> cipherAnalyze(@Field("cipher") @NotNull String cipher);

    @API(value = "mtop.tmall.campus.guide.user.share.cipher.create", version = "1.0")
    @Nullable
    APICall<ShareCipherInfo> cipherCreate(@Field("shareLinkBusinessType") @NotNull String shareLinkBusinessType, @Field("originalUrl") @Nullable String originalUrl, @Field("businessParam") @Nullable String businessParam);
}
