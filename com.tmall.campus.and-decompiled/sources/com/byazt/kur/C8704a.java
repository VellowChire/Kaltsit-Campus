package com.byazt.kur;

import android.app.Dialog;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ListView;
import com.byazt.p505ln.C8826qa;
import com.byazt.p568on.C9321a;
import com.byazt.p568on.C9322t;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Field;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.kur.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_EXPECT_BITRATE, 63})
public class C8704a {

    /* JADX INFO: renamed from: a */
    public vf f38588a;

    /* JADX INFO: renamed from: vf */
    public final C9321a f38589vf;

    /* JADX INFO: renamed from: com.byazt.kur.a$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo37176vf(C9907w c9907w);
    }

    public C8704a(C9321a c9321a) {
        this.f38589vf = c9321a;
    }

    /* JADX INFO: renamed from: vf */
    public void m40350vf(C9907w c9907w) {
        if (this.f38589vf != null && c9907w != null) {
            C8707vf.m40353vf().mo34862vf(this.f38589vf, c9907w);
        }
        vf vfVar = this.f38588a;
        if (vfVar != null) {
            vfVar.mo37176vf(c9907w);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static final void m40348vf(C9321a c9321a, Dialog dialog, Integer[] numArr) {
        m40349vf(c9321a, dialog, numArr, null);
    }

    /* JADX INFO: renamed from: vf */
    public static final void m40349vf(C9321a c9321a, Dialog dialog, Integer[] numArr, vf vfVar) {
        if (numArr == null || numArr.length <= 0) {
            return;
        }
        C8704a c8704a = new C8704a(c9321a);
        c8704a.f38588a = vfVar;
        for (Integer num : numArr) {
            View viewFindViewById = dialog.findViewById(num.intValue());
            if (viewFindViewById instanceof ListView) {
                ListView listView = (ListView) viewFindViewById;
                listView.setOnItemClickListener(new a(listView.getOnItemClickListener(), c8704a));
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.kur.a$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_EXPECT_BITRATE, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME})
    public static final class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a */
        public final AdapterView.OnItemClickListener f38590a;

        /* JADX INFO: renamed from: vf */
        public final C8704a f38591vf;

        private a(AdapterView.OnItemClickListener onItemClickListener, C8704a c8704a) {
            this.f38591vf = c8704a;
            this.f38590a = onItemClickListener;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            Adapter adapter = adapterView.getAdapter();
            if (adapter != null) {
                Object item = adapter.getItem(i);
                if (item instanceof Function) {
                    this.f38591vf.m40350vf(m40351vf(item));
                }
            }
            AdapterView.OnItemClickListener onItemClickListener = this.f38590a;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i, j);
            }
        }

        /* JADX INFO: renamed from: vf */
        private C9322t m40351vf(Object obj) {
            if (obj == null) {
                return null;
            }
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            for (int i = 0; i < declaredFields.length; i++) {
                try {
                    declaredFields[i].setAccessible(true);
                    Object obj2 = declaredFields[i].get(obj);
                    if (obj2 instanceof C9907w) {
                        return new C9322t(((C9907w) obj2).getId(), ((C9907w) obj2).getName());
                    }
                    continue;
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
            return null;
        }
    }
}
