package com.meishu.sdk.meishu_ad;

import android.view.View;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.utils.C16079f0;
import com.meishu.sdk.core.utils.C16091j0;
import com.meishu.sdk.core.utils.C16098l1;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.MeishuSplashRootView;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.j0 */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16211j0 implements InterfaceC16134y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16262a f60566a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16265d f60567b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16264c f60568c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MeishuSplashRootView f60569d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ View f60570e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C16276v f60571f;

    public C16211j0(C16276v c16276v, InterfaceC16262a interfaceC16262a, C16265d c16265d, C16264c c16264c, MeishuSplashRootView meishuSplashRootView, View view) {
        this.f60571f = c16276v;
        this.f60566a = interfaceC16262a;
        this.f60567b = c16265d;
        this.f60568c = c16264c;
        this.f60569d = meishuSplashRootView;
        this.f60570e = view;
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onFailure(@NotNull IOException iOException) {
        C16276v c16276v = this.f60571f;
        InterfaceC16262a interfaceC16262a = this.f60566a;
        Integer num = ErrorCodeUtil.RES_LOAD_ERROR;
        c16276v.m72164a(interfaceC16262a, "图片资源加载错误", num);
        String[] strArr = this.f60571f.f60870d;
        int iIntValue = num.intValue();
        StringBuilder sbM71655a = C15897a.m71655a("图片资源加载错误 cid：");
        sbM71655a.append(this.f60567b.getCid());
        C16110p1.m71949a(strArr, iIntValue, sbM71655a.toString());
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
        try {
            if (!httpResponse.isSuccessful()) {
                C16276v c16276v = this.f60571f;
                InterfaceC16262a interfaceC16262a = this.f60566a;
                Integer num = ErrorCodeUtil.RES_LOAD_ERROR;
                c16276v.m72164a(interfaceC16262a, "图片资源加载错误", num);
                C16110p1.m71949a(this.f60571f.f60870d, num.intValue(), "图片资源加载错误 cid：" + this.f60567b.getCid());
                return;
            }
            byte[] responseBody = httpResponse.getResponseBody();
            if (responseBody == null || responseBody.length <= 0) {
                C16276v c16276v2 = this.f60571f;
                InterfaceC16262a interfaceC16262a2 = this.f60566a;
                Integer num2 = ErrorCodeUtil.RES_LOAD_ERROR;
                c16276v2.m72164a(interfaceC16262a2, "图片资源加载错误", num2);
                C16110p1.m71949a(this.f60571f.f60870d, num2.intValue(), "图片资源加载错误 cid：" + this.f60567b.getCid());
                return;
            }
            if (responseBody.length >= C16091j0.m71921a()) {
                C16276v c16276v3 = this.f60571f;
                InterfaceC16262a interfaceC16262a3 = this.f60566a;
                Integer num3 = ErrorCodeUtil.RES_LOAD_ERROR;
                c16276v3.m72164a(interfaceC16262a3, "图片资源加载错误", num3);
                C16110p1.m71955c(this.f60571f.f60870d, num3.intValue(), "图片资源加载错误 cid:" + this.f60567b.getCid());
                return;
            }
            if (C16079f0.m71884a(responseBody)) {
                C16110p1.m71949a(this.f60571f.f60870d, 200, "splash gif load success");
                C16098l1.m71928a(this.f60567b, 1, false);
                this.f60571f.m72161a(this.f60568c, this.f60569d, this.f60566a, this.f60570e, true);
                C16276v.m72151a(this.f60571f, responseBody, this.f60569d, true, (BaseAdSlot) this.f60567b, this.f60568c, this.f60566a, (NormalMediaView) null);
            } else {
                C16110p1.m71949a(this.f60571f.f60870d, 200, "splash image load success");
                C16098l1.m71928a(this.f60567b, 1, false);
                this.f60571f.m72161a(this.f60568c, this.f60569d, this.f60566a, this.f60570e, true);
                C16276v.m72151a(this.f60571f, responseBody, this.f60569d, false, (BaseAdSlot) this.f60567b, this.f60568c, this.f60566a, (NormalMediaView) null);
            }
            C16276v.m72144a(this.f60567b);
            C16276v c16276v4 = this.f60571f;
            C16264c c16264c = this.f60568c;
            InterfaceC16262a interfaceC16262a4 = this.f60566a;
            c16276v4.f60874h = true;
            if (c16276v4.f60872f != 1 || c16276v4.f60873g) {
                c16276v4.m72173a(c16264c, interfaceC16262a4);
            }
        } catch (Throwable th) {
            C16276v c16276v5 = this.f60571f;
            InterfaceC16262a interfaceC16262a5 = this.f60566a;
            Integer num4 = ErrorCodeUtil.RES_LOAD_ERROR;
            c16276v5.m72164a(interfaceC16262a5, "图片资源加载错误", num4);
            String[] strArr = this.f60571f.f60870d;
            int iIntValue = num4.intValue();
            StringBuilder sbM71655a = C15897a.m71655a("图片资源加载错误 cid：");
            sbM71655a.append(this.f60567b.getCid());
            C16110p1.m71949a(strArr, iIntValue, sbM71655a.toString());
            th.printStackTrace();
        }
    }
}
