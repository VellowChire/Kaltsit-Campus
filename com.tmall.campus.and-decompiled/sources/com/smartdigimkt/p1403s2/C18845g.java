package com.smartdigimkt.p1403s2;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1434x2.C19196a;
import com.smartdigimkt.p1434x2.C19197b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import com.smartdigimkt.sdk.basead.webtemplet.adformat.WTCommonJSBridgePlugin;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.smartdigimkt.s2.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18845g {

    /* JADX INFO: renamed from: a */
    public Pattern f68836a;

    /* JADX INFO: renamed from: b */
    public final Context f68837b;

    /* JADX INFO: renamed from: c */
    public final WTWebView f68838c;

    public C18845g(WTWebView wTWebView) {
        this.f68837b = wTWebView != null ? wTWebView.getContext().getApplicationContext() : C19229g.m78213f().m78225d();
        this.f68838c = wTWebView;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77597a(String str) throws C19196a {
        C18842d c18842d;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            c18842d = null;
        } else {
            Matcher matcher = this.f68836a.matcher(str);
            if (matcher.matches()) {
                c18842d = new C18842d();
                int iGroupCount = matcher.groupCount();
                if (iGroupCount >= 5) {
                    c18842d.f68831f = matcher.group(5);
                }
                if (iGroupCount >= 3) {
                    c18842d.f68829d = matcher.group(1);
                    c18842d.f68832g = matcher.group(2);
                    c18842d.f68830e = matcher.group(3);
                    c18842d.f68826a = this.f68838c;
                }
            }
        }
        if (c18842d == null) {
            return;
        }
        AbstractC19240d.m78247a(c18842d.f68831f);
        WTWebView wTWebView = c18842d.f68826a;
        Object jsObject = wTWebView != null ? wTWebView.getJsObject(c18842d.f68829d) : null;
        if (jsObject == null) {
            return;
        }
        try {
            try {
                C19197b c19197b = new C19197b(this.f68837b.getClassLoader().loadClass(jsObject.getClass().getName()), c18842d.f68830e, new Class[]{Object.class, String.class});
                if (jsObject instanceof WTCommonJSBridgePlugin) {
                    c18842d.f68828c = c19197b;
                    c18842d.f68827b = jsObject;
                    C19202e.m78157a().m78162a(new RunnableC18844f(c18842d));
                }
            } catch (Exception e) {
                throw new C19196a(e);
            }
        } catch (Throwable unused) {
        }
    }
}
