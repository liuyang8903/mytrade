package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a04 extends e74 implements q84 {
    private static final a04 zza;
    private int zze;
    private int zzf;
    private String zzg = "";
    private sz3 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        a04 a04Var = new a04();
        zza = a04Var;
        e74.u(a04.class, a04Var);
    }

    private a04() {
    }

    public static zz3 B() {
        return (zz3) zza.v();
    }

    static /* synthetic */ void E(a04 a04Var, String str) {
        a04Var.zze |= 2;
        a04Var.zzg = str;
    }

    public final sz3 A() {
        sz3 sz3Var = this.zzh;
        return sz3Var == null ? sz3.A() : sz3Var;
    }

    public final String D() {
        return this.zzg;
    }

    public final boolean F() {
        return this.zzi;
    }

    public final boolean G() {
        return this.zzj;
    }

    public final boolean H() {
        return this.zzk;
    }

    public final boolean I() {
        return (this.zze & 1) != 0;
    }

    public final boolean J() {
        return (this.zze & 32) != 0;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new a04();
        }
        lz3 lz3Var = null;
        if (i2 == 4) {
            return new zz3(lz3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzf;
    }
}
