package p007cj.mobile.p015wm;

/* JADX INFO: compiled from: StringFogWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public final class dexo implements dexn {
    public dexn dexa;

    public dexo(String str) {
        try {
            this.dexa = (dexn) Class.forName(str).newInstance();
        } catch (ClassNotFoundException unused) {
            throw new IllegalArgumentException("Stringfog implementation class not found: " + str);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Stringfog implementation class access failed: " + e.getMessage());
        } catch (InstantiationException e2) {
            throw new IllegalArgumentException("Stringfog implementation class new instance failed: " + e2.getMessage());
        }
    }

    @Override // p007cj.mobile.p015wm.dexn
    public String decrypt(String str, String str2) {
        dexn dexnVar = this.dexa;
        return dexnVar == null ? str : dexnVar.decrypt(str, str2);
    }

    @Override // p007cj.mobile.p015wm.dexn
    public String encrypt(String str, String str2) {
        dexn dexnVar = this.dexa;
        return dexnVar == null ? str : dexnVar.encrypt(str, str2);
    }

    @Override // p007cj.mobile.p015wm.dexn
    public boolean overflow(String str, String str2) {
        dexn dexnVar = this.dexa;
        return dexnVar != null && dexnVar.overflow(str, str2);
    }
}
