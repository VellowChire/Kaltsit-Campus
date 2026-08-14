package com.byazt.pgv;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p254ad.C6962t;
import com.byazt.p325di.C7515vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7876g;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p530mv.C8998vf;
import com.byazt.p530mv.InterfaceC8997t;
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

/* JADX INFO: renamed from: com.byazt.pgv.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 866, 63})
public class C9470a {

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8997t f42211vf;

    /* JADX INFO: renamed from: a */
    public String f42212a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC7876g f42213dt;

    /* JADX INFO: renamed from: t */
    public InterfaceC7877i f42214t;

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

    /* JADX INFO: renamed from: vf */
    private InterfaceC7877i m45165vf() {
        if (this.f42214t == null) {
            this.f42214t = C8998vf.m42104a(this.f42212a).mo34799a();
        }
        return this.f42214t;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC7876g m45163a() {
        if (this.f42213dt == null) {
            this.f42213dt = C8998vf.m42104a(this.f42212a).mo34802t();
        }
        return this.f42213dt;
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8997t m45166vf(InterfaceC7877i interfaceC7877i) {
        try {
            if (f42211vf == null) {
                f42211vf = interfaceC7877i.mo34785dt().mo34779z();
            }
        } catch (Exception unused) {
        }
        return f42211vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m45168vf(InterfaceC7877i interfaceC7877i, boolean z) {
        if (interfaceC7877i == null) {
            return;
        }
        try {
            InterfaceC8997t interfaceC8997tM45166vf = m45166vf(interfaceC7877i);
            if (interfaceC8997tM45166vf != null) {
                interfaceC8997tM45166vf.getType(Uri.parse(m45164a(interfaceC7877i) + "adLogStart?is_flush=" + z));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45167vf(InterfaceC7873a interfaceC7873a, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7873a == null || interfaceC7877i == null) {
            return;
        }
        try {
            InterfaceC8997t interfaceC8997tM45166vf = m45166vf(interfaceC7877i);
            if (interfaceC8997tM45166vf != null) {
                interfaceC8997tM45166vf.getType(Uri.parse(m45164a(interfaceC7877i) + "adLogDispatch?event=" + C10365t.m50614vf(interfaceC7873a.mo34758w())));
            }
        } catch (Throwable th) {
            C6962t.m26526t("dispatch event Throwable:" + th.toString(), interfaceC7877i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45170vf(String str, List<String> list, boolean z, InterfaceC7877i interfaceC7877i) {
        if (list == null || list.isEmpty() || interfaceC7877i == null) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(C10365t.m50614vf(it.next()));
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(C10365t.m50614vf(sb.toString())) + "&replace=" + String.valueOf(z);
            InterfaceC8997t interfaceC8997tM45166vf = m45166vf(interfaceC7877i);
            if (interfaceC8997tM45166vf != null) {
                interfaceC8997tM45166vf.getType(Uri.parse(m45164a(interfaceC7877i) + "trackAdUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45169vf(String str, InterfaceC7877i interfaceC7877i) {
        if (TextUtils.isEmpty(str) || interfaceC7877i == null) {
            return;
        }
        try {
            InterfaceC8997t interfaceC8997tM45166vf = m45166vf(interfaceC7877i);
            if (interfaceC8997tM45166vf != null) {
                interfaceC8997tM45166vf.getType(Uri.parse(m45164a(interfaceC7877i) + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m45164a(InterfaceC7877i interfaceC7877i) {
        return C10364dt.m50612vf(interfaceC7877i) + "/ad_log_event/";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public String getType(Uri uri) {
        int i;
        InterfaceC7873a interfaceC7873aM46212dt;
        m45165vf();
        InterfaceC7876g interfaceC7876gM45163a = m45163a();
        if (interfaceC7876gM45163a == null) {
            return null;
        }
        String str = uri.getPath().split("/")[2];
        str.hashCode();
        switch (str) {
            case "trackAdFailed":
                C7515vf.m32144vf(m45165vf()).mo32124vf(uri.getQueryParameter("did"));
                return null;
            case "adLogStart":
                m45165vf();
                interfaceC7876gM45163a.mo34783vf(TextUtils.equals(uri.getQueryParameter("is_flush"), "true"));
                return null;
            case "adLogStop":
                m45165vf();
                return null;
            case "adLogDispatch":
                m45165vf();
                String queryParameter = uri.getQueryParameter("event");
                if (!TextUtils.isEmpty(queryParameter) && (interfaceC7873aM46212dt = C9669vf.m46212dt(C10365t.m50613a(queryParameter))) != null) {
                    m45163a().mo34782vf(interfaceC7873aM46212dt);
                }
                return null;
            case "trackAdUrl":
                m45165vf();
                try {
                    String queryParameter2 = uri.getQueryParameter("did");
                    boolean zBooleanValue = Boolean.valueOf(uri.getQueryParameter(AtomString.ATOM_EXT_replace)).booleanValue();
                    String[] strArrSplit = C10365t.m50613a(uri.getQueryParameter("track")).split(SymbolExpUtil.SYMBOL_COMMA);
                    if (strArrSplit.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : strArrSplit) {
                            String strM50613a = C10365t.m50613a(str2);
                            if (!TextUtils.isEmpty(strM50613a)) {
                                arrayList.add(strM50613a);
                            }
                        }
                        C7515vf.m32144vf(m45165vf()).mo32125vf(queryParameter2, arrayList, zBooleanValue, null, new JSONObject());
                    }
                    break;
                } catch (Throwable unused) {
                }
                return null;
            default:
                return null;
        }
    }
}
