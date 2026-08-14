package com.smartdigimkt.sdk.basead.webtemplet.adformat;

import android.text.TextUtils;
import com.smartdigimkt.p1403s2.AbstractC18846h;
import com.smartdigimkt.p1410t2.InterfaceC18958b;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;

/* JADX INFO: loaded from: classes6.dex */
public class WTCommonJSBridgePlugin implements InterfaceC18958b {

    /* JADX INFO: renamed from: a */
    public InterfaceC18958b f69923a;

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void checkDataFetchState(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        System.currentTimeMillis();
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.checkDataFetchState(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void controlShakeView(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        System.currentTimeMillis();
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.controlShakeView(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void h5ShowException(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.h5ShowException(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void initSuccess(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.initSuccess(obj, str);
        }
    }

    public void initialize(WTWebView wTWebView) {
        try {
            if (wTWebView.getJsCommunicationObject() == null || !(wTWebView.getJsCommunicationObject() instanceof InterfaceC18958b)) {
                return;
            }
            this.f69923a = (InterfaceC18958b) wTWebView.getJsCommunicationObject();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void notifyClick(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.notifyClick(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void notifyClose(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.notifyClose(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void notifyReward(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        System.currentTimeMillis();
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.notifyReward(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void openInWebView(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.openInWebView(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void playerViewGetProgress(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.playerViewGetProgress(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void playerViewInit(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.playerViewInit(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void playerViewMute(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.playerViewMute(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void playerViewPauseOrResumePlay(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.playerViewPauseOrResumePlay(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void playerViewRelayout(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.playerViewRelayout(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void playerViewRemove(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.playerViewRemove(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void renderSuccess(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.renderSuccess(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void sendEventDA(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.sendEventDA(obj, str);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public void showFeedbackDialog(Object obj, String str) {
        String[] strArr = AbstractC18846h.f68839a;
        if (!TextUtils.isEmpty(str)) {
            AbstractC19240d.m78247a(str);
        }
        InterfaceC18958b interfaceC18958b = this.f69923a;
        if (interfaceC18958b != null) {
            if (!TextUtils.isEmpty(str)) {
                str = AbstractC19240d.m78247a(str);
            }
            interfaceC18958b.showFeedbackDialog(obj, str);
        }
    }
}
