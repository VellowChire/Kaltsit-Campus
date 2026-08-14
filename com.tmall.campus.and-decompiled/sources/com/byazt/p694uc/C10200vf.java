package com.byazt.p694uc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.p600qa.C9552ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p775xr.C10823vf;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.byazt.uc.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 833, 16})
public class C10200vf {

    /* JADX INFO: renamed from: dt */
    public final SharedPreferences.Editor f46135dt;

    /* JADX INFO: renamed from: t */
    public final SharedPreferences f46136t;

    /* JADX INFO: renamed from: vf */
    public final ReentrantReadWriteLock f46137vf = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: a */
    public final Map<String, String> f46134a = new HashMap();

    public C10200vf(Context context) {
        SharedPreferences sharedPreferencesM45792a = C9552ju.m45792a(context);
        this.f46136t = sharedPreferencesM45792a;
        this.f46135dt = sharedPreferencesM45792a.edit();
    }

    /* JADX INFO: renamed from: vf */
    public void m49828vf(String str, String str2) {
        this.f46137vf.writeLock().lock();
        try {
            this.f46134a.put(str, str2);
            C10823vf.m52894vf("__kite", "updateMemoryCacheBySync# update mem success, key: ".concat(String.valueOf(str)));
        } finally {
            this.f46137vf.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m49826a(String str, String str2) {
        try {
            this.f46135dt.putString(str, str2);
            this.f46135dt.commit();
        } catch (Exception e) {
            C10823vf.m52887a("__kiteupdateDiskCache# error " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m49827vf(String str) {
        String str2 = this.f46134a.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        this.f46137vf.readLock().lock();
        try {
            String string = this.f46134a.get(str);
            if (TextUtils.isEmpty(string)) {
                string = this.f46136t.getString(str, "");
                if (!TextUtils.isEmpty(string)) {
                    this.f46134a.put(str, string);
                    if (C10823vf.m52889a()) {
                        C10823vf.m52893vf("__kitegetCacheOrFromDisk# check cache: " + str + " is empty, read from sp and update cache.");
                    }
                }
            }
            return string != null ? string : "";
        } finally {
            this.f46137vf.readLock().unlock();
        }
    }
}
