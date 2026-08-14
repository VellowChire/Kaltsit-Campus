package com.alipay.sdk.p048m.p069k;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.alipay.sdk.p048m.p086t.C3772a;
import com.alipay.sdk.p048m.p087u.C3775c;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p087u.C3786n;
import com.alipay.sdk.p048m.p089w.C3789b;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.impl.ResponseProtocolType;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.k.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3719b {

    /* JADX INFO: renamed from: A */
    public static final String f5089A = "SSLDenied";

    /* JADX INFO: renamed from: A0 */
    public static final String f5090A0 = "out_trade_no";

    /* JADX INFO: renamed from: B */
    public static final String f5091B = "H5PayDataAnalysisError";

    /* JADX INFO: renamed from: B0 */
    public static final String f5092B0 = "trade_no";

    /* JADX INFO: renamed from: C */
    public static final String f5093C = "H5AuthDataAnalysisError";

    /* JADX INFO: renamed from: C0 */
    public static final String f5094C0 = "biz_content";

    /* JADX INFO: renamed from: D */
    public static final String f5095D = "PublicKeyUnmatch";

    /* JADX INFO: renamed from: D0 */
    public static final String f5096D0 = "app_id";

    /* JADX INFO: renamed from: E */
    public static final String f5097E = "ClientBindFailed";

    /* JADX INFO: renamed from: F */
    public static final String f5098F = "TriDesEncryptError";

    /* JADX INFO: renamed from: G */
    public static final String f5099G = "TriDesDecryptError";

    /* JADX INFO: renamed from: H */
    public static final String f5100H = "ClientBindException";

    /* JADX INFO: renamed from: I */
    public static final String f5101I = "SaveTradeTokenError";

    /* JADX INFO: renamed from: J */
    public static final String f5102J = "ClientBindServiceFailed";

    /* JADX INFO: renamed from: K */
    public static final String f5103K = "TryStartServiceEx";

    /* JADX INFO: renamed from: L */
    public static final String f5104L = "BindWaitTimeoutEx";

    /* JADX INFO: renamed from: M */
    public static final String f5105M = "CheckClientExistEx";

    /* JADX INFO: renamed from: N */
    public static final String f5106N = "CheckClientSignEx";

    /* JADX INFO: renamed from: O */
    public static final String f5107O = "GetInstalledAppEx";

    /* JADX INFO: renamed from: P */
    public static final String f5108P = "ParserTidClientKeyEx";

    /* JADX INFO: renamed from: Q */
    public static final String f5109Q = "PgApiInvoke";

    /* JADX INFO: renamed from: R */
    public static final String f5110R = "PgBindStarting";

    /* JADX INFO: renamed from: S */
    public static final String f5111S = "PgBinded";

    /* JADX INFO: renamed from: T */
    public static final String f5112T = "PgBindEnd";

    /* JADX INFO: renamed from: U */
    public static final String f5113U = "PgBindPay";

    /* JADX INFO: renamed from: V */
    public static final String f5114V = "PgReturn";

    /* JADX INFO: renamed from: W */
    public static final String f5115W = "PgReturnV";

    /* JADX INFO: renamed from: X */
    public static final String f5116X = "PgWltVer";

    /* JADX INFO: renamed from: Y */
    public static final String f5117Y = "PgOpenStarting";

    /* JADX INFO: renamed from: Z */
    public static final String f5118Z = "ErrIntentEx";

    /* JADX INFO: renamed from: a0 */
    public static final String f5119a0 = "ErrActNull";

    /* JADX INFO: renamed from: b0 */
    public static final String f5120b0 = "ErrActEx";

    /* JADX INFO: renamed from: c0 */
    public static final String f5121c0 = "ErrActNull2";

    /* JADX INFO: renamed from: d0 */
    public static final String f5122d0 = "ErrActEx2";

    /* JADX INFO: renamed from: e0 */
    public static final String f5123e0 = "ErrActNotCreated";

    /* JADX INFO: renamed from: f0 */
    public static final String f5124f0 = "GetInstalledAppEx";

    /* JADX INFO: renamed from: g0 */
    public static final String f5125g0 = "StartLaunchAppTransEx";

    /* JADX INFO: renamed from: h0 */
    public static final String f5126h0 = "CheckLaunchAppExistEx";

    /* JADX INFO: renamed from: i0 */
    public static final String f5127i0 = "LogBindCalledH5";

    /* JADX INFO: renamed from: j0 */
    public static final String f5128j0 = "LogCalledH5";

    /* JADX INFO: renamed from: k */
    public static final String f5129k = "net";

    /* JADX INFO: renamed from: k0 */
    public static final String f5130k0 = "LogHkLoginByIntent";

    /* JADX INFO: renamed from: l */
    public static final String f5131l = "biz";

    /* JADX INFO: renamed from: l0 */
    public static final String f5132l0 = "SchemePayWrongHashEx";

    /* JADX INFO: renamed from: m */
    public static final String f5133m = "cp";

    /* JADX INFO: renamed from: m0 */
    public static final String f5134m0 = "LogAppFetchConfigTimeout";

    /* JADX INFO: renamed from: n */
    public static final String f5135n = "auth";

    /* JADX INFO: renamed from: n0 */
    public static final String f5136n0 = "H5CbUrlEmpty";

    /* JADX INFO: renamed from: o */
    public static final String f5137o = "third";

    /* JADX INFO: renamed from: o0 */
    public static final String f5138o0 = "H5CbEx";

    /* JADX INFO: renamed from: p */
    public static final String f5139p = "wlt";

    /* JADX INFO: renamed from: p0 */
    public static final String f5140p0 = "StartActivityEx";

    /* JADX INFO: renamed from: q */
    public static final String f5141q = "FormatResultEx";

    /* JADX INFO: renamed from: q0 */
    public static final String f5142q0 = "JSONEx";

    /* JADX INFO: renamed from: r */
    public static final String f5143r = "GetApdidEx";

    /* JADX INFO: renamed from: r0 */
    public static final String f5144r0 = "ParseBundleSerializableError";

    /* JADX INFO: renamed from: s */
    public static final String f5145s = "GetApdidNull";

    /* JADX INFO: renamed from: s0 */
    public static final String f5146s0 = "ParseSchemeQueryError";

    /* JADX INFO: renamed from: t */
    public static final String f5147t = "GetApdidTimeout";

    /* JADX INFO: renamed from: t0 */
    public static final String f5148t0 = "TbChk";

    /* JADX INFO: renamed from: u */
    public static final String f5149u = "GetUtdidEx";

    /* JADX INFO: renamed from: u0 */
    public static final String f5150u0 = "TbStart";

    /* JADX INFO: renamed from: v */
    public static final String f5151v = "GetPackageInfoEx";

    /* JADX INFO: renamed from: v0 */
    public static final String f5152v0 = "TbCancel";

    /* JADX INFO: renamed from: w */
    public static final String f5153w = "NotIncludeSignatures";

    /* JADX INFO: renamed from: w0 */
    public static final String f5154w0 = "TbUnknown";

    /* JADX INFO: renamed from: x */
    public static final String f5155x = "GetPublicKeyFromSignEx";

    /* JADX INFO: renamed from: x0 */
    public static final String f5156x0 = "TbOk";

    /* JADX INFO: renamed from: y */
    public static final String f5157y = "webError";

    /* JADX INFO: renamed from: y0 */
    public static final String f5158y0 = "TbActFail";

    /* JADX INFO: renamed from: z */
    public static final String f5159z = "SSLError";

    /* JADX INFO: renamed from: z0 */
    public static final String f5160z0 = "partner";

    /* JADX INFO: renamed from: a */
    public String f5161a;

    /* JADX INFO: renamed from: b */
    public String f5162b;

    /* JADX INFO: renamed from: c */
    public String f5163c;

    /* JADX INFO: renamed from: d */
    public String f5164d;

    /* JADX INFO: renamed from: e */
    public String f5165e;

    /* JADX INFO: renamed from: f */
    public String f5166f;

    /* JADX INFO: renamed from: g */
    public String f5167g;

    /* JADX INFO: renamed from: h */
    public String f5168h = "";

    /* JADX INFO: renamed from: i */
    public String f5169i = "";

    /* JADX INFO: renamed from: j */
    public String f5170j;

    public C3719b(Context context, boolean z) {
        context = context != null ? context.getApplicationContext() : context;
        this.f5161a = m2626b();
        this.f5163c = m2623a(context);
        this.f5164d = m2622a(z ? 0L : C3718a.e.m2620a(context));
        this.f5165e = m2621a();
        this.f5166f = m2627b(context);
        this.f5167g = "-";
        this.f5170j = "-";
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m2631c(String str, String str2, String str3) {
        try {
            C3777e.m2959d(C3721a.f5176A, String.format("event %s %s %s", str, str2, str3));
            String str4 = "";
            if (!TextUtils.isEmpty(this.f5168h)) {
                str4 = "^";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str4);
            Object[] objArr = new Object[4];
            objArr[0] = TextUtils.isEmpty(str) ? "-" : m2630c(str);
            objArr[1] = m2630c(str2);
            objArr[2] = m2630c(str3);
            objArr[3] = m2630c(m2629c());
            sb.append(String.format("%s,%s,%s,-,-,-,-,-,-,-,-,-,-,%s", objArr));
            this.f5168h += sb.toString();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m2634d() {
        return TextUtils.isEmpty(this.f5169i);
    }

    /* JADX INFO: renamed from: e */
    public static String m2635e() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable unused) {
            return "12345678uuid";
        }
    }

    /* JADX INFO: renamed from: a */
    public void m2639a(String str, String str2, Throwable th) {
        m2633d(str, str2, m2625a(th));
    }

    /* JADX INFO: renamed from: b */
    public void m2641b(String str, String str2, String str3) {
        m2633d(str, str2, str3);
    }

    @SuppressLint({"SimpleDateFormat"})
    /* JADX INFO: renamed from: b */
    public static String m2626b() {
        return String.format("%s,%s", m2635e(), new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m2633d(String str, String str2, String str3) {
        try {
            C3777e.m2958c(C3721a.f5176A, String.format("err %s %s %s", str, str2, str3));
            String str4 = "";
            if (!TextUtils.isEmpty(this.f5169i)) {
                str4 = "^";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str4);
            Object[] objArr = new Object[4];
            objArr[0] = str;
            objArr[1] = str2;
            objArr[2] = TextUtils.isEmpty(str3) ? "-" : m2630c(str3);
            objArr[3] = m2630c(m2629c());
            sb.append(String.format("%s,%s,%s,%s", objArr));
            this.f5169i += sb.toString();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m2640a(String str, String str2, Throwable th, String str3) {
        m2633d(str, str2, str3 + ResponseProtocolType.COMMENT + m2625a(th));
    }

    /* JADX INFO: renamed from: b */
    public static String m2628b(String str) {
        String string;
        String strReplace;
        if (str == null) {
            str = "";
        }
        String[] strArrSplit = str.split("&");
        String strReplace2 = null;
        if (strArrSplit != null) {
            string = null;
            strReplace = null;
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split("=");
                if (strArrSplit2 != null && strArrSplit2.length == 2) {
                    if (strArrSplit2[0].equalsIgnoreCase(f5160z0)) {
                        strReplace2 = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase(f5090A0)) {
                        string = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase(f5092B0)) {
                        strReplace = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase(f5094C0)) {
                        try {
                            JSONObject jSONObject = new JSONObject(C3786n.m3043e(C3770a.m2886h(), strArrSplit2[1]));
                            if (TextUtils.isEmpty(string)) {
                                string = jSONObject.getString(f5090A0);
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (strArrSplit2[0].equalsIgnoreCase("app_id") && TextUtils.isEmpty(strReplace2)) {
                        strReplace2 = strArrSplit2[1];
                    }
                }
            }
        } else {
            string = null;
            strReplace = null;
        }
        return String.format("%s,%s,-,%s,-,-,-", m2630c(strReplace), m2630c(string), m2630c(strReplace2));
    }

    /* JADX INFO: renamed from: a */
    public void m2638a(String str, String str2, String str3) {
        m2631c("", str, str2 + "|" + str3);
    }

    /* JADX INFO: renamed from: a */
    public void m2637a(String str, String str2) {
        m2631c("", str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static String m2625a(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append(th.getClass().getName());
            stringBuffer.append(SymbolExpUtil.SYMBOL_COLON);
            stringBuffer.append(th.getMessage());
            stringBuffer.append(" 》 ");
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace != null) {
                int i = 0;
                for (StackTraceElement stackTraceElement : stackTrace) {
                    stringBuffer.append(stackTraceElement.toString());
                    stringBuffer.append(" 》 ");
                    i++;
                    if (i > 5) {
                        break;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m2632d(String str) {
        return TextUtils.isEmpty(str) ? "-" : str;
    }

    /* JADX INFO: renamed from: c */
    public static String m2629c() {
        return new SimpleDateFormat("HH:mm:ss:SSS", Locale.getDefault()).format(new Date());
    }

    /* JADX INFO: renamed from: c */
    public static String m2630c(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(SymbolExpUtil.SYMBOL_COMMA, "，").replace("^", "~").replace("#", "＃");
    }

    /* JADX INFO: renamed from: a */
    public String m2636a(String str) {
        String strM2628b = m2628b(str);
        this.f5162b = strM2628b;
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.f5161a, strM2628b, this.f5163c, this.f5164d, this.f5165e, this.f5166f, this.f5167g, m2632d(this.f5168h), m2632d(this.f5169i), this.f5170j);
    }

    /* JADX INFO: renamed from: a */
    public static String m2623a(Context context) {
        String packageName;
        String str = "-";
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                packageName = applicationContext.getPackageName();
                try {
                    PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(packageName, 64);
                    str = packageInfo.versionName + "|" + m2624a(packageInfo);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                packageName = "-";
            }
        } else {
            packageName = "-";
        }
        return String.format("%s,%s,-,-,-", m2630c(packageName), m2630c(str));
    }

    /* JADX INFO: renamed from: b */
    public static String m2627b(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", m2630c(C3775c.m2944c(context)), "android", m2630c(Build.VERSION.RELEASE), m2630c(Build.MODEL), "-", "0", m2630c(C3775c.m2945d(context).m2963b()), "gw", m2630c(C3789b.m3064b(null, context)));
    }

    /* JADX INFO: renamed from: a */
    public static String m2624a(PackageInfo packageInfo) {
        Signature[] signatureArr;
        String strM3009a;
        if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length == 0) {
            return "0";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                try {
                    strM3009a = C3786n.m3009a((C3770a) null, signature.toByteArray());
                } catch (Throwable unused) {
                }
                String strSubstring = TextUtils.isEmpty(strM3009a) ? "?" : C3786n.m3049g(strM3009a).substring(0, 8);
                sb.append("-");
                sb.append(strSubstring);
            }
            return sb.toString();
        } catch (Throwable unused2) {
            return "?";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2622a(long j) {
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,%s,-", m2630c("15.8.17"), m2630c("h.a.3.8.17"), "~" + j);
    }

    /* JADX INFO: renamed from: a */
    public static String m2621a() {
        return String.format("%s,%s,-,-,-", m2630c(C3772a.m2908a(C3771b.m2902d().m2906b()).m2922d()), m2630c(C3771b.m2902d().m2907c()));
    }
}
