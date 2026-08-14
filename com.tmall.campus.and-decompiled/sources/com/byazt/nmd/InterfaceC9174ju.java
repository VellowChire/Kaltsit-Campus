package com.byazt.nmd;

import com.byazt.p492kw.InterfaceC8738i;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.nmd.ju */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9174ju {

    /* JADX INFO: renamed from: vf */
    public static final InterfaceC9174ju f40733vf = new InterfaceC9174ju() { // from class: com.byazt.nmd.ju.1
        @Override // com.byazt.nmd.InterfaceC9174ju
        /* JADX INFO: renamed from: vf */
        public boolean mo43178vf(int i, List<C9178t> list) {
            return true;
        }

        @Override // com.byazt.nmd.InterfaceC9174ju
        /* JADX INFO: renamed from: vf */
        public boolean mo43179vf(int i, List<C9178t> list, boolean z) {
            return true;
        }

        @Override // com.byazt.nmd.InterfaceC9174ju
        /* JADX INFO: renamed from: vf */
        public boolean mo43177vf(int i, InterfaceC8738i interfaceC8738i, int i2, boolean z) throws IOException {
            interfaceC8738i.mo40570y(i2);
            return true;
        }
    };

    /* JADX INFO: renamed from: vf */
    boolean mo43177vf(int i, InterfaceC8738i interfaceC8738i, int i2, boolean z) throws IOException;

    /* JADX INFO: renamed from: vf */
    boolean mo43178vf(int i, List<C9178t> list);

    /* JADX INFO: renamed from: vf */
    boolean mo43179vf(int i, List<C9178t> list, boolean z);
}
