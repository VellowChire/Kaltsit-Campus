package com.byazt.ezd;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.kmn.C8661a;
import com.byazt.p593ps.C9519a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10778c;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ezd.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT, 16})
public class C7727vf {

    /* JADX INFO: renamed from: com.byazt.ezd.vf$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo33757vf(int i, String str, Throwable th);

        /* JADX INFO: renamed from: vf */
        void mo33758vf(InterfaceC10800qa interfaceC10800qa, C7726a c7726a);
    }

    /* JADX INFO: renamed from: com.byazt.ezd.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT, 303})
    public static class vf implements a {
        @Override // com.byazt.ezd.C7727vf.a
        /* JADX INFO: renamed from: vf */
        public void mo33757vf(int i, String str, Throwable th) {
        }

        @Override // com.byazt.ezd.C7727vf.a
        /* JADX INFO: renamed from: vf */
        public void mo33758vf(InterfaceC10800qa interfaceC10800qa, C7726a c7726a) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void mo33750vf() {
    }

    /* JADX INFO: renamed from: vf */
    public void m33754vf(C9519a c9519a, a aVar, int i, int i2, String str) {
        m33752vf(c9519a, aVar, i, i2, ImageView.ScaleType.CENTER_INSIDE, str);
    }

    /* JADX INFO: renamed from: vf */
    public void m33755vf(C9519a c9519a, a aVar, int i, int i2, String str, int i3, InterfaceC10778c interfaceC10778c, boolean z) {
        m33753vf(c9519a, aVar, i, i2, ImageView.ScaleType.CENTER_INSIDE, str, i3, interfaceC10778c, z);
    }

    /* JADX INFO: renamed from: vf */
    public void m33752vf(C9519a c9519a, final a aVar, int i, int i2, ImageView.ScaleType scaleType, String str) {
        C8661a.m40084vf(c9519a.f42750vf).key(c9519a.f42749a).width(i).height(i2).cacheDir(str).config(Bitmap.Config.RGB_565).scaleType(scaleType).requestTime(!TextUtils.isEmpty(str)).mo35634to(new InterfaceC10782e() { // from class: com.byazt.ezd.vf.1
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                C7727vf.this.mo33756vf(interfaceC10800qa, aVar);
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i3, String str2, Throwable th) {
                C7727vf.this.m33751vf(i3, str2, th, aVar);
            }
        });
        mo33750vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m33753vf(C9519a c9519a, final a aVar, int i, int i2, ImageView.ScaleType scaleType, String str, int i3, InterfaceC10778c interfaceC10778c, boolean z) {
        C8661a.m40084vf(c9519a.f42750vf).key(c9519a.f42749a).width(i).height(i2).cacheDir(str).config(Bitmap.Config.RGB_565).scaleType(scaleType).loadSetp(interfaceC10778c).headers(z).requestTime(!TextUtils.isEmpty(str)).mo35635to(new InterfaceC10782e() { // from class: com.byazt.ezd.vf.2
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                C7727vf.this.mo33756vf(interfaceC10800qa, aVar);
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i4, String str2, Throwable th) {
                C7727vf.this.m33751vf(i4, str2, th, aVar);
            }
        }, i3);
        mo33750vf();
    }

    /* JADX INFO: renamed from: vf */
    public void mo33756vf(InterfaceC10800qa interfaceC10800qa, a aVar) {
        if (aVar != null) {
            Object result = interfaceC10800qa.getResult();
            int iM33749vf = m33749vf(interfaceC10800qa);
            if (result instanceof byte[]) {
                aVar.mo33758vf(interfaceC10800qa, new C7726a((byte[]) result, iM33749vf));
            } else if (result instanceof Bitmap) {
                aVar.mo33758vf(interfaceC10800qa, new C7726a((Bitmap) result, iM33749vf));
            } else {
                aVar.mo33757vf(0, "not bitmap or gif result!", null);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private int m33749vf(InterfaceC10800qa interfaceC10800qa) {
        Map<String, String> headers = interfaceC10800qa.getHeaders();
        if (headers == null) {
            return 0;
        }
        try {
            String str = headers.get("image_size");
            if (str == null || !(str instanceof String)) {
                return 0;
            }
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m33751vf(int i, String str, Throwable th, a aVar) {
        if (aVar != null) {
            aVar.mo33757vf(i, str, th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static vf m33748a() {
        return new vf();
    }
}
