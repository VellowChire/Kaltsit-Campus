package com.tmall.campus.nfc.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NfcApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u0006H'¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/nfc/api/NfcApiService;", "", "parseCard", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/nfc/api/UserParseCardResponse;", "url", "", "channel", "campus_nfc_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface NfcApiService {
    @API(value = "mtop.tmall.campus.guide.nfc.card.usr.parse", version = "1.0")
    @Nullable
    APICall<UserParseCardResponse> parseCard(@Field("url") @Nullable String url, @Field("channel") @NotNull String channel);

    /* JADX INFO: compiled from: NfcApiService.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ APICall parseCard$default(NfcApiService nfcApiService, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parseCard");
            }
            if ((i & 2) != 0) {
                str2 = "android_app";
            }
            return nfcApiService.parseCard(str, str2);
        }
    }
}
