package com.beizi.fusion;

import android.text.TextUtils;
import com.beizi.fusion.C6214g2;
import com.beizi.fusion.InterfaceC6336kd;
import java.util.Iterator;
import java.util.LinkedList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.beizi.fusion.fh */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6201fh implements InterfaceC6336kd {

    /* JADX INFO: renamed from: a */
    private C6214g2.a f23995a;

    /* JADX INFO: renamed from: b */
    private C6214g2 f23996b;

    @Override // com.beizi.fusion.InterfaceC6336kd
    /* JADX INFO: renamed from: a */
    public String mo21201a(String str, String str2, InterfaceC6336kd.a aVar, boolean z) {
        byte[] bArrMo21203a = mo21203a(str.getBytes(), str2, aVar, z);
        if (bArrMo21203a != null) {
            return new String(bArrMo21203a);
        }
        if (z) {
            return str;
        }
        return null;
    }

    @Override // com.beizi.fusion.InterfaceC6336kd
    /* JADX INFO: renamed from: b */
    public String mo21204b(String str, String str2, InterfaceC6336kd.a aVar, boolean z) {
        byte[] bArrMo21205b = mo21205b(str.getBytes(), str2, aVar, z);
        if (bArrMo21205b != null) {
            return new String(bArrMo21205b);
        }
        if (z) {
            return str;
        }
        return null;
    }

    @Override // com.beizi.fusion.InterfaceC6336kd
    /* JADX INFO: renamed from: a */
    public byte[] mo21203a(byte[] bArr, String str, InterfaceC6336kd.a aVar, boolean z) {
        LinkedList linkedList = new LinkedList();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(SymbolExpUtil.SYMBOL_COMMA)) {
                if (!linkedList.contains(str2)) {
                    linkedList.addFirst(str2);
                    if (aVar == InterfaceC6336kd.a.STEP_BY_STEP) {
                        linkedList.addFirst("-999");
                    }
                }
            }
        }
        if (aVar == InterfaceC6336kd.a.AS_LAST_OR_FIRST) {
            linkedList.addFirst("-999");
        }
        return m21199a(bArr, linkedList);
    }

    @Override // com.beizi.fusion.InterfaceC6336kd
    /* JADX INFO: renamed from: b */
    public byte[] mo21205b(byte[] bArr, String str, InterfaceC6336kd.a aVar, boolean z) {
        try {
            LinkedList linkedList = new LinkedList();
            if (!TextUtils.isEmpty(str)) {
                for (String str2 : str.split(SymbolExpUtil.SYMBOL_COMMA)) {
                    String strTrim = str2.trim();
                    if (!linkedList.contains(strTrim)) {
                        linkedList.addLast(strTrim);
                        if (aVar == InterfaceC6336kd.a.STEP_BY_STEP) {
                            linkedList.addLast("-999");
                        }
                    }
                }
            }
            if (aVar == InterfaceC6336kd.a.AS_LAST_OR_FIRST) {
                linkedList.addLast("-999");
            }
            return m21200b(bArr, linkedList);
        } catch (Throwable th) {
            AbstractC6556rm.m24193a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private byte[] m21199a(byte[] bArr, LinkedList linkedList) {
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            InterfaceC6461oa interfaceC6461oaM21198a = m21198a((String) it.next());
            if (interfaceC6461oaM21198a != null) {
                if (bArr == null) {
                    break;
                }
                bArr = interfaceC6461oaM21198a.mo21303a(bArr);
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    private byte[] m21200b(byte[] bArr, LinkedList linkedList) {
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            InterfaceC6461oa interfaceC6461oaM21198a = m21198a((String) it.next());
            if (interfaceC6461oaM21198a != null) {
                if (bArr == null) {
                    break;
                }
                bArr = interfaceC6461oaM21198a.mo21304b(bArr);
            }
        }
        return bArr;
    }

    @Override // com.beizi.fusion.InterfaceC6336kd
    /* JADX INFO: renamed from: a */
    public void mo21202a(C6214g2.a aVar) {
        this.f23995a = aVar;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC6461oa m21198a(String str) {
        if ("1001".equals(str)) {
            if (this.f23996b == null) {
                this.f23996b = new C6214g2(this.f23995a);
            }
            return this.f23996b;
        }
        if ("101".equals(str)) {
            return C6626u8.m24722a();
        }
        if ("-999".equals(str)) {
            return C6215g3.m21305a();
        }
        return null;
    }
}
