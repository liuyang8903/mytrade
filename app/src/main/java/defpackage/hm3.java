package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class hm3 extends br3 implements ns3 {
    private static final hm3 zza;
    private int zze;
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private float zzj;
    private double zzk;

    static {
        hm3 hm3Var = new hm3();
        zza = hm3Var;
        br3.u(hm3.class, hm3Var);
    }

    private hm3() {
    }

    public static gm3 C() {
        return (gm3) zza.v();
    }

    static /* synthetic */ void G(hm3 hm3Var, long j) {
        hm3Var.zze |= 1;
        hm3Var.zzf = j;
    }

    static /* synthetic */ void H(hm3 hm3Var, String str) {
        str.getClass();
        hm3Var.zze |= 2;
        hm3Var.zzg = str;
    }

    static /* synthetic */ void I(hm3 hm3Var, String str) {
        str.getClass();
        hm3Var.zze |= 4;
        hm3Var.zzh = str;
    }

    static /* synthetic */ void J(hm3 hm3Var) {
        hm3Var.zze &= -5;
        hm3Var.zzh = zza.zzh;
    }

    static /* synthetic */ void K(hm3 hm3Var, long j) {
        hm3Var.zze |= 8;
        hm3Var.zzi = j;
    }

    static /* synthetic */ void L(hm3 hm3Var) {
        hm3Var.zze &= -9;
        hm3Var.zzi = 0L;
    }

    static /* synthetic */ void M(hm3 hm3Var, double d) {
        hm3Var.zze |= 32;
        hm3Var.zzk = d;
    }

    static /* synthetic */ void N(hm3 hm3Var) {
        hm3Var.zze &= -33;
        hm3Var.zzk = 0.0d;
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

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new hm3();
        }
        wk3 wk3Var = null;
        if (i2 == 4) {
            return new gm3(wk3Var);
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
