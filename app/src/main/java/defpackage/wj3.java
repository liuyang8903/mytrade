package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class wj3 extends br3 implements ns3 {
    private static final wj3 zza;
    private int zze;
    private int zzf;
    private String zzg = "";
    private oj3 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        wj3 wj3Var = new wj3();
        zza = wj3Var;
        br3.u(wj3.class, wj3Var);
    }

    private wj3() {
    }

    public static vj3 B() {
        return (vj3) zza.v();
    }

    static /* synthetic */ void E(wj3 wj3Var, String str) {
        wj3Var.zze |= 2;
        wj3Var.zzg = str;
    }

    public final oj3 A() {
        oj3 oj3Var = this.zzh;
        return oj3Var == null ? oj3.A() : oj3Var;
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

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new wj3();
        }
        hj3 hj3Var = null;
        if (i2 == 4) {
            return new vj3(hj3Var);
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
