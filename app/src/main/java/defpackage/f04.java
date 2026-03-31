package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class f04 extends e74 implements q84 {
    private static final f04 zza;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private k74 zzi = e74.q();

    static {
        f04 f04Var = new f04();
        zza = f04Var;
        e74.u(f04.class, f04Var);
    }

    private f04() {
    }

    public static f04 B() {
        return zza;
    }

    public final String C() {
        return this.zzg;
    }

    public final List D() {
        return this.zzi;
    }

    public final boolean E() {
        return this.zzh;
    }

    public final boolean F() {
        return (this.zze & 4) != 0;
    }

    public final boolean G() {
        return (this.zze & 2) != 0;
    }

    public final boolean H() {
        return (this.zze & 1) != 0;
    }

    public final int I() {
        int a = e04.a(this.zzf);
        if (a == 0) {
            return 1;
        }
        return a;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", d04.a, "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new f04();
        }
        lz3 lz3Var = null;
        if (i2 == 4) {
            return new b04(lz3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzi.size();
    }
}
