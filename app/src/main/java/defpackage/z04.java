package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class z04 extends e74 implements q84 {
    private static final z04 zza;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    static {
        z04 z04Var = new z04();
        zza = z04Var;
        e74.u(z04.class, z04Var);
    }

    private z04() {
    }

    public final String A() {
        return this.zzf;
    }

    public final String B() {
        return this.zzg;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new z04();
        }
        g04 g04Var = null;
        if (i2 == 4) {
            return new y04(g04Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
