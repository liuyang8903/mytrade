package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class v04 extends e74 implements q84 {
    private static final v04 zza;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    static {
        v04 v04Var = new v04();
        zza = v04Var;
        e74.u(v04.class, v04Var);
    }

    private v04() {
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
            return new v04();
        }
        g04 g04Var = null;
        if (i2 == 4) {
            return new u04(g04Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
