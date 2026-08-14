package com.tmall.campus.launcher;

import android.os.SystemClock;
import androidx.lifecycle.ViewModel;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.api.AdRepository;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1481ad.manager.AdResourceManager;
import com.tmall.campus.p1481ad.mapper.AdMapper;
import com.tmall.campus.p1481ad.ubixad.splashad.track.SplashTracker;
import com.tmall.campus.p1481ad.ubixad.splashad.utils.SplashAdUtil;
import com.tmall.campus.utils.AppInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: compiled from: SplashViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0002\u0010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/launcher/SplashViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "resourceId", "", "getAdResource", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SplashViewModel extends ViewModel {

    @NotNull
    public String resourceId;

    /* JADX INFO: renamed from: com.tmall.campus.launcher.SplashViewModel$getAdResource$1 */
    /* JADX INFO: compiled from: SplashViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.launcher.SplashViewModel", m86453f = "SplashViewModel.kt", m86454i = {0, 1, 1, 1}, m86455l = {33, 46}, m86456m = "getAdResource", m86457n = {"apiStartTime", "response", "apiStartTime", "startTime"}, m86458s = {"J$0", "L$0", "J$0", "J$1"})
    public static final class C223471 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C223471(Continuation<? super C223471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SplashViewModel.this.getAdResource(this);
        }
    }

    public SplashViewModel() {
        this.resourceId = AppInfo.INSTANCE.getEnv() == 0 ? "16" : AgooConstants.ACK_PACK_ERROR;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAdResource(@NotNull Continuation<? super String> continuation) {
        C223471 c223471;
        long jUptimeMillis;
        long j;
        BaseResponse baseResponse;
        Exception e;
        long jUptimeMillis2;
        List<String> adDownloadUrl;
        AdResourceManager adResourceManager;
        long j2;
        if (continuation instanceof C223471) {
            c223471 = (C223471) continuation;
            int i = c223471.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c223471.label = i - Integer.MIN_VALUE;
            } else {
                c223471 = new C223471(continuation);
            }
        }
        Object adResourceCode = c223471.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c223471.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(adResourceCode);
            if (!SplashAdUtil.INSTANCE.operateAdSwitch()) {
                return null;
            }
            this.resourceId = ConfigUtils.readStringConfig("campus_advertisement_resourceId", this.resourceId);
            jUptimeMillis = SystemClock.uptimeMillis();
            AdRepository adRepository = AdRepository.INSTANCE;
            String str = this.resourceId;
            String campusId = SchoolUtils.INSTANCE.getCampusId();
            if (campusId == null) {
                campusId = BiddingConst.ADN_ID.OTHER;
            }
            c223471.J$0 = jUptimeMillis;
            c223471.label = 1;
            adResourceCode = adRepository.getAdResourceCode(str, MUSConfig.ANDROID, campusId, c223471);
            if (adResourceCode == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = c223471.J$1;
                j = c223471.J$0;
                baseResponse = (BaseResponse) c223471.L$0;
                try {
                    ResultKt.throwOnFailure(adResourceCode);
                    SplashTracker.INSTANCE.operateAdDownloadTime(String.valueOf(SystemClock.uptimeMillis() - j2));
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
                SplashTracker.INSTANCE.operateAdTotalTimeout(String.valueOf(SystemClock.uptimeMillis() - j));
                return JSON.toJSONString(baseResponse.getData());
            }
            jUptimeMillis = c223471.J$0;
            ResultKt.throwOnFailure(adResourceCode);
        }
        BaseResponse baseResponse2 = (BaseResponse) adResourceCode;
        SplashTracker.INSTANCE.operateAdApiTime(String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
        if (baseResponse2 == null || !baseResponse2.getIsSuccessful() || baseResponse2.getData() == null) {
            return null;
        }
        try {
            AdResourceCode adResourceCode2 = (AdResourceCode) baseResponse2.getData();
            if (adResourceCode2 != null) {
                SplashAdUtil.INSTANCE.compareAdCache(adResourceCode2);
                CampusAd.INSTANCE.updateAdData(adResourceCode2);
            }
            jUptimeMillis2 = SystemClock.uptimeMillis();
            adDownloadUrl = AdMapper.INSTANCE.getAdDownloadUrl((AdResourceCode) baseResponse2.getData());
            adResourceManager = AdResourceManager.INSTANCE;
            c223471.L$0 = baseResponse2;
            c223471.J$0 = jUptimeMillis;
            c223471.J$1 = jUptimeMillis2;
            c223471.label = 2;
        } catch (Exception e3) {
            j = jUptimeMillis;
            baseResponse = baseResponse2;
            e = e3;
            e.printStackTrace();
        }
        if (adResourceManager.downloadImage(adDownloadUrl, c223471) == coroutine_suspended) {
            return coroutine_suspended;
        }
        baseResponse = baseResponse2;
        j = jUptimeMillis;
        j2 = jUptimeMillis2;
        SplashTracker.INSTANCE.operateAdDownloadTime(String.valueOf(SystemClock.uptimeMillis() - j2));
        SplashTracker.INSTANCE.operateAdTotalTimeout(String.valueOf(SystemClock.uptimeMillis() - j));
        return JSON.toJSONString(baseResponse.getData());
    }
}
