package com.kwad.components.p890ad.nativead.monitor;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15673a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public final class NativeAdMonitor {
    /* JADX INFO: renamed from: c */
    private static void m60868c(AbstractC14472a abstractC14472a) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_native_container_monitor", "state").m66889b(BusinessType.AD_NATIVE).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Exception e) {
            C14994c.m68249e("reportNativeContainerLog", e.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m60866a(ViewGroup viewGroup, int i) {
        int height;
        int width;
        String name = "";
        if (viewGroup != null) {
            try {
                name = viewGroup.getClass().getName();
                height = viewGroup.getHeight();
                width = viewGroup.getWidth();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
                return;
            }
        } else {
            height = 0;
            width = 0;
        }
        if (viewGroup instanceof FrameLayout) {
            m60867a("frameLayout", name, i, height, width);
            return;
        }
        if (viewGroup instanceof LinearLayout) {
            m60867a("linearLayout", name, i, height, width);
        } else if (viewGroup instanceof RelativeLayout) {
            m60867a("relativeLayout", name, i, height, width);
        } else {
            m60867a("unknown", name, i, height, width);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m60867a(String str, String str2, int i, int i2, int i3) {
        m60868c(NativeReportMsg.obtain().setContainerType(str).setContainerName(str2).setState(i).setHeight(i2).setWidth(i3));
    }

    /* JADX INFO: renamed from: fE */
    public static void m60869fE() {
        m60868c(NativeReportMsg.obtain().setState(6));
    }

    /* JADX INFO: renamed from: fF */
    public static void m60870fF() {
        m60868c(NativeReportMsg.obtain().setState(7));
    }

    @KsJson
    public static class NativeReportMsg extends AbstractC14472a implements Serializable {
        public static final long serialVersionUID = 478072683065430299L;
        public String containerName;
        public String containerType;
        public int height;
        public int state;
        public int width;

        public static NativeReportMsg obtain() {
            return new NativeReportMsg();
        }

        public NativeReportMsg setContainerType(String str) {
            this.containerType = str;
            return this;
        }

        public NativeReportMsg setContainerName(String str) {
            this.containerName = str;
            return this;
        }

        public NativeReportMsg setState(int i) {
            this.state = i;
            return this;
        }

        public NativeReportMsg setHeight(int i) {
            this.height = i;
            return this;
        }

        public NativeReportMsg setWidth(int i) {
            this.width = i;
            return this;
        }
    }
}
