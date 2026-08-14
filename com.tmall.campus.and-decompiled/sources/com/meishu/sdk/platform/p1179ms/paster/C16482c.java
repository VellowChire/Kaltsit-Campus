package com.meishu.sdk.platform.p1179ms.paster;

import android.view.View;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16229b;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.paster.C16483d;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.paster.c */
/* JADX INFO: compiled from: MeishuPasterAdWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16482c extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC16229b f61205a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16483d.a f61206b;

    public C16482c(C16483d.a aVar, InterfaceC16229b interfaceC16229b) {
        this.f61206b = aVar;
        this.f61205a = interfaceC16229b;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        String default_coord;
        C16483d c16483d = C16483d.this;
        if (c16483d.f61209d) {
            T t = c16483d.f61198a;
            if (t != 0 && ((C16233f) t).getCbc() == 0 && C16483d.this.f61211f.getInteractionListener() != null) {
                C16483d.this.f61211f.getInteractionListener().onAdClicked();
            }
            this.f61205a.setInteractionListener(C16483d.this.f61211f.getInteractionListener());
            this.f61205a.mo72070a().setClkActType(1);
            try {
                String[] clickUrl = this.f61205a.mo72070a().getClickUrl();
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = C16483d.this.f61212g;
                int i2 = -999;
                if (i == 0) {
                    i = -999;
                }
                String strValueOf = String.valueOf(i);
                int i3 = C16483d.this.f61213h;
                if (i3 == 0) {
                    i3 = -999;
                }
                String strValueOf2 = String.valueOf(i3);
                int i4 = C16483d.this.f61214i;
                if (i4 == 0) {
                    i4 = -999;
                }
                String strValueOf3 = String.valueOf(i4);
                int i5 = C16483d.this.f61215j;
                if (i5 != 0) {
                    i2 = i5;
                }
                String strValueOf4 = String.valueOf(i2);
                String strValueOf5 = String.valueOf(jCurrentTimeMillis / 1000);
                String strValueOf6 = String.valueOf(C16483d.this.f61216k);
                String strValueOf7 = String.valueOf(C16483d.this.f61216k);
                String strValueOf8 = String.valueOf(jCurrentTimeMillis);
                try {
                    C16233f c16233fMo72070a = this.f61205a.mo72070a();
                    if ((c16233fMo72070a instanceof BaseAdSlot) && (default_coord = c16233fMo72070a.getDefault_coord()) != null) {
                        if ("-999".equals(strValueOf)) {
                            strValueOf = default_coord;
                        }
                        if ("-999".equals(strValueOf2)) {
                            strValueOf2 = default_coord;
                        }
                        if ("-999".equals(strValueOf3)) {
                            strValueOf3 = default_coord;
                        }
                        if ("-999".equals(strValueOf4)) {
                            strValueOf4 = default_coord;
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                for (int i6 = 0; i6 < clickUrl.length; i6++) {
                    clickUrl[i6] = C16078f.m71856a(clickUrl[i6], strValueOf, strValueOf2, strValueOf3, strValueOf4, strValueOf5, strValueOf6, strValueOf7, strValueOf8);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            C16078f.m71862a((InterfaceC16465c) this.f61205a, true);
        }
    }
}
