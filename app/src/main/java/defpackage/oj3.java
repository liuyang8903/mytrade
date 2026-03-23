package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class oj3 extends br3 implements ns3 {
    private static final oj3 zza;
    private int zze;
    private bk3 zzf;
    private tj3 zzg;
    private boolean zzh;
    private String zzi = "";

    static {
        oj3 oj3Var = new oj3();
        zza = oj3Var;
        br3.u(oj3.class, oj3Var);
    }

    private oj3() {
    }

    public static oj3 A() {
        return zza;
    }

    static /* synthetic */ void E(oj3 oj3Var, String str) {
        oj3Var.zze |= 8;
        oj3Var.zzi = str;
    }

    public final tj3 B() {
        tj3 tj3Var = this.zzg;
        return tj3Var == null ? tj3.A() : tj3Var;
    }

    public final bk3 C() {
        bk3 bk3Var = this.zzf;
        return bk3Var == null ? bk3.B() : bk3Var;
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

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new oj3();
        }
        hj3 hj3Var = null;
        if (i2 == 4) {
            return new nj3(hj3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
