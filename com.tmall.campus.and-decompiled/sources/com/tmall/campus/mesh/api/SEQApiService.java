package com.tmall.campus.mesh.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SEQApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH'J0\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\u0006H'¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/mesh/api/SEQApiService;", "", "getSeq", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/mesh/api/SeqResponse;", "meshId", "", "uniAddr", "", "updateSeq", "seq", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface SEQApiService {
    @API(value = "mtop.tmall.campus.guide.mesh.seq.get.usr", version = "1.0")
    @Nullable
    APICall<SeqResponse> getSeq(@Field("meshId") long meshId, @Field("uniAddr") @NotNull String uniAddr);

    @API(value = "mtop.tmall.campus.guide.dorm.mesh.seq.update.usr", version = "1.0")
    @Nullable
    APICall<Object> updateSeq(@Field("meshId") long meshId, @Field("uniAddr") @NotNull String uniAddr, @Field("seq") long seq);
}
