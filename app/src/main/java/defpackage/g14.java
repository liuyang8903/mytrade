package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class g14 extends e74 implements q84 {
    private static final g14 zza;
    private int zze;
    private int zzf;
    private h24 zzg;
    private h24 zzh;
    private boolean zzi;

    static {
        g14 g14Var = new g14();
        zza = g14Var;
        e74.u(g14.class, g14Var);
    }

    private g14() {
    }

    public static f14 A() {
        return (f14) zza.v();
    }

    static /* synthetic */ void E(g14 g14Var, int i) {
        g14Var.zze |= 1;
        g14Var.zzf = i;
    }

    static /* synthetic */ void F(g14 g14Var, h24 h24Var) {
        h24Var.getClass();
        g14Var.zzg = h24Var;
        g14Var.zze |= 2;
    }

    static /* synthetic */ void G(g14 g14Var, h24 h24Var) {
        g14Var.zzh = h24Var;
        g14Var.zze |= 4;
    }

    static /* synthetic */ void H(g14 g14Var, boolean z) {
        g14Var.zze |= 8;
        g14Var.zzi = z;
    }

    public final h24 C() {
        h24 h24Var = this.zzg;
        return h24Var == null ? h24.G() : h24Var;
    }

    public final h24 D() {
        h24 h24Var = this.zzh;
        return h24Var == null ? h24.G() : h24Var;
    }

    public final boolean I() {
        return this.zzi;
    }

    public final boolean J() {
        return (this.zze & 1) != 0;
    }

    public final boolean K() {
        return (this.zze & 8) != 0;
    }

    public final boolean L() {
        return (this.zze & 4) != 0;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new g14();
        }
        a14 a14Var = null;
        if (i2 == 4) {
            return new f14(a14Var);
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
