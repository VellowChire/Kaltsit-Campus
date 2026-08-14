package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1346j0.C18091b;
import com.smartdigimkt.p1346j0.InterfaceC18093d;
import com.smartdigimkt.p1346j0.InterfaceC18094e;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.io.EOFException;

/* JADX INFO: renamed from: com.smartdigimkt.r0.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18546g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18093d[] f68431a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18094e f68432b;

    /* JADX INFO: renamed from: c */
    public InterfaceC18093d f68433c;

    public C18546g(InterfaceC18093d[] interfaceC18093dArr, InterfaceC18094e interfaceC18094e) {
        this.f68431a = interfaceC18093dArr;
        this.f68432b = interfaceC18094e;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC18093d m77534a(C18091b c18091b) throws C18557l0 {
        InterfaceC18093d interfaceC18093d = this.f68433c;
        if (interfaceC18093d != null) {
            return interfaceC18093d;
        }
        InterfaceC18093d[] interfaceC18093dArr = this.f68431a;
        int length = interfaceC18093dArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            InterfaceC18093d interfaceC18093d2 = interfaceC18093dArr[i];
            try {
                if (interfaceC18093d2.mo77191a(c18091b)) {
                    this.f68433c = interfaceC18093d2;
                    c18091b.f67117f = 0;
                    break;
                }
                continue;
            } catch (EOFException unused) {
            } catch (Throwable th) {
                c18091b.f67117f = 0;
                throw th;
            }
            c18091b.f67117f = 0;
            i++;
        }
        InterfaceC18093d interfaceC18093d3 = this.f68433c;
        if (interfaceC18093d3 != null) {
            interfaceC18093d3.mo77190a(this.f68432b);
            return this.f68433c;
        }
        StringBuilder sb = new StringBuilder("None of the available extractors (");
        InterfaceC18093d[] interfaceC18093dArr2 = this.f68431a;
        int i2 = AbstractC19100t.f70365a;
        StringBuilder sb2 = new StringBuilder();
        for (int i3 = 0; i3 < interfaceC18093dArr2.length; i3++) {
            sb2.append(interfaceC18093dArr2[i3].getClass().getSimpleName());
            if (i3 < interfaceC18093dArr2.length - 1) {
                sb2.append(", ");
            }
        }
        sb.append(sb2.toString());
        sb.append(") could read the stream.");
        throw new C18557l0(sb.toString());
    }
}
