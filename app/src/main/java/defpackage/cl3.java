package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class cl3 extends br3 implements ns3 {
    private static final cl3 zza;
    private int zze;
    private int zzf;
    private dm3 zzg;
    private dm3 zzh;
    private boolean zzi;

    static {
        cl3 cl3Var = new cl3();
        zza = cl3Var;
        br3.u(cl3.class, cl3Var);
    }

    private cl3() {
    }

    public static bl3 A() {
        return (bl3) zza.v();
    }

    static /* synthetic */ void E(cl3 cl3Var, int i) {
        cl3Var.zze |= 1;
        cl3Var.zzf = i;
    }

    static /* synthetic */ void F(cl3 cl3Var, dm3 dm3Var) {
        dm3Var.getClass();
        cl3Var.zzg = dm3Var;
        cl3Var.zze |= 2;
    }

    static /* synthetic */ void G(cl3 cl3Var, dm3 dm3Var) {
        cl3Var.zzh = dm3Var;
        cl3Var.zze |= 4;
    }

    static /* synthetic */ void H(cl3 cl3Var, boolean z) {
        cl3Var.zze |= 8;
        cl3Var.zzi = z;
    }

    public final dm3 C() {
        dm3 dm3Var = this.zzg;
        return dm3Var == null ? dm3.G() : dm3Var;
    }

    public final dm3 D() {
        dm3 dm3Var = this.zzh;
        return dm3Var == null ? dm3.G() : dm3Var;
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

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new cl3();
        }
        wk3 wk3Var = null;
        if (i2 == 4) {
            return new bl3(wk3Var);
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
