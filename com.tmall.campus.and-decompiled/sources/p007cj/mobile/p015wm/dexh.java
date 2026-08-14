package p007cj.mobile.p015wm;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import org.json.JSONObject;
import p007cj.mobile.p015wm.common.utils.ConstantInfo;
import p007cj.mobile.p015wm.common.utils.DebugLog;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;
import p007cj.mobile.p015wm.common.utils.ReportUtils;
import p007cj.mobile.p015wm.common.utils.SharedPreferencesHelper;
import p007cj.mobile.p015wm.common.utils.Utils;
import p007cj.mobile.p015wm.okhttp.OkHttp;
import p007cj.mobile.p015wm.okhttp.callback.FileCallback;
import p007cj.mobile.p015wm.okhttp.callback.StringCallback;
import p007cj.mobile.p015wm.okhttp.model.Response;
import p007cj.mobile.p015wm.okhttp.utils.AesUtil;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class dexh {
    public static final String dexa = p007cj.mobile.p015wm.dexc.dexa("cmbdlmjtu");
    public static final int dexb = 4096;

    /* JADX INFO: compiled from: FileUtils.java */
    public class dexa extends FileCallback {
        public final /* synthetic */ Context dexa;
        public final /* synthetic */ String dexb;
        public final /* synthetic */ String dexc;
        public final /* synthetic */ long dexd;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public dexa(String str, String str2, Context context, String str3, String str4, long j) {
            super(str, str2);
            this.dexa = context;
            this.dexb = str3;
            this.dexc = str4;
            this.dexd = j;
        }

        @Override // p007cj.mobile.p015wm.okhttp.callback.AbsCallback, p007cj.mobile.p015wm.okhttp.callback.Callback
        public void onError(Response<File> response) {
            String string = (response == null || response.getException() == null) ? "" : response.getException().toString();
            DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("qmh!epxompbe!gbjm!") + string);
            ReportUtils.exReport(this.dexa, 200015, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗琓強眵痱楲鵦"), p007cj.mobile.p015wm.dexc.dexa("epxompbeQmvhjo!poFssps-") + string);
        }

        @Override // p007cj.mobile.p015wm.okhttp.callback.Callback
        public void onSuccess(Response<File> response) {
            if (response != null && response.isSuccessful()) {
                dexh.dexa(this.dexa, response, this.dexb, this.dexc, this.dexd);
                return;
            }
            String string = response != null ? response.toString() : "";
            DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("qmh!epxompbe!gbjm!") + string);
            ReportUtils.exReport(this.dexa, 200015, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗琓強眵痱楲鵦"), p007cj.mobile.p015wm.dexc.dexa("epxompbeQmvhjo!sftqpotf!gbjm-") + string);
        }
    }

    /* JADX INFO: compiled from: FileUtils.java */
    public class dexb extends StringCallback {
        public final /* synthetic */ Context dexa;
        public final /* synthetic */ String dexb;

        public dexb(Context context, String str) {
            this.dexa = context;
            this.dexb = str;
        }

        @Override // p007cj.mobile.p015wm.okhttp.callback.AbsCallback, p007cj.mobile.p015wm.okhttp.callback.Callback
        public void onError(Response<String> response) {
            String string = (response == null || response.getException() == null) ? "" : response.getException().toString();
            DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("qmh!sftq!gbjm!") + string);
            ReportUtils.exReport(this.dexa, 200015, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗琓強眵痱楲鵦"), p007cj.mobile.p015wm.dexc.dexa("difdlQmvhjoWfstjpo!poFssps-") + string);
        }

        @Override // p007cj.mobile.p015wm.okhttp.callback.Callback
        public void onSuccess(Response<String> response) {
            if (response != null && response.isSuccessful()) {
                dexh.dexa(this.dexa, response, this.dexb);
                return;
            }
            String string = response != null ? response.toString() : "";
            DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("qmh!sftq!gbjm!") + string);
            ReportUtils.exReport(this.dexa, 200015, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗琓強眵痱楲鵦"), p007cj.mobile.p015wm.dexc.dexa("difdlQmvhjoWfstjpo!sftqpotf!gbjm-") + string);
        }
    }

    /* JADX INFO: compiled from: FileUtils.java */
    public interface dexc {
        void dexa(boolean z);
    }

    /* JADX INFO: compiled from: FileUtils.java */
    public interface dexd {
        void onFailed(String str);

        void onSuccess(String str);
    }

    public static boolean dexa(Context context) {
        boolean zExportDexFile;
        String strDexc;
        long elapsedRealTime = Utils.getElapsedRealTime();
        DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("qmh!fyq"));
        try {
            strDexc = dexc(context);
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("qmh!fyq!gbjm!") + stackTraceString);
            ReportUtils.exReport(context, 200006, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗楲鵦"), p007cj.mobile.p015wm.dexc.dexa("fyqpsuQmvhjo!gbjm-") + stackTraceString);
            zExportDexFile = false;
        }
        if (!TextUtils.isEmpty(p007cj.mobile.p015wm.dexc.dexa("8/29/31"))) {
            if (TextUtils.isEmpty(strDexc)) {
                DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("dqmh!wfstjpo!jowbmje"));
            } else if (dexa(p007cj.mobile.p015wm.dexc.dexa("8/29/31"), strDexc).equals(strDexc)) {
                DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("tbnf!wfstjpo"));
            } else {
                DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("ejggfsfou!wfstjpo"));
            }
            zExportDexFile = Utils.exportDexFile(context, dexd(context), p007cj.mobile.p015wm.dexc.dexa("xnefwdbm`8/:/29/31"));
            DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("qmh!fyq!") + Utils.getCostTime(elapsedRealTime) + p007cj.mobile.p015wm.dexc.dexa("-") + zExportDexFile);
            return zExportDexFile;
        }
        DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("qsfqmh!wfstjpo!jowbmje"));
        ReportUtils.exReport(context, 200006, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗楲鵦"), p007cj.mobile.p015wm.dexc.dexa("fyqpsuQmvhjo!gbjm-CvjmeDpogjh/TEL`QMVHJO`WFSTJPO!jt!ovmm"));
        zExportDexFile = true;
        DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("qmh!fyq!") + Utils.getCostTime(elapsedRealTime) + p007cj.mobile.p015wm.dexc.dexa("-") + zExportDexFile);
        return zExportDexFile;
    }

    public static void dexb(Context context, String str, String str2) {
        try {
            DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("qmh!difdl!"));
            String strDexc = dexc(context);
            if (TextUtils.isEmpty(strDexc)) {
                DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("dqmh!wfstjpo!jowbmje"));
                ReportUtils.exReport(context, 200015, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗琓強眵痱楲鵦"), p007cj.mobile.p015wm.dexc.dexa("difdlQmvhjoWfstjpo!gbjm-dvssfouQmvhjoWfstjpo!jt!ovmm"));
                return;
            }
            OkHttp.get(Uri.parse(ConstantInfo.getRealNameUrl() + p007cj.mobile.p015wm.dexc.dexa("tel0hfuBqlJogp/bqj")).buildUpon().appendQueryParameter(p007cj.mobile.p015wm.dexc.dexa("telWfstjpo"), p007cj.mobile.p015wm.dexc.dexa("8/:/29/31")).appendQueryParameter(p007cj.mobile.p015wm.dexc.dexa("bqlWfstjpo"), strDexc).appendQueryParameter(p007cj.mobile.p015wm.dexc.dexa("uplfo"), str).appendQueryParameter(p007cj.mobile.p015wm.dexc.dexa("tjho"), AesUtil.md5Decode(str2 + str)).build().toString()).execute(new dexb(context, strDexc));
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("qmh!sftq!gbjm!") + stackTraceString);
            ReportUtils.exReport(context, 200015, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗琓強眵痱楲鵦"), p007cj.mobile.p015wm.dexc.dexa("difdlQmvhjoWfstjpo!gbjm-") + stackTraceString);
        }
    }

    public static String dexc(Context context) {
        try {
            SharedPreferencesHelper sharedPreferencesHelper = SharedPreferencesHelper.getInstance(context);
            String preferencesString = sharedPreferencesHelper.getPreferencesString(p007cj.mobile.p015wm.dexc.dexa("nn`tq`l23"));
            if (!TextUtils.isEmpty(preferencesString) && preferencesString.contains(p007cj.mobile.p015wm.dexc.dexa("mzxn"))) {
                preferencesString = preferencesString.replace(p007cj.mobile.p015wm.dexc.dexa("mzxn"), "");
            }
            if (TextUtils.isEmpty(preferencesString)) {
                DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("mqmh!wfstjpo!jowbmje!"));
                return "";
            }
            String preferencesString2 = sharedPreferencesHelper.getPreferencesString(p007cj.mobile.p015wm.dexc.dexa("nn`tq`l24"));
            if (!TextUtils.isEmpty(preferencesString2)) {
                return dexa(preferencesString, preferencesString2);
            }
            DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("iqmh!wfstjpo!jowbmje!"));
            return preferencesString;
        } catch (Throwable th) {
            DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("gfudi!dqmh!wfstjpo!gbjm!") + Log.getStackTraceString(th));
            ReportUtils.exReport(context, ErrorInfo.Code.WM_999967, p007cj.mobile.p015wm.dexc.dexa("痈強鰼懚楲鵦"), p007cj.mobile.p015wm.dexc.dexa("hfuDvssfouQmvhjoWfstjpo!gbjm-") + Log.getStackTraceString(th));
            return "";
        }
    }

    public static String dexd(Context context) {
        try {
            File file = new File(context.getFilesDir(), ConstantInfo.Config.PATCH_DIR_PATH);
            if (file.exists() || file.mkdirs()) {
                return file.getAbsolutePath();
            }
            DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("gbjmfe!up!dsfbuf!nvmujtubhf!tvcejsfdupsjft\""));
            return "";
        } catch (Throwable th) {
            String str = p007cj.mobile.p015wm.dexc.dexa("hfuQmvhjoGjmfQbui!gbjm!") + Log.getStackTraceString(th);
            DebugLog.loadPlugin_e(str);
            ReportUtils.exReport(context, ErrorInfo.Code.WM_999967, p007cj.mobile.p015wm.dexc.dexa("痈強鰼懚楲鵦"), str);
            return "";
        }
    }

    public static void dexc(Context context, String str, String str2) {
        BufferedWriter bufferedWriter;
        synchronized (dexh.class) {
            try {
                try {
                    String strDexb = dexb(context);
                    File file = new File(strDexb);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    bufferedWriter = new BufferedWriter(new FileWriter(strDexb + File.separator + str));
                } catch (Throwable unused) {
                }
                try {
                    bufferedWriter.write(str2, 0, str2.length());
                    bufferedWriter.close();
                } catch (Throwable th) {
                    th = th;
                    try {
                        DebugLog.common_w(p007cj.mobile.p015wm.dexc.dexa("dpogjh!xsjuf!gbjmfe!") + th);
                        if (bufferedWriter != null) {
                            bufferedWriter.close();
                        }
                    } catch (Throwable th2) {
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedWriter = null;
            }
        }
    }

    public static void dexa(Context context, String str, String str2, long j) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("qmh!epxompbe!"));
            String strDexd = dexd(context);
            OkHttp.get(str).execute(new dexa(strDexd, p007cj.mobile.p015wm.dexc.dexa("xnefwmpbe`8/:/29/31"), context, str2, strDexd, j));
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("qmh!epxompbe!gbjm!") + stackTraceString);
            ReportUtils.exReport(context, 200015, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗琓強眵痱楲鵦"), p007cj.mobile.p015wm.dexc.dexa("epxompbeQmvhjo!gbjm-") + stackTraceString);
        }
    }

    public static String dexb(Context context) {
        try {
            File file = new File(context.getFilesDir(), ConstantInfo.Config.CONFIG_DIR_PATH);
            if (!file.exists() && !file.mkdirs()) {
                DebugLog.common_e(p007cj.mobile.p015wm.dexc.dexa("gbjmfe!up!dsfbuf!nvmujtubhf!tvcejsfdupsjft"));
                return "";
            }
            return file.getAbsolutePath();
        } catch (Throwable th) {
            String str = p007cj.mobile.p015wm.dexc.dexa("hfuDpogjhGjmfQbui!gbjm!") + Log.getStackTraceString(th);
            DebugLog.common_w(str);
            ReportUtils.exReport(context, ErrorInfo.Code.WM_999967, p007cj.mobile.p015wm.dexc.dexa("痈強鰼懚楲鵦"), str);
            return "";
        }
    }

    public static void dexa(Context context, Response<File> response, String str, String str2, long j) {
        try {
            File fileBody = response.body();
            DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("qmh!epxompbe!epof!"));
            if (!dexa(context, fileBody.getAbsolutePath(), j)) {
                Utils.setFileWrite(fileBody, context);
                fileBody.delete();
                return;
            }
            File file = new File(str2, p007cj.mobile.p015wm.dexc.dexa("xnefw`8/:/29/31"));
            if (file.exists()) {
                DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("qmh!pwfsxsjuf!"));
                Utils.setFileWrite(file, context);
                file.delete();
                Utils.setFileReadOnly(file, context);
            }
            fileBody.renameTo(file);
            Utils.setFileReadOnly(file, context);
            SharedPreferencesHelper.getInstance(context).savePreferencesString(p007cj.mobile.p015wm.dexc.dexa("nn`tq`l24"), str);
            p007cj.mobile.p015wm.dexa.dexa();
        } catch (Throwable th) {
            String str3 = p007cj.mobile.p015wm.dexc.dexa("gbjmfe!up!qspdftt!vqebuf!") + Log.getStackTraceString(th);
            DebugLog.loadPlugin_e(str3);
            ReportUtils.exReport(context, 200015, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗琓強眵痱楲鵦"), str3);
        }
    }

    public static boolean dexa(Context context, String str, long j) {
        CheckedInputStream checkedInputStream;
        FileInputStream fileInputStream = null;
        try {
            DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("qmh!wfsjgz"));
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                CRC32 crc32 = new CRC32();
                checkedInputStream = new CheckedInputStream(fileInputStream2, crc32);
                try {
                    while (checkedInputStream.read(new byte[4096]) != -1) {
                    }
                    if (crc32.getValue() == j) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException unused) {
                        }
                        try {
                            checkedInputStream.close();
                            return true;
                        } catch (IOException unused2) {
                            return true;
                        }
                    }
                    DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("qmh!wfsjgz!gbjm"));
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused3) {
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    try {
                        String stackTraceString = Log.getStackTraceString(th);
                        DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("qmh!wfsjgz!gbjm") + stackTraceString);
                        ReportUtils.exReport(context, 200015, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗琓強眵痱楲鵦"), p007cj.mobile.p015wm.dexc.dexa("difdlQmvhjoDsdWbmvf!gbjm-") + stackTraceString);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused4) {
                            }
                        }
                        if (checkedInputStream == null) {
                            return false;
                        }
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                checkedInputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            checkedInputStream = null;
        }
        try {
            checkedInputStream.close();
            return false;
        } catch (IOException unused5) {
            return false;
        }
    }

    public static void dexa(Context context, Response<String> response, String str) {
        try {
            String strBody = response.body();
            if (!TextUtils.isEmpty(strBody)) {
                JSONObject jSONObject = new JSONObject(strBody);
                int i = jSONObject.getInt(p007cj.mobile.p015wm.dexc.dexa("sfu"));
                DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("qmh!sftq!") + i);
                if (i == 0) {
                    String string = jSONObject.getString(p007cj.mobile.p015wm.dexc.dexa("wfstjpo"));
                    DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("qmh!sftq!") + string);
                    String string2 = jSONObject.getString(p007cj.mobile.p015wm.dexc.dexa("epxompbeVsm"));
                    long j = jSONObject.getLong(p007cj.mobile.p015wm.dexc.dexa("difdlTvn"));
                    if (!TextUtils.isEmpty(string)) {
                        if (dexa(context, string, str)) {
                            dexa(context, string2, string, j);
                        } else {
                            DebugLog.loadPlugin(p007cj.mobile.p015wm.dexc.dexa("qmh!sftq!op!ebub"));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("qmh!sftq!gbjm!") + th);
            ReportUtils.exReport(context, 200015, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗琓強眵痱楲鵦"), p007cj.mobile.p015wm.dexc.dexa("epDifdlQmvhjoWfstjpoSftqpotf!gbjm-") + Log.getStackTraceString(th));
        }
    }

    public static boolean dexa(Context context, String str, String str2) {
        try {
            return !dexa(str, str2).equals(str2);
        } catch (Throwable th) {
            DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("qmh!difdl!gbjm") + th);
            ReportUtils.exReport(context, 200015, p007cj.mobile.p015wm.dexc.dexa("TEL扞樌捗琓強眵痱楲鵦"), p007cj.mobile.p015wm.dexc.dexa("difdlJtOffeEpxompbeQmvhjo!gbjm-") + Log.getStackTraceString(th));
            return false;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(2:26|4)|(2:28|5)|(6:6|(1:8)(1:30)|22|14|24|15)|(1:10)|22|14|24|15) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void dexa(Context context, String str, dexd dexdVar) {
        BufferedReader bufferedReader;
        StringBuilder sb;
        synchronized (dexh.class) {
            try {
                bufferedReader = new BufferedReader(new FileReader(dexb(context) + File.separator + str));
            } catch (Throwable unused) {
                bufferedReader = null;
            }
            try {
                sb = new StringBuilder();
            } catch (Throwable unused2) {
                if (bufferedReader != null) {
                }
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                } else {
                    sb.append(line);
                }
                bufferedReader.close();
            }
            if (dexdVar != null) {
                dexdVar.onSuccess(sb.toString());
            }
            bufferedReader.close();
        }
    }

    public static String dexa(String str, String str2) {
        try {
            String[] strArrSplit = str.split(p007cj.mobile.p015wm.dexc.dexa("]/"));
            String[] strArrSplit2 = str2.split(p007cj.mobile.p015wm.dexc.dexa("]/"));
            int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
            int i = 0;
            while (i < iMax) {
                int i2 = i < strArrSplit.length ? Integer.parseInt(strArrSplit[i]) : 0;
                int i3 = i < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i]) : 0;
                if (i2 > i3) {
                    return str;
                }
                if (i2 < i3) {
                    return str2;
                }
                i++;
            }
            return str;
        } catch (Throwable th) {
            DebugLog.loadPlugin_e(p007cj.mobile.p015wm.dexc.dexa("hfuNbyWfstjpo!gbjm-") + Log.getStackTraceString(th));
            return str;
        }
    }
}
