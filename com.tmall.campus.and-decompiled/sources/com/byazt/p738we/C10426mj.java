package com.byazt.p738we;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.p483kk.C8653i;
import com.byazt.p551nt.C9244td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p738we.InterfaceC10428vf;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.we.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 692, 120})
public class C10426mj implements InterfaceC10428vf.vf {

    /* JADX INFO: renamed from: a */
    public C10127a f47448a;

    /* JADX INFO: renamed from: dt */
    public int f47449dt;

    /* JADX INFO: renamed from: t */
    public int f47450t;

    /* JADX INFO: renamed from: vf */
    public List<InterfaceC10428vf> f47451vf;

    /* JADX INFO: renamed from: dt */
    public static /* synthetic */ int m50929dt(C10426mj c10426mj) {
        int i = c10426mj.f47450t;
        c10426mj.f47450t = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ int m50933w(C10426mj c10426mj) {
        int i = c10426mj.f47449dt;
        c10426mj.f47449dt = i + 1;
        return i;
    }

    public C10426mj(List<InterfaceC10428vf> list) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f47451vf = copyOnWriteArrayList;
        this.f47450t = 0;
        this.f47449dt = 0;
        if (list != null) {
            copyOnWriteArrayList.addAll(list);
        }
    }

    @Override // com.byazt.p738we.InterfaceC10428vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo50935vf(C10127a c10127a) {
        if (this.f47448a != c10127a && c10127a != null) {
            this.f47448a = c10127a;
        }
        if (C9244td.m43603vf(this.f47451vf)) {
            return;
        }
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.we.mj.1
            @Override // java.lang.Runnable
            public void run() {
                if (C10426mj.this.f47450t == 0 && C10426mj.this.f47448a != null) {
                    C10426mj.this.f47448a.m49348a(SystemClock.elapsedRealtime());
                }
                if (C10426mj.this.f47451vf.size() > C10426mj.this.f47450t) {
                    ((InterfaceC10428vf) C10426mj.this.f47451vf.get(C10426mj.m50929dt(C10426mj.this))).mo50914vf(C10426mj.this);
                }
            }
        });
    }

    @Override // com.byazt.p738we.InterfaceC10428vf.vf
    /* JADX INFO: renamed from: vf */
    public C10127a mo50934vf() {
        return this.f47448a;
    }

    @Override // com.byazt.p738we.InterfaceC10428vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo50936vf(String str) {
        C10127a c10127a;
        if (!TextUtils.isEmpty(str) && (c10127a = this.f47448a) != null) {
            c10127a.m49349a(str);
        }
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.we.mj.2
            @Override // java.lang.Runnable
            public void run() {
                if (C10426mj.this.f47451vf.size() > C10426mj.this.f47449dt) {
                    ((InterfaceC10428vf) C10426mj.this.f47451vf.get(C10426mj.m50933w(C10426mj.this))).mo50904a(C10426mj.this);
                }
            }
        });
    }
}
