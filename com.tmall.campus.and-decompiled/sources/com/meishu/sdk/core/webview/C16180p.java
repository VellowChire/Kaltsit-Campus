package com.meishu.sdk.core.webview;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.DisplayMetrics;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.webview.jsbridge.bean.ClickTempParam;
import com.meishu.sdk.core.webview.listener.C16174e;
import com.meishu.sdk.core.webview.listener.InterfaceC16173d;
import com.meishu.sdk.meishu_ad.nativ.C16231d;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.p */
/* JADX INFO: compiled from: WebViewUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16180p extends C16174e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC16465c f60436b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f60437c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16181q f60438d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16180p(C16181q c16181q, InterfaceC16173d interfaceC16173d, InterfaceC16465c interfaceC16465c, Context context) {
        super(interfaceC16173d);
        this.f60438d = c16181q;
        this.f60436b = interfaceC16465c;
        this.f60437c = context;
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public void onClosePage() {
        Handler handler = C16181q.f60440i;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        InterfaceC16163j interfaceC16163j = this.f60438d.f60448g;
        if (interfaceC16163j != null) {
            interfaceC16163j.onCloseWebView();
        }
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public void onWebClicked(ClickTempParam clickTempParam) {
        int webTempId;
        AdSlot adSlotMo72070a;
        boolean open_browser = clickTempParam.getOpen_browser();
        InterfaceC16465c interfaceC16465c = this.f60436b;
        if ((interfaceC16465c instanceof C16231d) && ((C16231d) interfaceC16465c).f60669a == AdType.REWARD.value() && (adSlotMo72070a = this.f60436b.mo72070a()) != null) {
            C16233f c16233f = (C16233f) adSlotMo72070a;
            if (!C16179o.m72063a(c16233f.getWebTempUrl()) || c16233f.getWebTempId() <= 0) {
                open_browser = true;
            }
        }
        C16181q c16181q = this.f60438d;
        Context context = this.f60437c;
        InterfaceC16465c interfaceC16465c2 = this.f60436b;
        c16181q.getClass();
        if (interfaceC16465c2.mo72070a() instanceof BaseAdSlot) {
            webTempId = ((BaseAdSlot) interfaceC16465c2.mo72070a()).getWebTempId();
            if (webTempId <= 0) {
                webTempId = ((BaseAdSlot) interfaceC16465c2.mo72070a()).getRewardTmpId();
            }
            int reward_tmp_time = ((BaseAdSlot) interfaceC16465c2.mo72070a()).getReward_tmp_time();
            if (reward_tmp_time > 0) {
                C16181q.f60441j = reward_tmp_time * 1000;
            }
        } else {
            webTempId = 0;
        }
        if (!c16181q.f60445d) {
            if (C16181q.f60440i == null) {
                C16181q.f60440i = new Handler();
            }
            C16181q.f60440i.post(c16181q.f60447f);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intent intent = new Intent();
        intent.setAction("broadcast_onclick");
        intent.putExtra("clk_act_type", 2);
        intent.putExtra("image_width", displayMetrics.widthPixels);
        intent.putExtra("image_height", displayMetrics.heightPixels);
        intent.putExtra("click_reward_tmp_id", webTempId);
        intent.putExtra("open_loading_page_browser", open_browser);
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }

    @Override // com.meishu.sdk.core.webview.listener.InterfaceC16173d
    public void onWebReady(boolean z) {
        InterfaceC16163j interfaceC16163j = this.f60438d.f60448g;
        if (interfaceC16163j != null) {
            interfaceC16163j.onWebReady(z);
        }
    }
}
