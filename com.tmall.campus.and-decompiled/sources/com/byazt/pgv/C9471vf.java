package com.byazt.pgv;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p254ad.C6962t;
import com.byazt.p325di.C7515vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7876g;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p376ft.InterfaceC7878mj;
import com.byazt.p530mv.C8998vf;
import com.byazt.p616qu.C9669vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p728vu.C10364dt;
import com.byazt.p728vu.C10365t;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pgv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 866, 16})
public class C9471vf {

    /* JADX INFO: renamed from: vf */
    public static String f42215vf = "layerType";

    /* JADX INFO: renamed from: a */
    public String f42216a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC7877i f42217dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC7876g f42218i;

    /* JADX INFO: renamed from: t */
    public Context f42219t;

    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public C9471vf(String str) {
        this.f42216a = str;
        InterfaceC7878mj interfaceC7878mjM42104a = C8998vf.m42104a(str);
        this.f42217dt = interfaceC7878mjM42104a.mo34799a();
        this.f42218i = interfaceC7878mjM42104a.mo34802t();
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC7877i m45171a() {
        if (this.f42217dt == null) {
            this.f42217dt = C8998vf.m42104a(this.f42216a).mo34799a();
        }
        return this.f42217dt;
    }

    /* JADX INFO: renamed from: t */
    private InterfaceC7876g m45173t() {
        if (this.f42218i == null) {
            this.f42218i = C8998vf.m42104a(this.f42216a).mo34802t();
        }
        return this.f42218i;
    }

    /* JADX INFO: renamed from: vf */
    private static ContentResolver m45174vf(InterfaceC7877i interfaceC7877i) {
        try {
            if (interfaceC7877i.getContext() != null) {
                return interfaceC7877i.getContext().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45177vf(InterfaceC7877i interfaceC7877i, boolean z) {
        if (interfaceC7877i == null) {
            return;
        }
        try {
            ContentResolver contentResolverM45174vf = m45174vf(interfaceC7877i);
            if (contentResolverM45174vf != null) {
                contentResolverM45174vf.getType(m45175vf(Uri.parse(m45172a(interfaceC7877i) + "adLogStart?is_flush=" + z), interfaceC7877i));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45176vf(InterfaceC7873a interfaceC7873a, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7873a == null) {
            return;
        }
        try {
            ContentResolver contentResolverM45174vf = m45174vf(interfaceC7877i);
            if (contentResolverM45174vf != null) {
                contentResolverM45174vf.getType(m45175vf(Uri.parse(m45172a(interfaceC7877i) + "adLogDispatch?event=" + C10365t.m50614vf(interfaceC7873a.mo34758w())), interfaceC7877i));
            }
        } catch (Throwable th) {
            C6962t.m26526t("dispatch event Throwable:" + th.toString(), interfaceC7877i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45179vf(String str, List<String> list, boolean z, InterfaceC7877i interfaceC7877i, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(C10365t.m50614vf(it.next()));
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            String strM50614vf = C10365t.m50614vf(sb.toString());
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(strM50614vf) + "&replace=" + String.valueOf(z) + "&extraMate=" + C10365t.m50614vf(jSONObject.toString());
            ContentResolver contentResolverM45174vf = m45174vf(interfaceC7877i);
            if (contentResolverM45174vf != null) {
                contentResolverM45174vf.getType(m45175vf(Uri.parse(m45172a(interfaceC7877i) + "trackAdUrl" + str2), interfaceC7877i));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45178vf(String str, InterfaceC7877i interfaceC7877i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverM45174vf = m45174vf(interfaceC7877i);
            if (contentResolverM45174vf != null) {
                contentResolverM45174vf.getType(m45175vf(Uri.parse(m45172a(interfaceC7877i) + "trackAdFailed?did=" + String.valueOf(str)), interfaceC7877i));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m45172a(InterfaceC7877i interfaceC7877i) {
        String strM50612vf = C10364dt.m50612vf(interfaceC7877i);
        StringBuilder sb = new StringBuilder();
        sb.append(strM50612vf);
        sb.append("/");
        sb.append("csj_mediation".equals(interfaceC7877i.mo34788i()) ? "gromore_ad_log_event" : "ad_log_event");
        sb.append("/");
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public void m45181vf(Context context) {
        this.f42219t = context;
    }

    /* JADX INFO: renamed from: vf */
    public String m45180vf() {
        return "csj_mediation".equals(this.f42216a) ? "gromore_ad_log_event" : "ad_log_event";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public String getType(Uri uri) {
        int i;
        JSONObject jSONObject;
        m45171a();
        InterfaceC7876g interfaceC7876gM45173t = m45173t();
        if (interfaceC7876gM45173t == null) {
            C6962t.m26524dt("getType center is null", m45171a());
            return null;
        }
        String str = uri.getPath().split("/")[2];
        str.hashCode();
        switch (str) {
            case "trackAdFailed":
                C7515vf.m32144vf(m45171a()).mo32124vf(uri.getQueryParameter("did"));
                return null;
            case "adLogStart":
                m45171a();
                interfaceC7876gM45173t.mo34783vf(TextUtils.equals(uri.getQueryParameter("is_flush"), "true"));
                return null;
            case "adLogStop":
                m45171a();
                return null;
            case "adLogDispatch":
                m45171a();
                InterfaceC7873a interfaceC7873aM46212dt = C9669vf.m46212dt(C10365t.m50613a(uri.getQueryParameter("event")));
                if (interfaceC7873aM46212dt != null) {
                    interfaceC7876gM45173t.mo34782vf(interfaceC7873aM46212dt);
                }
                return null;
            case "trackAdUrl":
                try {
                    String queryParameter = uri.getQueryParameter("did");
                    boolean zBooleanValue = Boolean.valueOf(uri.getQueryParameter(AtomString.ATOM_EXT_replace)).booleanValue();
                    String queryParameter2 = uri.getQueryParameter("track");
                    try {
                        jSONObject = new JSONObject(C10365t.m50613a(uri.getQueryParameter("extraMate")));
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    String[] strArrSplit = C10365t.m50613a(queryParameter2).split(SymbolExpUtil.SYMBOL_COMMA);
                    if (strArrSplit.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : strArrSplit) {
                            String strM50613a = C10365t.m50613a(str2);
                            if (!TextUtils.isEmpty(strM50613a)) {
                                arrayList.add(strM50613a);
                            }
                        }
                        C7515vf.m32144vf(m45171a()).mo32125vf(queryParameter, arrayList, zBooleanValue, null, jSONObject);
                    }
                    break;
                } catch (Throwable unused2) {
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Uri m45175vf(Uri uri, InterfaceC7877i interfaceC7877i) {
        if (uri == null || interfaceC7877i == null) {
            return uri;
        }
        try {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.appendQueryParameter(f42215vf, String.valueOf(interfaceC7877i.mo34789ju()));
            return builderBuildUpon.build();
        } catch (Throwable unused) {
            return uri;
        }
    }
}
