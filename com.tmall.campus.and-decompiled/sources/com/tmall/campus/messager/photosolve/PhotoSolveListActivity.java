package com.tmall.campus.messager.photosolve;

import android.view.ViewGroup;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.didi.drouter.annotation.Router;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveConversion;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveConversionResponse;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveRepository;
import com.tmall.campus.p1490dx.base.DxResponse;
import com.tmall.campus.p1490dx.base.SingleDxActivity;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSolveListActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/photoSolve/history")
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u0004H\u0016J\u000e\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/PhotoSolveListActivity;", "Lcom/tmall/campus/dx/base/SingleDxActivity;", "()V", "vg", "Landroid/view/ViewGroup;", "kotlin.jvm.PlatformType", "getVg", "()Landroid/view/ViewGroup;", "vg$delegate", "Lkotlin/Lazy;", "getContainer", "getDxResponse", "Lcom/tmall/campus/dx/base/DxResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLayoutId", "", "getTrackPageName", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PhotoSolveListActivity extends SingleDxActivity {

    /* JADX INFO: renamed from: vg$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy vg = LazyKt__LazyJVMKt.lazy(new Function0<ViewGroup>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveListActivity$vg$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            return (ViewGroup) this.this$0.findViewById(R$id.container);
        }
    });

    /* JADX INFO: renamed from: com.tmall.campus.messager.photosolve.PhotoSolveListActivity$getDxResponse$1 */
    /* JADX INFO: compiled from: PhotoSolveListActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.photosolve.PhotoSolveListActivity", m86453f = "PhotoSolveListActivity.kt", m86454i = {}, m86455l = {23}, m86456m = "getDxResponse", m86457n = {}, m86458s = {})
    public static final class C225571 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C225571(Continuation<? super C225571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhotoSolveListActivity.this.getDxResponse(this);
        }
    }

    public final ViewGroup getVg() {
        return (ViewGroup) this.vg.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.tmall.campus.p1490dx.base.SingleDxActivity
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getDxResponse(@NotNull Continuation<? super DxResponse> continuation) {
        C225571 c225571;
        String templateName;
        String templateUrl;
        ArrayList<PhotoSolveConversion> data;
        PhotoSolveConversionResponse photoSolveConversionResponse;
        ArrayList<PhotoSolveConversion> data2;
        Long templateVersion;
        if (continuation instanceof C225571) {
            c225571 = (C225571) continuation;
            int i = c225571.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c225571.label = i - Integer.MIN_VALUE;
            } else {
                c225571 = new C225571(continuation);
            }
        }
        Object list = c225571.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c225571.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(list);
            PhotoSolveRepository photoSolveRepository = PhotoSolveRepository.INSTANCE;
            c225571.label = 1;
            list = photoSolveRepository.getList(1, 10, c225571);
            if (list == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(list);
        }
        BaseResponse baseResponse = (BaseResponse) list;
        JSONObject object = null;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            DXTemplateItem dXTemplateItem = new DXTemplateItem();
            PhotoSolveConversionResponse photoSolveConversionResponse2 = (PhotoSolveConversionResponse) baseResponse.getData();
            if (photoSolveConversionResponse2 == null || (templateName = photoSolveConversionResponse2.getTemplateName()) == null) {
                templateName = "ai_questions_history";
            }
            dXTemplateItem.name = templateName;
            PhotoSolveConversionResponse photoSolveConversionResponse3 = (PhotoSolveConversionResponse) baseResponse.getData();
            dXTemplateItem.version = (photoSolveConversionResponse3 == null || (templateVersion = photoSolveConversionResponse3.getTemplateVersion()) == null) ? 4L : templateVersion.longValue();
            PhotoSolveConversionResponse photoSolveConversionResponse4 = (PhotoSolveConversionResponse) baseResponse.getData();
            if (photoSolveConversionResponse4 == null || (templateUrl = photoSolveConversionResponse4.getTemplateUrl()) == null) {
                templateUrl = "https://dinamicx.alibabausercontent.com/l_pub/ai_questions_history/1743396855587/ai_questions_history.zip";
            }
            dXTemplateItem.templateUrl = templateUrl;
            try {
                PhotoSolveConversionResponse photoSolveConversionResponse5 = (PhotoSolveConversionResponse) baseResponse.getData();
                if (photoSolveConversionResponse5 != null && (data = photoSolveConversionResponse5.getData()) != null && data.isEmpty() && (photoSolveConversionResponse = (PhotoSolveConversionResponse) baseResponse.getData()) != null && (data2 = photoSolveConversionResponse.getData()) != null) {
                    PhotoSolveConversion photoSolveConversion = new PhotoSolveConversion(null, null, null, null, null, null, null);
                    photoSolveConversion.setEmpty(Boxing.boxBoolean(true));
                    Boxing.boxBoolean(data2.add(photoSolveConversion));
                }
                object = JSON.parseObject(JSON.toJSONString(baseResponse.getData()));
            } catch (Exception e) {
                Logger.error("DX", "parseDx: " + e.getMessage(), new String[0]);
            }
            return new DxResponse(dXTemplateItem, object, null, 4, null);
        }
        return new DxResponse(null, null, baseResponse != null ? baseResponse.getCode() : null);
    }

    @Override // com.tmall.campus.p1490dx.base.SingleDxActivity
    @NotNull
    public ViewGroup getContainer() {
        ViewGroup vg = getVg();
        Intrinsics.checkNotNullExpressionValue(vg, "<get-vg>(...)");
        return vg;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_photo_solve_list;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_photosolve_history";
    }
}
