package com.p1574uc.webview.export.devtools;

import android.util.SparseArray;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Api;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class InfoSource implements IExtender {
    private Map<String, InfoSource> mChildren;
    private final String mDesc;
    protected Observer mObserver;
    private final String mUUID;

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface Observer {
        void onMessage(String str, String str2, String str3);
    }

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public boolean setValue(String str, String str2, String str3) {
        return false;
    }

    public final int hashCode() {
        return this.mUUID.hashCode();
    }

    public final String uuid() {
        return this.mUUID;
    }

    public final String desc() {
        return this.mDesc;
    }

    public final void setObserver(Observer observer) {
        synchronized (locker()) {
            try {
                this.mObserver = observer;
                Map<String, InfoSource> map = this.mChildren;
                if (map != null && !map.isEmpty()) {
                    Iterator<String> it = this.mChildren.keySet().iterator();
                    while (it.hasNext()) {
                        this.mChildren.get(it.next()).setObserver(observer);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void addChild(InfoSource infoSource) {
        synchronized (locker()) {
            try {
                if (this.mChildren == null) {
                    this.mChildren = new HashMap();
                }
                this.mChildren.put(infoSource.mUUID, infoSource);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Map<String, InfoSource> getChildren() {
        HashMap map;
        synchronized (locker()) {
            try {
                Map<String, InfoSource> map2 = this.mChildren;
                if (map2 == null || map2.isEmpty()) {
                    map = null;
                } else {
                    map = new HashMap(this.mChildren.size());
                    for (String str : this.mChildren.keySet()) {
                        map.put(str, this.mChildren.get(str));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    public final String getValue(String str) {
        if (!this.mUUID.equals(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        appendToJson(sb);
        synchronized (locker()) {
            try {
                Map<String, InfoSource> map = this.mChildren;
                if (map != null && !map.isEmpty()) {
                    sb.setLength(sb.length() - 1);
                    sb.append("\"children\": [");
                    Iterator<String> it = this.mChildren.keySet().iterator();
                    while (it.hasNext()) {
                        InfoSource infoSource = this.mChildren.get(it.next());
                        sb.append(infoSource.getValue(infoSource.mUUID));
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    }
                    sb.setLength(sb.length() - 1);
                    sb.append("],");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sb.setLength(sb.length() - 1);
        sb.append(C3781i.f5608d);
        return sb.toString();
    }

    public InfoSource(String str, String str2) {
        this.mUUID = str;
        this.mDesc = str2;
    }

    public StringBuilder appendToJson(StringBuilder sb) {
        C23720a.m81707a(sb, AlipayConstant.SSO_ALIPAY_UUID_KEY, this.mUUID);
        C23720a.m81707a(sb, "desc", this.mDesc);
        return sb;
    }

    private final Object locker() {
        return this.mUUID;
    }

    /* JADX INFO: renamed from: com.uc.webview.export.devtools.InfoSource$a */
    /* JADX INFO: compiled from: U4Source */
    public static class C23720a {

        /* JADX INFO: renamed from: com.uc.webview.export.devtools.InfoSource$a$a */
        /* JADX INFO: compiled from: U4Source */
        public static class a {

            /* JADX INFO: renamed from: a */
            private static SparseArray<String> f74196a;

            static {
                SparseArray<String> sparseArray = new SparseArray<>(10);
                f74196a = sparseArray;
                sparseArray.append(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, "&#x7B;");
                f74196a.append(125, "&#x7D;");
                f74196a.append(38, "&amp;");
                f74196a.append(39, "&#x27;");
                f74196a.append(34, "&quot;");
                f74196a.append(92, "&#x5C;");
            }
        }

        /* JADX INFO: renamed from: a */
        public static String m81706a(String str) {
            StringBuilder sb = new StringBuilder(str.length() * 2);
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                String str2 = (String) a.f74196a.get(cCharAt);
                if (str2 != null) {
                    sb.append(str2);
                } else {
                    sb.append(cCharAt);
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static <T> String m81705a(T t) {
            String strValueOf;
            if (t == 0) {
                return "\"\"";
            }
            if (t instanceof String) {
                strValueOf = (String) t;
            } else {
                strValueOf = String.valueOf(t);
            }
            return "\"" + m81706a(strValueOf) + "\"";
        }

        /* JADX INFO: renamed from: a */
        public static <T> StringBuilder m81707a(StringBuilder sb, String str, T t) {
            sb.append(m81705a(str));
            sb.append(':');
            sb.append(m81705a(t));
            sb.append(DinamicTokenizer.TokenCMA);
            return sb;
        }
    }

    public static final <T> StringBuilder appendToJson(StringBuilder sb, T t) {
        sb.append(C23720a.m81705a(t));
        sb.append(DinamicTokenizer.TokenCMA);
        return sb;
    }

    public static final <T> StringBuilder appendToJson(StringBuilder sb, String str, T t) {
        return C23720a.m81707a(sb, str, t);
    }

    public static final <T> StringBuilder appendToJson(StringBuilder sb, String str, T[] tArr) {
        sb.append(C23720a.m81705a(str));
        sb.append(":[");
        if (tArr != null && tArr.length > 0) {
            for (T t : tArr) {
                sb.append(C23720a.m81705a(t));
                sb.append(DinamicTokenizer.TokenCMA);
            }
            sb.setLength(sb.length() - 1);
        }
        sb.append("],");
        return sb;
    }

    public static final String htmlEncode(String str) {
        return C23720a.m81706a(str);
    }
}
