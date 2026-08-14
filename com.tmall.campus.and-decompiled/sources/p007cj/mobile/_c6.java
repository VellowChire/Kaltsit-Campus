package p007cj.mobile;

import android.content.Context;
import android.net.LocalServerSocket;
import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.kuaishou.weapon.p887p0.C12910an;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import p007cj.mobile.adsdk.lib.PtgAdSdk;

/* JADX INFO: loaded from: classes.dex */
public final class _c6 extends AsyncTask<Void, Void, String> {

    /* JADX INFO: renamed from: _a */
    public String f445_a;

    public _c6(String str) {
        this.f445_a = str;
    }

    /* JADX INFO: renamed from: _a */
    public static HashMap m490_a(Context context) {
        boolean z;
        boolean z2;
        double d;
        double d2;
        _dz _dzVar;
        HashMap map = new HashMap();
        boolean zM421_b = _at.m421_b(context);
        int iM420_a = _at.m420_a(context);
        int iM726_a = _gx.m726_a(context);
        _ca.m500_f();
        boolean z3 = _ca.f482_g;
        if (_oy.f2308_b == null) {
            synchronized (_oy.class) {
                try {
                    if (_oy.f2308_b == null) {
                        _oy.f2308_b = new _oy();
                    }
                } finally {
                }
            }
        }
        _oy _oyVar = _oy.f2308_b;
        if (TextUtils.isEmpty(_a6.f227_d)) {
            try {
                Context context2 = PtgAdSdk.getContext();
                if (context2 != null) {
                    _a6.f227_d = context2.getPackageName();
                }
            } catch (Exception unused) {
            }
        }
        String str = _a6.f227_d;
        boolean z4 = true;
        if (_oyVar.f2309_a != null) {
            z = false;
        } else {
            try {
                _oyVar.f2309_a = new LocalServerSocket(str);
                z = false;
            } catch (IOException unused2) {
                z = true;
            }
        }
        try {
            ClassLoader.getSystemClassLoader().loadClass(C12910an.f54220a).newInstance();
            ClassLoader.getSystemClassLoader().loadClass(C12910an.f54221b).newInstance();
        } catch (ClassNotFoundException unused3) {
            z2 = false;
        } catch (IllegalAccessException | InstantiationException unused4) {
        }
        z2 = true;
        String str2 = Build.TAGS;
        if (str2 == null || !str2.contains("test-keys")) {
            try {
                String[] strArr = _mq.f2015_a;
                for (int i = 0; i < 10; i++) {
                    if (new File(strArr[i]).exists()) {
                        break;
                    }
                }
            } catch (Exception unused5) {
            }
            if (!_mq.m974_a()) {
                z4 = false;
            }
        }
        _c7 _c7VarM497_c = _ca.m497_c();
        if (_c7VarM497_c == null || (_dzVar = _c7VarM497_c.f461_m) == null) {
            d = 0.0d;
            d2 = 0.0d;
        } else {
            d = _dzVar.f781_a;
            d2 = _dzVar.f782_b;
        }
        map.put("isChrg", String.valueOf(zM421_b));
        map.put("battPct", String.valueOf(iM420_a));
        map.put("netTyp", String.valueOf(iM726_a));
        map.put("devMod", String.valueOf(z3));
        map.put("spnMod", String.valueOf(z));
        map.put("xpdMod", String.valueOf(z2));
        map.put("rttMod", String.valueOf(z4));
        map.put("lat", String.valueOf(d));
        map.put(C4902f.f15101D, String.valueOf(d2));
        return map;
    }

    @Override // android.os.AsyncTask
    public final String doInBackground(Void[] voidArr) {
        try {
            Context context = PtgAdSdk.getContext();
            if (context != null) {
                this.f445_a = _hr.m758_a(this.f445_a, m490_a(context));
                _om _omVarM1056_a = _om.m1056_a();
                String str = this.f445_a;
                _lt _ltVar = _omVarM1056_a.f2282_b;
                if (_ltVar != null) {
                    _ltVar.m908_a(str);
                } else {
                    _lt _ltVar2 = new _lt();
                    _omVarM1056_a.f2282_b = _ltVar2;
                    _ltVar2.m908_a(str);
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(String str) {
        super.onPostExecute(str);
    }
}
