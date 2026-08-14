package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.td */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 84})
public class C7114td {

    /* JADX INFO: renamed from: a */
    public C7097mq f29567a;

    /* JADX INFO: renamed from: dt */
    public int f29568dt;

    /* JADX INFO: renamed from: i */
    public String f29569i;

    /* JADX INFO: renamed from: t */
    public vf f29570t;

    /* JADX INFO: renamed from: vf */
    public boolean f29571vf;

    /* JADX INFO: renamed from: w */
    public String f29572w;

    public C7114td(JSONObject jSONObject) {
        this.f29571vf = false;
        if (jSONObject == null) {
            return;
        }
        this.f29571vf = jSONObject.optBoolean("use_interact_webview", false);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_playable_client");
        if (jSONObjectOptJSONObject != null) {
            this.f29567a = new C7097mq(jSONObjectOptJSONObject.optJSONObject("components"), 1);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("easy_playable");
        if (jSONObjectOptJSONObject2 != null) {
            this.f29570t = new vf(jSONObjectOptJSONObject2.optJSONObject("components"), 2);
        }
        this.f29568dt = jSONObject.optInt("style_category");
        this.f29569i = jSONObject.optString("exp_id");
        this.f29572w = jSONObject.optString("group_id");
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28841vf(C7088k c7088k) {
        return m28835a(c7088k) || m28839t(c7088k);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m28835a(C7088k c7088k) {
        C7114td c7114tdM28252iz;
        C7097mq c7097mq;
        return (c7088k == null || (c7114tdM28252iz = c7088k.m28252iz()) == null || (c7097mq = c7114tdM28252iz.f29567a) == null || !c7097mq.m28607l()) ? false : true;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m28839t(C7088k c7088k) {
        C7114td c7114tdM28252iz;
        vf vfVar;
        return (c7088k == null || (c7114tdM28252iz = c7088k.m28252iz()) == null || !c7114tdM28252iz.f29571vf || (vfVar = c7114tdM28252iz.f29570t) == null || !vfVar.m28845w()) ? false : true;
    }

    /* JADX INFO: renamed from: dt */
    public static int m28836dt(C7088k c7088k) {
        if (c7088k == null) {
            return 0;
        }
        return c7088k.m28252iz().f29568dt;
    }

    /* JADX INFO: renamed from: i */
    public static String m28837i(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28252iz().f29569i;
    }

    /* JADX INFO: renamed from: w */
    public static String m28842w(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28252iz().f29572w;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28840vf() {
        int i = C9414td.f41929dt;
        return (i >= 6322 && i < 6400) || i >= 6406;
    }

    /* JADX INFO: renamed from: mj */
    public static vf m28838mj(C7088k c7088k) {
        C7114td c7114tdM28252iz;
        if (c7088k == null || (c7114tdM28252iz = c7088k.m28252iz()) == null) {
            return null;
        }
        return c7114tdM28252iz.f29570t;
    }

    /* JADX INFO: renamed from: y */
    public static C7097mq m28843y(C7088k c7088k) {
        C7114td c7114tdM28252iz;
        if (c7088k == null || (c7114tdM28252iz = c7088k.m28252iz()) == null) {
            return null;
        }
        return c7114tdM28252iz.f29567a;
    }

    /* JADX INFO: renamed from: com.byazt.az.td$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 992})
    public static class vf extends AbstractC7087ju {

        /* JADX INFO: renamed from: a */
        public C25954vf f29573a;

        /* JADX INFO: renamed from: t */
        public C25954vf f29574t;

        @Override // com.byazt.p271az.AbstractC7087ju
        /* JADX INFO: renamed from: t */
        public int mo28099t() {
            return 0;
        }

        public vf(JSONObject jSONObject, int i) {
            if (jSONObject == null) {
                return;
            }
            this.f29573a = new C25954vf(jSONObject.optJSONObject("vertical"));
            this.f29574t = new C25954vf(jSONObject.optJSONObject("horizontal"));
            this.f29168vf = i;
        }

        /* JADX INFO: renamed from: w */
        public boolean m28845w() {
            C25954vf c25954vf = this.f29574t;
            if (c25954vf != null && c25954vf.m28846vf()) {
                return true;
            }
            C25954vf c25954vf2 = this.f29573a;
            return c25954vf2 != null && c25954vf2.m28846vf();
        }

        /* JADX INFO: renamed from: vf */
        public String m28844vf(boolean z) {
            C25954vf c25954vf;
            if (z && (c25954vf = this.f29573a) != null && c25954vf.m28846vf()) {
                return this.f29573a.f29576vf;
            }
            C25954vf c25954vf2 = this.f29574t;
            if (c25954vf2 != null && c25954vf2.m28846vf()) {
                return this.f29574t.f29576vf;
            }
            C25954vf c25954vf3 = this.f29573a;
            if (c25954vf3 != null && c25954vf3.m28846vf()) {
                return this.f29573a.f29576vf;
            }
            return "";
        }

        @Override // com.byazt.p271az.AbstractC7087ju
        /* JADX INFO: renamed from: dt */
        public int mo28097dt() {
            C25954vf c25954vf = this.f29573a;
            if (c25954vf != null) {
                return c25954vf.f29575a;
            }
            C25954vf c25954vf2 = this.f29574t;
            if (c25954vf2 != null) {
                return c25954vf2.f29575a;
            }
            return 0;
        }

        @Override // com.byazt.p271az.AbstractC7087ju
        /* JADX INFO: renamed from: i */
        public String mo28098i() {
            return "";
        }

        /* JADX INFO: renamed from: com.byazt.az.td$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 315, 1521})
        public static class C25954vf {

            /* JADX INFO: renamed from: a */
            public int f29575a;

            /* JADX INFO: renamed from: vf */
            public String f29576vf;

            public C25954vf(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                this.f29576vf = jSONObject.optString("entry");
                this.f29575a = jSONObject.optInt("displayAreaAndroid");
            }

            /* JADX INFO: renamed from: vf */
            public boolean m28846vf() {
                return !TextUtils.isEmpty(this.f29576vf);
            }
        }
    }
}
