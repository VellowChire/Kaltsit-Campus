package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mobads.sdk.internal.InterfaceC5821x;
import java.io.IOException;
import java.net.URL;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ck */
/* JADX INFO: loaded from: classes2.dex */
public class C5759ck implements Observer {

    /* JADX INFO: renamed from: a */
    private static final String f21423a = "APKParser";

    /* JADX INFO: renamed from: g */
    private static final String f21424g = "__xadsdk_downloaded__version__";

    /* JADX INFO: renamed from: h */
    private static final String f21425h = "version";

    /* JADX INFO: renamed from: b */
    private Context f21426b;

    /* JADX INFO: renamed from: c */
    private URL f21427c;

    /* JADX INFO: renamed from: d */
    private String f21428d;

    /* JADX INFO: renamed from: e */
    private final C5747bz f21429e;

    /* JADX INFO: renamed from: f */
    private a f21430f;

    /* JADX INFO: renamed from: i */
    private SharedPreferences f21431i;

    /* JADX INFO: renamed from: j */
    private SharedPreferences.OnSharedPreferenceChangeListener f21432j;

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ck$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo18321a(C5747bz c5747bz);

        /* JADX INFO: renamed from: b */
        void mo18322b(C5747bz c5747bz);
    }

    public C5759ck(Context context, URL url, C5747bz c5747bz, a aVar) {
        this.f21427c = null;
        this.f21428d = null;
        this.f21432j = new SharedPreferencesOnSharedPreferenceChangeListenerC5760cl(this);
        this.f21427c = url;
        this.f21429e = c5747bz;
        m18384a(context, aVar);
    }

    public C5759ck(Context context, String str, C5747bz c5747bz, a aVar) {
        this.f21427c = null;
        this.f21428d = null;
        this.f21432j = new SharedPreferencesOnSharedPreferenceChangeListenerC5760cl(this);
        this.f21428d = str;
        this.f21429e = c5747bz;
        m18384a(context, aVar);
    }

    /* JADX INFO: renamed from: a */
    private void m18384a(Context context, a aVar) {
        this.f21426b = context;
        this.f21430f = aVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences(f21424g, 0);
        this.f21431i = sharedPreferences;
        sharedPreferences.registerOnSharedPreferenceChangeListener(this.f21432j);
    }

    /* JADX INFO: renamed from: a */
    public void m18385a(String str, String str2) throws IOException {
        RunnableC5706am runnableC5706am = new RunnableC5706am(this.f21426b, this.f21428d != null ? new URL(this.f21428d) : this.f21427c, str, str2, false);
        runnableC5706am.addObserver(this);
        runnableC5706am.mo17955a();
        SharedPreferences.Editor editorEdit = this.f21431i.edit();
        editorEdit.putString("version", this.f21429e.toString());
        editorEdit.apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        InterfaceC5821x interfaceC5821x = (InterfaceC5821x) observable;
        if (interfaceC5821x.mo17969l() == InterfaceC5821x.a.COMPLETED) {
            this.f21430f.mo18321a(new C5747bz(this.f21429e, interfaceC5821x.mo17964g(), Boolean.TRUE));
        }
        if (interfaceC5821x.mo17969l() == InterfaceC5821x.a.ERROR) {
            this.f21430f.mo18322b(new C5747bz(this.f21429e, interfaceC5821x.mo17964g(), Boolean.FALSE));
        }
    }
}
