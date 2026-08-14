package com.byazt.p613qr;

import android.content.Context;
import com.byazt.p322df.C7502vf;
import com.byazt.p341eb.C7616vf;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9801cz;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.qr.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1207, 71})
public class C9652dt {

    /* JADX INFO: renamed from: com.byazt.qr.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1207, 111})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public volatile String f43309a;

        /* JADX INFO: renamed from: dt */
        public volatile boolean f43310dt;

        /* JADX INFO: renamed from: i */
        public volatile boolean f43311i;

        /* JADX INFO: renamed from: t */
        public volatile int f43312t;

        /* JADX INFO: renamed from: vf */
        public volatile Context f43313vf;

        /* JADX INFO: renamed from: w */
        public volatile int f43314w;

        /* JADX INFO: renamed from: vf */
        public vf m46170vf(Context context) {
            if (context == null) {
                return this;
            }
            this.f43313vf = context.getApplicationContext();
            C9653t.m46174vf(this.f43313vf);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m46171vf(String str) {
            this.f43309a = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m46169vf(int i) {
            this.f43312t = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m46172vf(boolean z) {
            this.f43310dt = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m46168a(int i) {
            this.f43314w = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public InterfaceSharedPreferencesC9951i m46173vf() {
            if (this.f43312t == 2) {
                return m46167t();
            }
            return m46166a();
        }

        /* JADX INFO: renamed from: a */
        private InterfaceSharedPreferencesC9951i m46166a() {
            if (this.f43310dt) {
                return C7616vf.m32995vf(this.f43309a);
            }
            return ((InterfaceC9801cz) C9619dt.getService("kv_store_factory")).get(this.f43309a);
        }

        /* JADX INFO: renamed from: t */
        private InterfaceSharedPreferencesC9951i m46167t() {
            InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951iM32096vf = C7502vf.m32096vf(this.f43313vf, this.f43309a, this.f43310dt, this.f43314w);
            this.f43311i = true;
            if (interfaceSharedPreferencesC9951iM32096vf != null) {
                return interfaceSharedPreferencesC9951iM32096vf;
            }
            this.f43311i = false;
            return m46166a();
        }
    }
}
