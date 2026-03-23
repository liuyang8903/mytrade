package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class tj3 extends br3 implements ns3 {
    private static final tj3 zza;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        tj3 tj3Var = new tj3();
        zza = tj3Var;
        br3.u(tj3.class, tj3Var);
    }

    private tj3() {
    }

    public static tj3 A() {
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
        int a = sj3.a(this.zzf);
        if (a == 0) {
            return 1;
        }
        return a;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", rj3.a, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new tj3();
        }
        hj3 hj3Var = null;
        if (i2 == 4) {
            return new pj3(hj3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
