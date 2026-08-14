package com.tmall.campus.receiveshare.api;

import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: PrintApiRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010\rJ4\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J6\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010\rJ@\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H\u0086@¢\u0006\u0002\u0010\u0016R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/receiveshare/api/PrintApiRepository;", "", "()V", "printApiService", "Lcom/tmall/campus/receiveshare/api/PrintApiService;", "kotlin.jvm.PlatformType", "addToPrintList", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/receiveshare/api/PrintDataWrapper;", "md5", "", "name", "campusAreaCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "askEncodeSuc", "isImage", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkFile", "encode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOssToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "campus_receiveshare_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PrintApiRepository {

    @NotNull
    public static final PrintApiRepository INSTANCE = new PrintApiRepository();
    public static PrintApiService printApiService = (PrintApiService) APICenter.get().create(PrintApiService.class);

    @Nullable
    public final Object checkFile(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super BaseResponse<PrintDataWrapper>> continuation) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("md5", str);
        jSONObject.put("name", str2);
        jSONObject.put("campusAreaCode", str3);
        jSONObject.put("isv", "ZHAI_YIN");
        jSONObject.put("businessType", "PRINTER");
        PrintApiService printApiService2 = printApiService;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        APICall<PrintDataWrapper> aPICallRequest = printApiService2.request("FILE_CHECK", string);
        if (aPICallRequest == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallRequest, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getOssToken(@NotNull Continuation<? super BaseResponse<PrintDataWrapper>> continuation) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, "USER_FILE_DIR");
        jSONObject.put("isv", "ZHAI_YIN");
        jSONObject.put("businessType", "PRINTER");
        PrintApiService printApiService2 = printApiService;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        APICall<PrintDataWrapper> aPICallRequest = printApiService2.request("OSS_UPLOAD_CONFIG_GET", string);
        if (aPICallRequest == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallRequest, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object encode(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @NotNull Continuation<? super BaseResponse<PrintDataWrapper>> continuation) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("md5", str);
        jSONObject.put("name", str2);
        jSONObject.put("campusAreaCode", str3);
        jSONObject.put("medium", "A4");
        if (Intrinsics.areEqual(bool, Boxing.boxBoolean(true))) {
            jSONObject.put("cropping", "SHRINK");
        }
        jSONObject.put("isv", "ZHAI_YIN");
        jSONObject.put("businessType", "PRINTER");
        PrintApiService printApiService2 = printApiService;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        APICall<PrintDataWrapper> aPICallRequest = printApiService2.request("OSS_KEY_GIVE_ISV", string);
        if (aPICallRequest == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallRequest, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object askEncodeSuc(@Nullable String str, @Nullable String str2, boolean z, @NotNull Continuation<? super BaseResponse<PrintDataWrapper>> continuation) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("md5", str);
        jSONObject.put(UTDataCollectorNodeColumn.PAGE, 1);
        jSONObject.put(DinamicConstant.DEFAULT_TEMPLATE_TYPE, 1);
        jSONObject.put("campusAreaCode", str2);
        jSONObject.put("medium", "A4");
        if (z) {
            jSONObject.put("cropping", "SHRINK");
        }
        jSONObject.put("isv", "ZHAI_YIN");
        jSONObject.put("businessType", "PRINTER");
        PrintApiService printApiService2 = printApiService;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        APICall<PrintDataWrapper> aPICallRequest = printApiService2.request("PREVIEW_JPG_GET", string);
        if (aPICallRequest == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallRequest, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object addToPrintList(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super BaseResponse<PrintDataWrapper>> continuation) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fileId", str);
        jSONObject.put("name", str2);
        jSONObject.put("source", "upload");
        jSONObject.put("campusAreaCode", str3);
        jSONObject.put("medium", "A4");
        jSONObject.put("isv", "ZHAI_YIN");
        jSONObject.put("businessType", "PRINTER");
        PrintApiService printApiService2 = printApiService;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        APICall<PrintDataWrapper> aPICallRequest = printApiService2.request("SAVE_PRINT_LIST_GET", string);
        if (aPICallRequest == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallRequest, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
