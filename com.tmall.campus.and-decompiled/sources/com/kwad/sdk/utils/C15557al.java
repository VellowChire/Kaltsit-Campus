package com.kwad.sdk.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.kwad.sdk.utils.al */
/* JADX INFO: loaded from: classes5.dex */
public final class C15557al {
    /* JADX INFO: renamed from: d */
    public static String m70963d(@Nullable Context context, String str, boolean z) {
        return str.replace("__TS__", String.valueOf(C15596bv.m71269C(context, z)));
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static String m70961a(String str, a aVar) {
        return (TextUtils.isEmpty(str) || aVar == null) ? str : str.replace("__WIDTH__", m70964fX(aVar.getWidth())).replace("__HEIGHT__", m70964fX(aVar.getHeight())).replace("__DOWN_X__", m70964fX(aVar.m70966VE())).replace("__DOWN_Y__", m70964fX(aVar.m70967VF())).replace("__UP_X__", m70964fX(aVar.m70968VG())).replace("__UP_Y__", m70964fX(aVar.m70969VH()));
    }

    /* JADX INFO: renamed from: av */
    public static String m70962av(Context context, String str) {
        return TextUtils.isEmpty(str) ? str : str.replace("__SCREEN_WIDTH__", String.valueOf(C15626n.getScreenWidth(context))).replace("__SCREEN_HEIGHT__", String.valueOf(C15626n.getScreenHeight(context))).replace("__DEVICE_WIDTH__", String.valueOf(C15626n.m71403dd(context))).replace("__DEVICE_HEIGHT__", String.valueOf(C15626n.m71404de(context)));
    }

    /* JADX INFO: renamed from: fX */
    private static String m70964fX(int i) {
        return i >= 0 ? String.valueOf(i) : "-999";
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.al$a */
    public static class a {
        private int bpw;
        private int bpx;
        private int bpy;
        private int bpz;
        private int mHeight;
        private int mWidth;

        public a() {
            this.mWidth = -1;
            this.mHeight = -1;
            this.bpw = -1;
            this.bpx = -1;
            this.bpy = -1;
            this.bpz = -1;
        }

        public a(int i, int i2) {
            this.bpw = -1;
            this.bpx = -1;
            this.bpy = -1;
            this.bpz = -1;
            this.mWidth = i;
            this.mHeight = i2;
        }

        /* JADX INFO: renamed from: j */
        public final void m70970j(float f, float f2) {
            this.bpw = (int) f;
            this.bpx = (int) f2;
        }

        /* JADX INFO: renamed from: k */
        public final void m70971k(float f, float f2) {
            this.bpy = (int) f;
            this.bpz = (int) f2;
        }

        /* JADX INFO: renamed from: H */
        public final void m70965H(int i, int i2) {
            this.mWidth = i;
            this.mHeight = i2;
        }

        public final int getWidth() {
            return this.mWidth;
        }

        public final int getHeight() {
            return this.mHeight;
        }

        /* JADX INFO: renamed from: VE */
        public final int m70966VE() {
            return this.bpw;
        }

        /* JADX INFO: renamed from: VF */
        public final int m70967VF() {
            return this.bpx;
        }

        /* JADX INFO: renamed from: VG */
        public final int m70968VG() {
            return this.bpy;
        }

        /* JADX INFO: renamed from: VH */
        public final int m70969VH() {
            return this.bpz;
        }

        public final String toString() {
            return "TouchCoords{mWidth=" + this.mWidth + ", mHeight=" + this.mHeight + ", mDownX=" + this.bpw + ", mDownY=" + this.bpx + ", mUpX=" + this.bpy + ", mUpY=" + this.bpz + DinamicTokenizer.TokenRBR;
        }
    }
}
