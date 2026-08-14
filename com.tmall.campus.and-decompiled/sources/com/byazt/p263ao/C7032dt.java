package com.byazt.p263ao;

import androidx.core.view.PointerIconCompat;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.Result;
import com.bykv.p828vk.openvk.api.proto.ValueSet;

/* JADX INFO: renamed from: com.byazt.ao.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW, 71})
public class C7032dt implements Result {

    /* JADX INFO: renamed from: vf */
    public String f28540vf;

    @Override // com.bykv.p828vk.openvk.api.proto.Result
    public int code() {
        return 0;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Result
    public boolean isSuccess() {
        return false;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Result
    public ValueSet values() {
        return null;
    }

    public C7032dt(String str) {
        this.f28540vf = str;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Result
    public String message() {
        return this.f28540vf;
    }
}
