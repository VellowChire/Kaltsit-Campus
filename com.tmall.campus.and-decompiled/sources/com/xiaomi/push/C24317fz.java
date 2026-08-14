package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.xiaomi.push.fz */
/* JADX INFO: loaded from: classes8.dex */
public class C24317fz implements InterfaceC24322gd {

    /* JADX INFO: renamed from: a */
    public String f76722a;

    /* JADX INFO: renamed from: a */
    public List<C24317fz> f76723a;

    /* JADX INFO: renamed from: a */
    public String[] f76724a;

    /* JADX INFO: renamed from: b */
    public String f76725b;

    /* JADX INFO: renamed from: b */
    public String[] f76726b;

    /* JADX INFO: renamed from: c */
    public String f76727c;

    public C24317fz(String str, String str2, String[] strArr, String[] strArr2) {
        this.f76723a = null;
        this.f76722a = str;
        this.f76725b = str2;
        this.f76724a = strArr;
        this.f76726b = strArr2;
    }

    public C24317fz(String str, String str2, String[] strArr, String[] strArr2, String str3, List<C24317fz> list) {
        this.f76722a = str;
        this.f76725b = str2;
        this.f76724a = strArr;
        this.f76726b = strArr2;
        this.f76727c = str3;
        this.f76723a = list;
    }

    /* JADX INFO: renamed from: a */
    public static C24317fz m84948a(Bundle bundle) {
        ArrayList arrayList;
        String string = bundle.getString("ext_ele_name");
        String string2 = bundle.getString("ext_ns");
        String string3 = bundle.getString("ext_text");
        Bundle bundle2 = bundle.getBundle("attributes");
        Set<String> setKeySet = bundle2.keySet();
        String[] strArr = new String[setKeySet.size()];
        String[] strArr2 = new String[setKeySet.size()];
        int i = 0;
        for (String str : setKeySet) {
            strArr[i] = str;
            strArr2[i] = bundle2.getString(str);
            i++;
        }
        if (bundle.containsKey("children")) {
            Parcelable[] parcelableArray = bundle.getParcelableArray("children");
            ArrayList arrayList2 = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList2.add(m84948a((Bundle) parcelable));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new C24317fz(string, string2, strArr, strArr2, string3, arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable[] m84949a(List<C24317fz> list) {
        return m84950a((C24317fz[]) list.toArray(new C24317fz[list.size()]));
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable[] m84950a(C24317fz[] c24317fzArr) {
        if (c24317fzArr == null) {
            return null;
        }
        Parcelable[] parcelableArr = new Parcelable[c24317fzArr.length];
        for (int i = 0; i < c24317fzArr.length; i++) {
            parcelableArr[i] = c24317fzArr[i].m84952a();
        }
        return parcelableArr;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m84951a() {
        Bundle bundle = new Bundle();
        bundle.putString("ext_ele_name", this.f76722a);
        bundle.putString("ext_ns", this.f76725b);
        bundle.putString("ext_text", this.f76727c);
        Bundle bundle2 = new Bundle();
        String[] strArr = this.f76724a;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.f76724a;
                if (i >= strArr2.length) {
                    break;
                }
                bundle2.putString(strArr2[i], this.f76726b[i]);
                i++;
            }
        }
        bundle.putBundle("attributes", bundle2);
        List<C24317fz> list = this.f76723a;
        if (list != null && list.size() > 0) {
            bundle.putParcelableArray("children", m84949a(this.f76723a));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public Parcelable m84952a() {
        return m84951a();
    }

    /* JADX INFO: renamed from: a */
    public String m84953a() {
        return this.f76722a;
    }

    /* JADX INFO: renamed from: a */
    public String m84954a(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        if (this.f76724a == null) {
            return null;
        }
        int i = 0;
        while (true) {
            String[] strArr = this.f76724a;
            if (i >= strArr.length) {
                return null;
            }
            if (str.equals(strArr[i])) {
                return this.f76726b[i];
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84955a(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = C24332gn.m85050a(str);
        }
        this.f76727c = str;
    }

    /* JADX INFO: renamed from: b */
    public String m84956b() {
        return this.f76725b;
    }

    /* JADX INFO: renamed from: c */
    public String m84957c() {
        return !TextUtils.isEmpty(this.f76727c) ? C24332gn.m85053b(this.f76727c) : this.f76727c;
    }

    @Override // com.xiaomi.push.InterfaceC24322gd
    /* JADX INFO: renamed from: d */
    public String mo84958d() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.f76722a);
        if (!TextUtils.isEmpty(this.f76725b)) {
            sb.append(TextNode.PADDING_TEXT);
            sb.append("xmlns=");
            sb.append("\"");
            sb.append(this.f76725b);
            sb.append("\"");
        }
        String[] strArr = this.f76724a;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < this.f76724a.length; i++) {
                if (!TextUtils.isEmpty(this.f76726b[i])) {
                    sb.append(TextNode.PADDING_TEXT);
                    sb.append(this.f76724a[i]);
                    sb.append("=\"");
                    sb.append(C24332gn.m85050a(this.f76726b[i]));
                    sb.append("\"");
                }
            }
        }
        if (TextUtils.isEmpty(this.f76727c)) {
            List<C24317fz> list = this.f76723a;
            if (list == null || list.size() <= 0) {
                sb.append("/>");
                return sb.toString();
            }
            sb.append(">");
            Iterator<C24317fz> it = this.f76723a.iterator();
            while (it.hasNext()) {
                sb.append(it.next().mo84958d());
            }
        } else {
            sb.append(">");
            sb.append(this.f76727c);
        }
        sb.append("</");
        sb.append(this.f76722a);
        sb.append(">");
        return sb.toString();
    }

    public String toString() {
        return mo84958d();
    }
}
