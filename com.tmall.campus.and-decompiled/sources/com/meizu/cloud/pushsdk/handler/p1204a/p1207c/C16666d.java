package com.meizu.cloud.pushsdk.handler.p1204a.p1207c;

import android.text.TextUtils;
import com.meizu.cloud.pushsdk.p1195d.p1196a.C16628c;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.c.d */
/* JADX INFO: loaded from: classes5.dex */
public class C16666d {

    /* JADX INFO: renamed from: a */
    public String f62046a;

    /* JADX INFO: renamed from: b */
    public String f62047b;

    /* JADX INFO: renamed from: c */
    public String f62048c;

    /* JADX INFO: renamed from: d */
    public String f62049d;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.c.d$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f62050a;

        /* JADX INFO: renamed from: b */
        public String f62051b;

        /* JADX INFO: renamed from: c */
        public String f62052c;

        /* JADX INFO: renamed from: d */
        public String f62053d;

        /* JADX INFO: renamed from: a */
        public a m73031a(String str) {
            this.f62050a = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C16666d m73032a() {
            return new C16666d(this);
        }

        /* JADX INFO: renamed from: b */
        public a m73033b(String str) {
            this.f62051b = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m73034c(String str) {
            this.f62052c = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m73035d(String str) {
            this.f62053d = str;
            return this;
        }
    }

    public C16666d() {
    }

    public C16666d(a aVar) {
        this.f62046a = !TextUtils.isEmpty(aVar.f62050a) ? aVar.f62050a : "";
        this.f62047b = !TextUtils.isEmpty(aVar.f62051b) ? aVar.f62051b : "";
        this.f62048c = !TextUtils.isEmpty(aVar.f62052c) ? aVar.f62052c : "";
        this.f62049d = TextUtils.isEmpty(aVar.f62053d) ? "" : aVar.f62053d;
    }

    /* JADX INFO: renamed from: a */
    public static a m73021a() {
        return new a();
    }

    /* JADX INFO: renamed from: b */
    public String m73022b() {
        C16628c c16628c = new C16628c();
        c16628c.mo72791a("task_id", this.f62046a);
        c16628c.mo72791a("seq_id", this.f62047b);
        c16628c.mo72791a("push_timestamp", this.f62048c);
        c16628c.mo72791a("device_id", this.f62049d);
        return c16628c.toString();
    }

    /* JADX INFO: renamed from: c */
    public String m73023c() {
        return this.f62046a;
    }

    /* JADX INFO: renamed from: d */
    public String m73024d() {
        return this.f62047b;
    }

    /* JADX INFO: renamed from: e */
    public String m73025e() {
        return this.f62048c;
    }

    /* JADX INFO: renamed from: f */
    public String m73026f() {
        return this.f62049d;
    }
}
