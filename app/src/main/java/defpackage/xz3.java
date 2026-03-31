package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xz3 extends e74 implements q84 {
    private static final xz3 zza;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        xz3 xz3Var = new xz3();
        zza = xz3Var;
        e74.u(xz3.class, xz3Var);
    }

    private xz3() {
    }

    public static xz3 A() {
        return zza;
    }

    public final String B() {
        return this.zzh;
    }

    public final String C() {
        return this.zzj;
    }

    public final String D() {
        return this.zzi;
    }

    public final boolean E() {
        return this.zzg;
    }

    public final boolean F() {
        return (this.zze & 1) != 0;
    }

    public final boolean G() {
        return (this.zze & 4) != 0;
    }

    public final boolean H() {
        return (this.zze & 2) != 0;
    }

    public final boolean I() {
        return (this.zze & 16) != 0;
    }

    public final boolean J() {
        return (this.zze & 8) != 0;
    }

    public final int K() {
        int a = wz3.a(this.zzf);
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
            return e74.t(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", vz3.a, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new xz3();
        }
        lz3 lz3Var = null;
        if (i2 == 4) {
            return new tz3(lz3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
