package com.xiaomi.push;

import java.util.LinkedList;

/* JADX INFO: renamed from: com.xiaomi.push.bj */
/* JADX INFO: loaded from: classes8.dex */
public class C24200bj {

    /* JADX INFO: renamed from: a */
    public LinkedList<a> f76159a = new LinkedList<>();

    /* JADX INFO: renamed from: com.xiaomi.push.bj$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C24200bj f76160a = new C24200bj();

        /* JADX INFO: renamed from: a */
        public int f76161a;

        /* JADX INFO: renamed from: a */
        public Object f76162a;

        /* JADX INFO: renamed from: a */
        public String f76163a;

        public a(int i, Object obj) {
            this.f76161a = i;
            this.f76162a = obj;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C24200bj m84176a() {
        return a.f76160a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized int m84177a() {
        return this.f76159a.size();
    }

    /* JADX INFO: renamed from: a */
    public synchronized LinkedList<a> m84178a() {
        LinkedList<a> linkedList;
        linkedList = this.f76159a;
        this.f76159a = new LinkedList<>();
        return linkedList;
    }

    /* JADX INFO: renamed from: a */
    public final void m84179a() {
        if (this.f76159a.size() > 100) {
            this.f76159a.removeFirst();
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m84180a(Object obj) {
        this.f76159a.add(new a(0, obj));
        m84179a();
    }
}
