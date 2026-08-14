package p007cj.mobile.p015wm.okhttp.adapter;

/* JADX INFO: loaded from: classes.dex */
public interface CallAdapter<T, R> {
    R adapt(Call<T> call, AdapterParam adapterParam);
}
