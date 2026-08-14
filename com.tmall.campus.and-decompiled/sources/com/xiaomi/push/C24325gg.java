package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.gg */
/* JADX INFO: loaded from: classes8.dex */
public class C24325gg {

    /* JADX INFO: renamed from: a */
    public int f76788a;

    /* JADX INFO: renamed from: a */
    public String f76789a;

    /* JADX INFO: renamed from: a */
    public List<C24317fz> f76790a;

    /* JADX INFO: renamed from: b */
    public String f76791b;

    /* JADX INFO: renamed from: c */
    public String f76792c;

    /* JADX INFO: renamed from: d */
    public String f76793d;

    /* JADX INFO: renamed from: com.xiaomi.push.gg$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final a f76794a = new a("internal-server-error");

        /* JADX INFO: renamed from: b */
        public static final a f76795b = new a("forbidden");

        /* JADX INFO: renamed from: c */
        public static final a f76796c = new a("bad-request");

        /* JADX INFO: renamed from: d */
        public static final a f76797d = new a("conflict");

        /* JADX INFO: renamed from: e */
        public static final a f76798e = new a("feature-not-implemented");

        /* JADX INFO: renamed from: f */
        public static final a f76799f = new a(DAttrConstant.VISIBILITY_GONE);

        /* JADX INFO: renamed from: g */
        public static final a f76800g = new a("item-not-found");

        /* JADX INFO: renamed from: h */
        public static final a f76801h = new a("jid-malformed");

        /* JADX INFO: renamed from: i */
        public static final a f76802i = new a("not-acceptable");

        /* JADX INFO: renamed from: j */
        public static final a f76803j = new a("not-allowed");

        /* JADX INFO: renamed from: k */
        public static final a f76804k = new a("not-authorized");

        /* JADX INFO: renamed from: l */
        public static final a f76805l = new a("payment-required");

        /* JADX INFO: renamed from: m */
        public static final a f76806m = new a("recipient-unavailable");

        /* JADX INFO: renamed from: n */
        public static final a f76807n = new a("redirect");

        /* JADX INFO: renamed from: o */
        public static final a f76808o = new a("registration-required");

        /* JADX INFO: renamed from: p */
        public static final a f76809p = new a("remote-server-error");

        /* JADX INFO: renamed from: q */
        public static final a f76810q = new a("remote-server-not-found");

        /* JADX INFO: renamed from: r */
        public static final a f76811r = new a("remote-server-timeout");

        /* JADX INFO: renamed from: s */
        public static final a f76812s = new a("resource-constraint");

        /* JADX INFO: renamed from: t */
        public static final a f76813t = new a("service-unavailable");

        /* JADX INFO: renamed from: u */
        public static final a f76814u = new a("subscription-required");

        /* JADX INFO: renamed from: v */
        public static final a f76815v = new a("undefined-condition");

        /* JADX INFO: renamed from: w */
        public static final a f76816w = new a("unexpected-request");

        /* JADX INFO: renamed from: x */
        public static final a f76817x = new a("request-timeout");

        /* JADX INFO: renamed from: a */
        public String f76818a;

        public a(String str) {
            this.f76818a = str;
        }

        public String toString() {
            return this.f76818a;
        }
    }

    public C24325gg(int i, String str, String str2, String str3, String str4, List<C24317fz> list) {
        this.f76788a = i;
        this.f76789a = str;
        this.f76792c = str2;
        this.f76791b = str3;
        this.f76793d = str4;
        this.f76790a = list;
    }

    public C24325gg(Bundle bundle) {
        this.f76790a = null;
        this.f76788a = bundle.getInt("ext_err_code");
        if (bundle.containsKey("ext_err_type")) {
            this.f76789a = bundle.getString("ext_err_type");
        }
        this.f76791b = bundle.getString("ext_err_cond");
        this.f76792c = bundle.getString("ext_err_reason");
        this.f76793d = bundle.getString("ext_err_msg");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f76790a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                C24317fz c24317fzM84948a = C24317fz.m84948a((Bundle) parcelable);
                if (c24317fzM84948a != null) {
                    this.f76790a.add(c24317fzM84948a);
                }
            }
        }
    }

    public C24325gg(a aVar) {
        this.f76790a = null;
        m85032a(aVar);
        this.f76793d = null;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m85029a() {
        Bundle bundle = new Bundle();
        String str = this.f76789a;
        if (str != null) {
            bundle.putString("ext_err_type", str);
        }
        bundle.putInt("ext_err_code", this.f76788a);
        String str2 = this.f76792c;
        if (str2 != null) {
            bundle.putString("ext_err_reason", str2);
        }
        String str3 = this.f76791b;
        if (str3 != null) {
            bundle.putString("ext_err_cond", str3);
        }
        String str4 = this.f76793d;
        if (str4 != null) {
            bundle.putString("ext_err_msg", str4);
        }
        List<C24317fz> list = this.f76790a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            Iterator<C24317fz> it = this.f76790a.iterator();
            int i = 0;
            while (it.hasNext()) {
                Bundle bundleM84951a = it.next().m84951a();
                if (bundleM84951a != null) {
                    bundleArr[i] = bundleM84951a;
                    i++;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public String m85030a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<error code=\"");
        sb.append(this.f76788a);
        sb.append("\"");
        if (this.f76789a != null) {
            sb.append(" type=\"");
            sb.append(this.f76789a);
            sb.append("\"");
        }
        if (this.f76792c != null) {
            sb.append(" reason=\"");
            sb.append(this.f76792c);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f76791b != null) {
            sb.append("<");
            sb.append(this.f76791b);
            sb.append(" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\"/>");
        }
        if (this.f76793d != null) {
            sb.append("<text xml:lang=\"en\" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\">");
            sb.append(this.f76793d);
            sb.append("</text>");
        }
        Iterator<C24317fz> it = m85031a().iterator();
        while (it.hasNext()) {
            sb.append(it.next().mo84958d());
        }
        sb.append("</error>");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public synchronized List<C24317fz> m85031a() {
        List<C24317fz> list = this.f76790a;
        if (list == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(list);
    }

    /* JADX INFO: renamed from: a */
    public final void m85032a(a aVar) {
        this.f76791b = aVar.f76818a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f76791b;
        if (str != null) {
            sb.append(str);
        }
        sb.append("(");
        sb.append(this.f76788a);
        sb.append(")");
        if (this.f76793d != null) {
            sb.append(TextNode.PADDING_TEXT);
            sb.append(this.f76793d);
        }
        return sb.toString();
    }
}
