package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class l24 extends e74 implements q84 {
    private static final l24 zza;
    private int zze;
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private float zzj;
    private double zzk;

    static {
        l24 l24Var = new l24();
        zza = l24Var;
        e74.u(l24.class, l24Var);
    }

    private l24() {
    }

    public static k24 C() {
        return (k24) zza.v();
    }

    static /* synthetic */ void G(l24 l24Var, long j) {
        l24Var.zze |= 1;
        l24Var.zzf = j;
    }

    static /* synthetic */ void H(l24 l24Var, String str) {
        str.getClass();
        l24Var.zze |= 2;
        l24Var.zzg = str;
    }

    static /* synthetic */ void I(l24 l24Var, String str) {
        str.getClass();
        l24Var.zze |= 4;
        l24Var.zzh = str;
    }

    static /* synthetic */ void J(l24 l24Var) {
        l24Var.zze &= -5;
        l24Var.zzh = zza.zzh;
    }

    static /* synthetic */ void K(l24 l24Var, long j) {
        l24Var.zze |= 8;
        l24Var.zzi = j;
    }

    static /* synthetic */ void L(l24 l24Var) {
        l24Var.zze &= -9;
        l24Var.zzi = 0L;
    }

    static /* synthetic */ void M(l24 l24Var, double d) {
        l24Var.zze |= 32;
        l24Var.zzk = d;
    }

    static /* synthetic */ void N(l24 l24Var) {
        l24Var.zze &= -33;
        l24Var.zzk = 0.0d;
    }

    public final long A() {
        return this.zzi;
    }

    public final long B() {
        return this.zzf;
    }

    public final String E() {
        return this.zzg;
    }

    public final String F() {
        return this.zzh;
    }

    public final boolean O() {
        return (this.zze & 32) != 0;
    }

    public final boolean P() {
        return (this.zze & 8) != 0;
    }

    public final boolean Q() {
        return (this.zze & 1) != 0;
    }

    public final boolean R() {
        return (this.zze & 4) != 0;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new l24();
        }
        a14 a14Var = null;
        if (i2 == 4) {
            return new k24(a14Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final double z() {
        return this.zzk;
    }
}
