package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class s14 extends e74 implements q84 {
    private static final s14 zza;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private e14 zzh;

    static {
        s14 s14Var = new s14();
        zza = s14Var;
        e74.u(s14.class, s14Var);
    }

    private s14() {
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new s14();
        }
        a14 a14Var = null;
        if (i2 == 4) {
            return new r14(a14Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
