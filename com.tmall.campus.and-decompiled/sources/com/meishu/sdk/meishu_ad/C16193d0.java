package com.meishu.sdk.meishu_ad;

import android.view.View;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import com.meishu.sdk.meishu_ad.splash.C16264c;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.d0 */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16193d0 implements InterfaceC16134y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16264c f60503a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16265d f60504b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC16262a f60505c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f60506d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f60507e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ View f60508f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C16276v f60509g;

    public C16193d0(C16276v c16276v, C16264c c16264c, C16265d c16265d, InterfaceC16262a interfaceC16262a, int i, int i2, View view) {
        this.f60509g = c16276v;
        this.f60503a = c16264c;
        this.f60504b = c16265d;
        this.f60505c = interfaceC16262a;
        this.f60506d = i;
        this.f60507e = i2;
        this.f60508f = view;
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onFailure(@NotNull IOException iOException) {
        this.f60509g.f60888v = 2;
        String[] eventUrl = this.f60503a.f60813b.getEventUrl();
        StringBuilder sbM71655a = C15897a.m71655a("video cover load error cid:");
        sbM71655a.append(this.f60504b.getCid());
        C16110p1.m71955c(eventUrl, ErrorCodeUtil.RENDER_AD_RESULT, sbM71655a.toString());
        if (this.f60509g.f60887u == 2 && this.f60509g.f60889w == 2) {
            this.f60509g.m72164a(this.f60505c, "video load error,def isnull", ErrorCodeUtil.RES_LOAD_ERROR);
        } else if (this.f60509g.f60887u == 2) {
            C16276v.m72149a(this.f60509g, this.f60503a, this.f60504b, this.f60506d, this.f60507e, this.f60505c, this.f60508f);
        }
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
        try {
            if (httpResponse.isSuccessful()) {
                C16110p1.m71955c(this.f60503a.f60813b.getEventUrl(), 200, "video cover 加载成功");
                this.f60509g.f60886t = httpResponse.getResponseBody();
                this.f60509g.f60888v = 1;
                if (this.f60509g.f60887u == 2) {
                    C16276v.m72149a(this.f60509g, this.f60503a, this.f60504b, this.f60506d, this.f60507e, this.f60505c, this.f60508f);
                }
            } else {
                this.f60509g.f60888v = 2;
                C16110p1.m71955c(this.f60503a.f60813b.getEventUrl(), ErrorCodeUtil.RENDER_AD_RESULT, "video cover load error cid:" + this.f60504b.getCid());
                if (this.f60509g.f60887u == 2 && this.f60509g.f60889w == 2) {
                    this.f60509g.m72164a(this.f60505c, "video load error,def isnull", ErrorCodeUtil.RES_LOAD_ERROR);
                } else if (this.f60509g.f60887u == 2) {
                    C16276v.m72149a(this.f60509g, this.f60503a, this.f60504b, this.f60506d, this.f60507e, this.f60505c, this.f60508f);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
