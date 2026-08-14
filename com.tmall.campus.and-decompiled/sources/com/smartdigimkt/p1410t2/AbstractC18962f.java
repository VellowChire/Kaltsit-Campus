package com.smartdigimkt.p1410t2;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.common.p114a.C4522b;
import com.anythink.core.common.p119f.C4582g;
import com.mobile.auth.gatewayauth.Constant;
import com.smartdigimkt.p1324f2.C17860b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1403s2.AbstractC18839a;
import com.smartdigimkt.p1403s2.C18842d;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1448z4.AbstractC19311f;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.h5template.WTWebViewBaseScreenATView;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.t2.f */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18962f implements InterfaceC18958b {

    /* JADX INFO: renamed from: a */
    public InterfaceC18957a f70045a;

    /* JADX INFO: renamed from: b */
    public C19221d f70046b;

    /* JADX INFO: renamed from: c */
    public AbstractC18074c f70047c;

    /* JADX INFO: renamed from: d */
    public C18016a f70048d;

    /* JADX INFO: renamed from: a */
    public static void m77880a(Object obj, String str, Throwable th) {
        if (obj != null) {
            AbstractC18839a.m77586a(obj, "call method " + str + " fail with exception:" + th.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void checkDataFetchState(Object obj, String str) {
        boolean z;
        try {
            String strOptString = new JSONObject(str).optString(C4582g.a.f12055g, "");
            if (TextUtils.isEmpty(strOptString)) {
                AbstractC18839a.m77586a(obj, "pkg_name empty");
                return;
            }
            Context contextM78225d = C19229g.m78213f().m78225d();
            char[] cArr = AbstractC19247k.f70998a;
            int i = 1;
            if (TextUtils.isEmpty(strOptString)) {
                z = false;
            } else {
                try {
                    if (contextM78225d.getPackageManager().getPackageInfo(strOptString, 256) != null) {
                        z = true;
                    }
                } catch (Throwable unused) {
                }
            }
            JSONObject jSONObject = new JSONObject();
            if (!z) {
                i = 2;
            }
            jSONObject.put("state", i);
            AbstractC18839a.m77587a(obj, jSONObject);
        } catch (Throwable th) {
            m77880a(obj, "checkDataFetchState", th);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void controlShakeView(Object obj, String str) {
        try {
            if (!AbstractC19080z.m77987a(this.f70048d)) {
                AbstractC18839a.m77586a(obj, "not support shake");
                return;
            }
            int iOptInt = new JSONObject(str).optInt("control_show", 0);
            InterfaceC18957a interfaceC18957a = this.f70045a;
            if (interfaceC18957a == null) {
                AbstractC18839a.m77586a(obj, "bridgeListener empty");
            } else {
                interfaceC18957a.mo76836a(iOptInt);
                AbstractC18839a.m77588b(obj, "");
            }
        } catch (Throwable th) {
            m77880a(obj, "notifyClose", th);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void h5ShowException(Object obj, String str) {
        if (obj instanceof C18842d) {
            try {
                WTWebView wTWebView = ((C18842d) obj).f68826a;
                if (wTWebView != null) {
                    wTWebView.h5ShowException(str);
                    AbstractC18839a.m77588b(obj, "");
                } else {
                    AbstractC18839a.m77586a(obj, "WTWebView empty");
                }
            } catch (Throwable th) {
                m77880a(obj, "h5ShowException", th);
            }
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void initSuccess(Object obj, String str) {
        String string;
        if (obj instanceof C18842d) {
            try {
                WTWebView wTWebView = ((C18842d) obj).f68826a;
                if (wTWebView != null) {
                    wTWebView.jsCallInitSuccess();
                    try {
                        Context contextM78225d = C19229g.m78213f().m78225d();
                        AbstractC18075d abstractC18075d = this.f70047c.f66791w;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("js_bridge_version", 3);
                        jSONObject.put("os_platform", 1);
                        int iM78278i = AbstractC19244h.m78278i(contextM78225d) + AbstractC19247k.m78339e(contextM78225d);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("screen_width", AbstractC19244h.m78280j(contextM78225d));
                        jSONObject2.put("screen_height", iM78278i);
                        int i = this.f70048d.f66589b;
                        if (i == 1 || i == 3 || i == 4) {
                            jSONObject2.put("top_padding", AbstractC19247k.m78339e(contextM78225d));
                        } else {
                            jSONObject2.put("top_padding", 0);
                        }
                        jSONObject.put("device_info", jSONObject2);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, AbstractC19244h.m78280j(contextM78225d));
                        jSONObject3.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, iM78278i);
                        HashMap map = this.f70048d.f66606s;
                        if (map != null) {
                            int iIntValue = ((Integer) AbstractC19247k.m78325a((Map) map, ATAdConst.KEY.AD_WIDTH, (Object) 0)).intValue();
                            if (iIntValue > 0) {
                                jSONObject3.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, iIntValue);
                            }
                            int iIntValue2 = ((Integer) AbstractC19247k.m78325a((Map) this.f70048d.f66606s, ATAdConst.KEY.AD_HEIGHT, (Object) 0)).intValue();
                            if (iIntValue2 > 0) {
                                jSONObject3.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, iIntValue2);
                            }
                            int iIntValue3 = ((Integer) AbstractC19247k.m78325a((Map) this.f70048d.f66606s, Constant.PROTOCOL_WEB_VIEW_ORIENTATION, (Object) 0)).intValue();
                            if (iIntValue3 > 0) {
                                jSONObject3.put(ATAdConst.KEY.AD_ORIENTATION, iIntValue3);
                            }
                        }
                        jSONObject.put("adview_info", jSONObject3);
                        JSONObject jSONObject4 = new JSONObject();
                        if (!TextUtils.isEmpty(this.f70048d.f66600m)) {
                            try {
                                jSONObject4 = new JSONObject(this.f70048d.f66600m);
                            } catch (Throwable unused) {
                            }
                        }
                        jSONObject.put("content_data", jSONObject4);
                        jSONObject.put("format", this.f70048d.f66589b);
                        jSONObject.put("is_preload", wTWebView.isPreload() ? "1" : "2");
                        jSONObject.put("lang", Locale.getDefault().getLanguage());
                        JSONObject jSONObject5 = new JSONObject();
                        if (abstractC18075d != null) {
                            try {
                                jSONObject5 = new JSONObject(abstractC18075d.f66939w1);
                            } catch (Throwable unused2) {
                            }
                        }
                        jSONObject.put("settings", jSONObject5);
                        string = jSONObject.toString();
                    } catch (Throwable unused3) {
                        string = "";
                    }
                    if (TextUtils.isEmpty(string)) {
                        AbstractC18839a.m77586a(obj, "");
                    } else {
                        AbstractC18839a.m77588b(obj, string);
                        wTWebView.offerDataInject();
                    }
                } else {
                    AbstractC18839a.m77586a(obj, "WTWebView empty");
                }
            } catch (Throwable th) {
                m77880a(obj, "initSuccess", th);
            }
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void notifyClick(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("cl_s_type", 0);
            int iOptInt2 = jSONObject.optInt("cl_area", 0);
            InterfaceC18957a interfaceC18957a = this.f70045a;
            if (interfaceC18957a != null) {
                interfaceC18957a.mo76837a(iOptInt, iOptInt2);
                AbstractC18839a.m77588b(obj, "");
            } else {
                AbstractC18839a.m77586a(obj, "bridgeListener empty");
            }
        } catch (Throwable th) {
            m77880a(obj, "notifyClick", th);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void notifyClose(Object obj, String str) {
        try {
            int iOptInt = new JSONObject(str).optInt(C4522b.b.f10979a, 0);
            InterfaceC18957a interfaceC18957a = this.f70045a;
            if (interfaceC18957a != null) {
                interfaceC18957a.mo76840b(iOptInt);
                AbstractC18839a.m77588b(obj, "");
            } else {
                AbstractC18839a.m77586a(obj, "bridgeListener empty");
            }
        } catch (Throwable th) {
            m77880a(obj, "notifyClose", th);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void notifyReward(Object obj, String str) {
        try {
            InterfaceC18957a interfaceC18957a = this.f70045a;
            if (interfaceC18957a != null && (interfaceC18957a instanceof C17860b)) {
                WTWebViewBaseScreenATView wTWebViewBaseScreenATView = ((C17860b) interfaceC18957a).f66058a;
                int i = WTWebViewBaseScreenATView.f69795B0;
                wTWebViewBaseScreenATView.mo77767t();
                AbstractC18839a.m77588b(obj, "");
            } else if (interfaceC18957a == null) {
                AbstractC18839a.m77586a(obj, "bridgeListener empty");
            } else {
                AbstractC18839a.m77586a(obj, "bridgeListener type error");
            }
        } catch (Throwable th) {
            m77880a(obj, "notifyReward", th);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void openInWebView(Object obj, String str) {
        Context context;
        int iOptInt;
        String strOptString;
        JSONObject jSONObject;
        if (obj instanceof C18842d) {
            try {
                WTWebView wTWebView = ((C18842d) obj).f68826a;
                if (wTWebView != null) {
                    context = wTWebView.getContext();
                    if (context == null) {
                        context = C19229g.m78213f().m78225d();
                    }
                } else {
                    context = null;
                }
                try {
                    jSONObject = new JSONObject(str);
                    iOptInt = jSONObject.optInt("type", 1);
                } catch (Throwable unused) {
                    iOptInt = 1;
                }
                try {
                    strOptString = jSONObject.optString("url", "");
                } catch (Throwable unused2) {
                    strOptString = "";
                }
                if (TextUtils.isEmpty(strOptString)) {
                    AbstractC18839a.m77586a(obj, "params error");
                    return;
                }
                if (iOptInt == 1) {
                    AbstractC19311f.m78415a(context, strOptString);
                } else {
                    AbstractC19311f.m78416a(strOptString);
                }
                AbstractC18839a.m77588b(obj, "");
            } catch (Throwable th) {
                m77880a(obj, "openInWebView", th);
            }
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void playerViewGetProgress(Object obj, String str) {
        C19202e.m78157a().m78163a(new RunnableC18960d(this, obj), 0L, 2);
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void playerViewInit(Object obj, String str) {
        C19221d c19221d = this.f70046b;
        if (c19221d == null || c19221d.f70819h == null) {
            AbstractC18839a.m77586a(obj, "videoComponent empty");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("position_x", 0);
            int iOptInt2 = jSONObject.optInt("position_y", 0);
            int iOptInt3 = jSONObject.optInt("view_width", 0);
            int iOptInt4 = jSONObject.optInt("view_height", 0);
            int iOptInt5 = jSONObject.optInt("mute", 1);
            int iOptInt6 = jSONObject.optInt("right_top_corner", 0);
            int iOptInt7 = jSONObject.optInt("right_bottom_corner", 0);
            C19202e.m78157a().m78162a(new RunnableC18959c(this, obj, iOptInt, iOptInt2, iOptInt3, iOptInt4, iOptInt5, jSONObject.optInt("left_top_corner", 0), iOptInt6, iOptInt7, jSONObject.optInt("left_bottom_corner", 0)));
        } catch (Throwable th) {
            m77880a(obj, "playerViewInit", th);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void playerViewMute(Object obj, String str) {
        C19221d c19221d = this.f70046b;
        if (c19221d == null || c19221d.f70819h == null) {
            AbstractC18839a.m77586a(obj, "videoComponent empty");
            return;
        }
        try {
            boolean z = true;
            int iOptInt = new JSONObject(str).optInt("mute", 1);
            C19221d c19221d2 = this.f70046b;
            if (iOptInt != 1) {
                z = false;
            }
            c19221d2.m78204b(z);
            AbstractC18839a.m77588b(obj, "");
        } catch (Throwable th) {
            m77880a(obj, "playerViewMute", th);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void playerViewPauseOrResumePlay(Object obj, String str) {
        C19221d c19221d = this.f70046b;
        if (c19221d == null || c19221d.f70819h == null) {
            AbstractC18839a.m77586a(obj, "videoComponent empty");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("is_resume", 1);
            boolean z = jSONObject.optInt("can_resume", 1) == 1;
            if (iOptInt == 1) {
                C19221d c19221d2 = this.f70046b;
                if (z) {
                    c19221d2.f70829r = z;
                }
                c19221d2.m78205c();
            } else {
                C19221d c19221d3 = this.f70046b;
                c19221d3.f70829r = z;
                c19221d3.m78202b();
            }
            AbstractC18839a.m77588b(obj, "");
        } catch (Throwable th) {
            m77880a(obj, "playerViewPauseOrResumePlay", th);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void playerViewRelayout(Object obj, String str) {
        C19221d c19221d = this.f70046b;
        if (c19221d == null || c19221d.f70819h == null) {
            AbstractC18839a.m77586a(obj, "videoComponent empty");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("position_x", 0);
            int iOptInt2 = jSONObject.optInt("position_y", 0);
            int iOptInt3 = jSONObject.optInt("view_width", 0);
            int iOptInt4 = jSONObject.optInt("view_height", 0);
            int iOptInt5 = jSONObject.optInt("right_top_corner", 0);
            int iOptInt6 = jSONObject.optInt("right_bottom_corner", 0);
            C19202e.m78157a().m78162a(new RunnableC18961e(this, obj, iOptInt, iOptInt2, iOptInt3, iOptInt4, jSONObject.optInt("left_top_corner", 0), iOptInt5, iOptInt6, jSONObject.optInt("left_bottom_corner", 0)));
        } catch (Throwable th) {
            m77880a(obj, "playerViewRelayout", th);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void playerViewRemove(Object obj, String str) {
        BasePlayerView basePlayerView;
        C19221d c19221d = this.f70046b;
        if (c19221d == null || (basePlayerView = c19221d.f70819h) == null) {
            AbstractC18839a.m77586a(obj, "videoComponent empty");
            return;
        }
        try {
            if (basePlayerView.getParent() != null) {
                ((ViewGroup) c19221d.f70819h.getParent()).removeView(c19221d.f70819h);
                c19221d.f70819h = null;
            }
            AbstractC18839a.m77588b(obj, "");
        } catch (Throwable th) {
            m77880a(obj, "playerViewRemove", th);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void renderSuccess(Object obj, String str) {
        if (obj instanceof C18842d) {
            try {
                WTWebView wTWebView = ((C18842d) obj).f68826a;
                if (wTWebView != null) {
                    wTWebView.renderSuccess();
                    AbstractC18839a.m77588b(obj, "");
                } else {
                    AbstractC18839a.m77586a(obj, "WTWebView empty");
                }
            } catch (Throwable th) {
                m77880a(obj, "renderSuccess", th);
            }
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void sendEventDA(Object obj, String str) {
        if (obj instanceof C18842d) {
            try {
                WTWebView wTWebView = ((C18842d) obj).f68826a;
                if (wTWebView != null) {
                    wTWebView.sendEventDA(str);
                    AbstractC18839a.m77588b(obj, "");
                } else {
                    AbstractC18839a.m77586a(obj, "WTWebView empty");
                }
            } catch (Throwable th) {
                m77880a(obj, "sendEventDA", th);
            }
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18958b
    public final void showFeedbackDialog(Object obj, String str) {
        InterfaceC18957a interfaceC18957a = this.f70045a;
        if (interfaceC18957a == null) {
            AbstractC18839a.m77586a(obj, "bridgeListener empty");
        } else {
            interfaceC18957a.mo76839b();
            AbstractC18839a.m77588b(obj, "");
        }
    }
}
