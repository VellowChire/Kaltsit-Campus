package com.vivo.push;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.vivo.push.util.C24077o;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.vivo.push.a */
/* JADX INFO: compiled from: BundleWapper.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C23974a {

    /* JADX INFO: renamed from: a */
    private Bundle f75610a;

    /* JADX INFO: renamed from: b */
    private String f75611b;

    /* JADX INFO: renamed from: c */
    private String f75612c;

    public C23974a(String str, String str2, Bundle bundle) {
        this.f75611b = str;
        this.f75612c = str2;
        this.f75610a = bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C23974a m83364a(Intent intent) {
        String string;
        if (intent == null) {
            C24077o.m83632a("BundleWapper", "create error : intent is null");
            return null;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            string = extras.getString("client_pkgname");
            if (TextUtils.isEmpty(string)) {
                string = null;
            }
        }
        if (TextUtils.isEmpty(string)) {
            C24077o.m83639b("BundleWapper", "create warning: pkgName is null");
        }
        String str = intent.getPackage();
        if (TextUtils.isEmpty(str)) {
            String packageName = intent.getComponent() != null ? intent.getComponent().getPackageName() : null;
            if (TextUtils.isEmpty(packageName)) {
                C24077o.m83639b("BundleWapper", "create warning: targetPkgName is null");
            }
            str = packageName;
        }
        return new C23974a(string, str, extras);
    }

    /* JADX INFO: renamed from: a */
    public final void m83367a(String str, int i) {
        if (this.f75610a == null) {
            this.f75610a = new Bundle();
        }
        this.f75610a.putInt(str, i);
    }

    /* JADX INFO: renamed from: a */
    public final void m83368a(String str, long j) {
        if (this.f75610a == null) {
            this.f75610a = new Bundle();
        }
        this.f75610a.putLong(str, j);
    }

    /* JADX INFO: renamed from: a */
    public final void m83370a(String str, String str2) {
        if (this.f75610a == null) {
            this.f75610a = new Bundle();
        }
        this.f75610a.putString(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m83373a(String str, byte[] bArr) {
        if (this.f75610a == null) {
            this.f75610a = new Bundle();
        }
        this.f75610a.putByteArray(str, bArr);
    }

    /* JADX INFO: renamed from: a */
    public final void m83369a(String str, Serializable serializable) {
        if (this.f75610a == null) {
            this.f75610a = new Bundle();
        }
        this.f75610a.putSerializable(str, serializable);
    }

    /* JADX INFO: renamed from: a */
    public final void m83372a(String str, boolean z) {
        if (this.f75610a == null) {
            this.f75610a = new Bundle();
        }
        this.f75610a.putBoolean(str, z);
    }

    /* JADX INFO: renamed from: a */
    public final void m83371a(String str, ArrayList<String> arrayList) {
        if (this.f75610a == null) {
            this.f75610a = new Bundle();
        }
        this.f75610a.putStringArrayList(str, arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final String m83366a(String str) {
        Bundle bundle = this.f75610a;
        if (bundle == null) {
            return null;
        }
        return bundle.getString(str);
    }

    /* JADX INFO: renamed from: b */
    public final int m83374b(String str, int i) {
        Bundle bundle = this.f75610a;
        return bundle == null ? i : bundle.getInt(str, i);
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m83377b(String str) {
        Bundle bundle = this.f75610a;
        if (bundle == null) {
            return null;
        }
        return bundle.getByteArray(str);
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList<String> m83378c(String str) {
        Bundle bundle = this.f75610a;
        if (bundle == null) {
            return null;
        }
        return bundle.getStringArrayList(str);
    }

    /* JADX INFO: renamed from: b */
    public final long m83375b(String str, long j) {
        Bundle bundle = this.f75610a;
        return bundle == null ? j : bundle.getLong(str, j);
    }

    /* JADX INFO: renamed from: d */
    public final Serializable m83379d(String str) {
        Bundle bundle = this.f75610a;
        if (bundle == null) {
            return null;
        }
        return bundle.getSerializable(str);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m83380e(String str) {
        Bundle bundle = this.f75610a;
        if (bundle == null) {
            return false;
        }
        return bundle.getBoolean(str, false);
    }

    /* JADX INFO: renamed from: a */
    public final String m83365a() {
        return this.f75611b;
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m83376b() {
        return this.f75610a;
    }
}
