package com.byazt.dht;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.dht.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_STA_KEY_ENC_UNKNOWN_ERROR, 15})
public class C7509t {

    /* JADX INFO: renamed from: vf */
    public static volatile C7509t f31837vf;

    /* JADX INFO: renamed from: a */
    public ConnectivityManager f31838a;

    /* JADX INFO: renamed from: dt */
    public a f31839dt;

    /* JADX INFO: renamed from: i */
    public boolean f31840i;

    /* JADX INFO: renamed from: t */
    public Network f31841t;

    /* JADX INFO: renamed from: com.byazt.dht.t$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo32120vf(Network network);
    }

    /* JADX INFO: renamed from: vf */
    public static C7509t m32113vf(Context context) {
        if (f31837vf == null) {
            synchronized (C7509t.class) {
                try {
                    if (f31837vf == null) {
                        f31837vf = new C7509t(context);
                    }
                } finally {
                }
            }
        }
        return f31837vf;
    }

    private C7509t(Context context) {
        try {
            this.f31838a = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m32114vf(ConnectivityManager connectivityManager) {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(connectivityManager, new Object[0])).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m32117vf() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = this.f31838a;
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || (activeNetwork = this.f31838a.getActiveNetwork()) == null || (networkCapabilities = this.f31838a.getNetworkCapabilities(activeNetwork)) == null) {
                return 0;
            }
            boolean zHasTransport = networkCapabilities.hasTransport(4);
            boolean zHasTransport2 = networkCapabilities.hasTransport(0);
            boolean zHasTransport3 = networkCapabilities.hasTransport(1);
            if (zHasTransport) {
                return 4;
            }
            if (m32114vf(this.f31838a) && zHasTransport3) {
                return 3;
            }
            if (zHasTransport3) {
                return 1;
            }
            return zHasTransport2 ? 2 : 5;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.byazt.dht.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_STA_KEY_ENC_UNKNOWN_ERROR, 228})
    public static class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        public final C7509t f31842a;

        /* JADX INFO: renamed from: t */
        public AtomicBoolean f31843t = new AtomicBoolean(false);

        /* JADX INFO: renamed from: vf */
        public vf f31844vf;

        public a(vf vfVar, C7509t c7509t) {
            this.f31844vf = vfVar;
            this.f31842a = c7509t;
        }

        /* JADX INFO: renamed from: vf */
        public void m32119vf(vf vfVar) {
            this.f31844vf = vfVar;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            if (this.f31843t.compareAndSet(false, true)) {
                try {
                    this.f31842a.f31841t = network;
                    this.f31844vf.mo32120vf(network);
                    this.f31842a.f31840i = false;
                } catch (Exception unused) {
                    this.f31842a.f31841t = null;
                    this.f31844vf.mo32120vf(null);
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            this.f31842a.f31840i = true;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32118vf(vf vfVar) {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = this.f31838a;
        if (connectivityManager == null) {
            vfVar.mo32120vf(null);
            return;
        }
        Network network = this.f31841t;
        if (network != null && !this.f31840i && (networkInfo = connectivityManager.getNetworkInfo(network)) != null && networkInfo.isAvailable()) {
            vfVar.mo32120vf(this.f31841t);
            return;
        }
        a aVar = this.f31839dt;
        if (aVar != null) {
            aVar.m32119vf(vfVar);
            return;
        }
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addTransportType(0).build();
        a aVar2 = new a(vfVar, f31837vf);
        this.f31839dt = aVar2;
        try {
            this.f31838a.requestNetwork(networkRequestBuild, aVar2);
        } catch (Exception unused) {
            vfVar.mo32120vf(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public synchronized void m32116a() {
        ConnectivityManager connectivityManager = this.f31838a;
        if (connectivityManager == null) {
            return;
        }
        try {
            try {
                a aVar = this.f31839dt;
                if (aVar == null) {
                    return;
                }
                connectivityManager.unregisterNetworkCallback(aVar);
            } catch (Exception unused) {
            }
        } finally {
            this.f31839dt = null;
            this.f31841t = null;
        }
    }
}
