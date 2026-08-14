package p007cj.mobile;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _fp implements _hv {

    /* JADX INFO: renamed from: _a */
    public File f1029_a = m686_a();

    /* JADX INFO: renamed from: cj.mobile._fp$_a */
    public class RunnableC1533_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _hw f1030_a;

        public RunnableC1533_a(_hw _hwVar) {
            this.f1030_a = _hwVar;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(6:(4:195|92|191|93)|(3:(5:193|94|(1:96)(1:203)|185|103)|185|103)|99|(1:101)|169|102) */
        /* JADX WARN: Can't wrap try/catch for region: R(9:15|(8:197|16|(1:18)(1:202)|29|162|30|160|31)|21|166|22|162|30|160|31) */
        /* JADX WARN: Removed duplicated region for block: B:128:0x018e  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x0195  */
        /* JADX WARN: Removed duplicated region for block: B:135:0x01a2  */
        /* JADX WARN: Removed duplicated region for block: B:171:0x00bf A[EXC_TOP_SPLITTER, PHI: r0 r5
  0x00bf: PHI (r0v42 java.io.InputStream) = (r0v41 java.io.InputStream), (r0v48 java.io.InputStream) binds: [B:57:0x00bd, B:45:0x00ab] A[DONT_GENERATE, DONT_INLINE]
  0x00bf: PHI (r5v17 byte[]) = (r5v16 byte[]), (r5v21 byte[]) binds: [B:57:0x00bd, B:45:0x00ab] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:179:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:187:0x0183 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:189:0x017e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:208:? A[SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() throws Throwable {
            String string;
            byte[] byteArray;
            BufferedReader bufferedReader;
            FileReader fileReader;
            StringBuilder sb;
            Throwable th;
            InputStream inputStreamOpenInputStream;
            Uri uriM1060_a;
            InputStream localPolicyFileInputStream = PtgAdSdk.getConfig().getLocalPolicyFileInputStream();
            File localPolicyFile = PtgAdSdk.getConfig().getLocalPolicyFile();
            String strM849_d = _kj.m849_d(PtgAdSdk.getContext(), "local_config");
            if (localPolicyFileInputStream == null && localPolicyFile == null && _fp.this.f1029_a == null && TextUtils.isEmpty(strM849_d)) {
                Logger.m1202d("LocalConfigPolicyLoader: not find local Policy");
                _hw _hwVar = this.f1030_a;
                if (_hwVar != null) {
                    _hwVar.mo506_c("not find local Policy");
                    return;
                }
                return;
            }
            String string2 = "";
            if (localPolicyFileInputStream != null) {
                StringBuilder sb2 = new StringBuilder();
                InputStreamReader inputStreamReader = new InputStreamReader(localPolicyFileInputStream);
                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                try {
                    while (true) {
                        try {
                            try {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    break;
                                } else {
                                    sb2.append(line);
                                }
                            } catch (IOException unused) {
                            }
                        } catch (Exception unused2) {
                            localPolicyFileInputStream.close();
                        } catch (Throwable th2) {
                            try {
                                localPolicyFileInputStream.close();
                            } catch (IOException unused3) {
                            }
                            try {
                                inputStreamReader.close();
                            } catch (IOException unused4) {
                            }
                            try {
                                bufferedReader2.close();
                                throw th2;
                            } catch (IOException unused5) {
                                throw th2;
                            }
                        }
                        string = "";
                        inputStreamReader.close();
                        bufferedReader2.close();
                    }
                    bufferedReader2.close();
                } catch (IOException unused6) {
                }
                string = sb2.toString();
                localPolicyFileInputStream.close();
                inputStreamReader.close();
            } else {
                string = "";
            }
            if (localPolicyFile != null && localPolicyFile.exists() && (uriM1060_a = _oq.m1060_a(PtgAdSdk.getContext(), localPolicyFile)) != null) {
                string2 = uriM1060_a.toString();
            }
            FileReader fileReader2 = null;
            BufferedReader bufferedReader3 = null;
            if (TextUtils.isEmpty(string2)) {
                byteArray = null;
            } else {
                try {
                    inputStreamOpenInputStream = PtgAdSdk.getContext().getContentResolver().openInputStream(Uri.parse(string2));
                    try {
                        try {
                            byteArray = _oq.m1061_a(inputStreamOpenInputStream).toByteArray();
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            byteArray = null;
                            if (inputStreamOpenInputStream != null) {
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    inputStreamOpenInputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    inputStreamOpenInputStream = null;
                    if (inputStreamOpenInputStream != null) {
                    }
                    throw th;
                }
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                if (byteArray == null || byteArray.length == 0) {
                    Logger.m1205e("find local policy file fail ，uri = " + string2);
                }
            }
            String localPolicyEncode = PtgAdSdk.getConfig().getLocalPolicyEncode();
            if (TextUtils.isEmpty(localPolicyEncode)) {
                Logger.m1205e("local policy encode unset");
                _hw _hwVar2 = this.f1030_a;
                if (_hwVar2 != null) {
                    _hwVar2.mo506_c("local policy encode unset");
                    return;
                }
                return;
            }
            if (byteArray != null && byteArray.length > 0) {
                try {
                    string = new String(byteArray, Charset.forName(localPolicyEncode));
                } catch (Exception unused7) {
                    Logger.m1205e("local policy decode fail");
                    _hw _hwVar3 = this.f1030_a;
                    if (_hwVar3 != null) {
                        _hwVar3.mo506_c("local policy decode fail");
                        return;
                    }
                    return;
                }
            }
            File file = _fp.this.f1029_a;
            if (file != null && file.exists()) {
                try {
                    sb = new StringBuilder();
                    fileReader = new FileReader(_fp.this.f1029_a);
                    try {
                        bufferedReader = new BufferedReader(fileReader);
                    } catch (Exception unused8) {
                        bufferedReader = null;
                    } catch (Throwable th5) {
                        th = th5;
                        if (fileReader != null) {
                        }
                        if (bufferedReader3 != null) {
                        }
                    }
                } catch (Exception unused9) {
                    fileReader = null;
                    bufferedReader = null;
                } catch (Throwable th6) {
                    th = th6;
                    bufferedReader = null;
                    fileReader = fileReader2;
                    bufferedReader3 = bufferedReader;
                    if (fileReader != null) {
                    }
                    if (bufferedReader3 != null) {
                    }
                }
                try {
                    while (true) {
                        try {
                            String line2 = bufferedReader.readLine();
                            if (line2 == null) {
                                break;
                            } else {
                                sb.append(line2);
                            }
                        } catch (Exception unused10) {
                            try {
                                Logger.m1205e("global local policy read fail");
                                if (fileReader != null) {
                                    try {
                                        fileReader.close();
                                    } catch (Exception unused11) {
                                    }
                                }
                                if (bufferedReader != null) {
                                }
                                if (!TextUtils.isEmpty(string)) {
                                }
                                if (!TextUtils.isEmpty(strM849_d)) {
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                fileReader2 = fileReader;
                                fileReader = fileReader2;
                                bufferedReader3 = bufferedReader;
                                if (fileReader != null) {
                                    try {
                                        fileReader.close();
                                    } catch (Exception unused12) {
                                    }
                                }
                                if (bufferedReader3 != null) {
                                    throw th;
                                }
                                try {
                                    bufferedReader3.close();
                                    throw th;
                                } catch (Exception unused13) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            bufferedReader3 = bufferedReader;
                            if (fileReader != null) {
                            }
                            if (bufferedReader3 != null) {
                            }
                        }
                        bufferedReader.close();
                    }
                    bufferedReader.close();
                } catch (Exception unused14) {
                }
                if (sb.length() > 0) {
                    string = sb.toString();
                }
                fileReader.close();
            }
            if (!TextUtils.isEmpty(string)) {
                strM849_d = string;
            }
            if (!TextUtils.isEmpty(strM849_d)) {
                Logger.m1205e("all local policy decode fail");
                _hw _hwVar4 = this.f1030_a;
                if (_hwVar4 != null) {
                    _hwVar4.mo506_c("all local policy decode fail");
                    return;
                }
                return;
            }
            _cg _cgVar = new _cg();
            _ck _ckVar = new _ck();
            if (!_ckVar.m525_c(strM849_d)) {
                _fp.this.getClass();
                Logger.m1205e(new AdErrorImpl(10019, "local policy config parse fail", (Object) null).getMessage());
                this.f1030_a.mo506_c("local policy config parse fail");
            } else if (_cgVar.m508_a(strM849_d, _ckVar)) {
                this.f1030_a.mo503_a(_cgVar, _ckVar);
                this.f1030_a.mo505_b(strM849_d);
                this.f1030_a.mo504_a(strM849_d);
            } else {
                _fp.this.getClass();
                Logger.m1205e(new AdErrorImpl(10019, "local policy data parse fail", (Object) null).getMessage());
                this.f1030_a.mo506_c("local policy data parse fail");
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static File m686_a() {
        Context context = PtgAdSdk.getContext();
        if (context != null && !TextUtils.isEmpty(PtgAdSdk.getConfig().getKeyToken())) {
            try {
                File file = new File(context.getExternalFilesDir(null), PtgAdSdk.getConfig().getKeyToken());
                if (file.exists()) {
                    if (file.canRead()) {
                        return file;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // p007cj.mobile._hv
    /* JADX INFO: renamed from: _a */
    public final void mo599_a(_hw _hwVar) {
        mo600_b(_hwVar);
    }

    @Override // p007cj.mobile._hv
    /* JADX INFO: renamed from: _b */
    public final void mo600_b(_hw _hwVar) {
        C1976_d.m1230_b(new RunnableC1533_a(_hwVar));
    }
}
