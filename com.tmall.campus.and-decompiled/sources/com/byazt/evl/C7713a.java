package com.byazt.evl;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.Result;
import com.bykv.p828vk.openvk.api.proto.ValueSet;

/* JADX INFO: renamed from: com.byazt.evl.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 299, 63})
public class C7713a {

    /* JADX INFO: renamed from: vf */
    public boolean f32893vf = false;

    /* JADX INFO: renamed from: a */
    public int f32890a = -1;

    /* JADX INFO: renamed from: t */
    public String f32892t = null;

    /* JADX INFO: renamed from: dt */
    public ValueSet f32891dt = null;

    private C7713a() {
    }

    /* JADX INFO: renamed from: vf */
    public static final C7713a m33652vf() {
        return new C7713a();
    }

    /* JADX INFO: renamed from: vf */
    public C7713a m33657vf(boolean z) {
        this.f32893vf = z;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7713a m33654vf(int i) {
        this.f32890a = i;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7713a m33656vf(String str) {
        this.f32892t = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7713a m33655vf(ValueSet valueSet) {
        this.f32891dt = valueSet;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public Result m33653a() {
        boolean z = this.f32893vf;
        int i = this.f32890a;
        String str = this.f32892t;
        ValueSet valueSetM33661a = this.f32891dt;
        if (valueSetM33661a == null) {
            valueSetM33661a = C7714t.m33658vf().m33661a();
        }
        return new vf(z, i, str, valueSetM33661a);
    }

    /* JADX INFO: renamed from: com.byazt.evl.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 299, 108})
    public static final class vf implements Result {

        /* JADX INFO: renamed from: a */
        public final int f32894a;

        /* JADX INFO: renamed from: dt */
        public final ValueSet f32895dt;

        /* JADX INFO: renamed from: t */
        public final String f32896t;

        /* JADX INFO: renamed from: vf */
        public final boolean f32897vf;

        private vf(boolean z, int i, String str, ValueSet valueSet) {
            this.f32897vf = z;
            this.f32894a = i;
            this.f32896t = str;
            this.f32895dt = valueSet;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.Result
        public boolean isSuccess() {
            return this.f32897vf;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.Result
        public int code() {
            return this.f32894a;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.Result
        public String message() {
            return this.f32896t;
        }

        @Override // com.bykv.p828vk.openvk.api.proto.Result
        public ValueSet values() {
            return this.f32895dt;
        }
    }
}
