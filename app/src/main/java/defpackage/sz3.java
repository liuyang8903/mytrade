package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class sz3 extends e74 implements q84 {
    private static final sz3 zza;
    private int zze;
    private f04 zzf;
    private xz3 zzg;
    private boolean zzh;
    private String zzi = "";

    static {
        sz3 sz3Var = new sz3();
        zza = sz3Var;
        e74.u(sz3.class, sz3Var);
    }

    private sz3() {
    }

    public static sz3 A() {
        return zza;
    }

    static /* synthetic */ void E(sz3 sz3Var, String str) {
        sz3Var.zze |= 8;
        sz3Var.zzi = str;
    }

    public final xz3 B() {
        xz3 xz3Var = this.zzg;
        return xz3Var == null ? xz3.A() : xz3Var;
    }

    public final f04 C() {
        f04 f04Var = this.zzf;
        return f04Var == null ? f04.B() : f04Var;
    }

    public final String D() {
        return this.zzi;
    }

    public final boolean F() {
        return this.zzh;
    }

    public final boolean G() {
        return (this.zze & 4) != 0;
    }

    public final boolean H() {
        return (this.zze & 2) != 0;
    }

    public final boolean I() {
        return (this.zze & 8) != 0;
    }

    public final boolean J() {
        return (this.zze & 1) != 0;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new sz3();
        }
        lz3 lz3Var = null;
        if (i2 == 4) {
            return new rz3(lz3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
