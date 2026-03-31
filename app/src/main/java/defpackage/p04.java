package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class p04 extends e74 implements q84 {
    private static final p04 zza;
    private int zze;
    private String zzf = "";
    private k74 zzg = e74.q();
    private boolean zzh;

    static {
        p04 p04Var = new p04();
        zza = p04Var;
        e74.u(p04.class, p04Var);
    }

    private p04() {
    }

    public final String A() {
        return this.zzf;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", v04.class, "zzh"});
        }
        if (i2 == 3) {
            return new p04();
        }
        g04 g04Var = null;
        if (i2 == 4) {
            return new h04(g04Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
