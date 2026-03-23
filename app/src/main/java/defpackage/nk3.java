package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class nk3 extends br3 implements ns3 {
    private static final nk3 zza;
    private int zze;
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    static {
        nk3 nk3Var = new nk3();
        zza = nk3Var;
        br3.u(nk3.class, nk3Var);
    }

    private nk3() {
    }

    static /* synthetic */ void C(nk3 nk3Var, String str) {
        str.getClass();
        nk3Var.zze |= 1;
        nk3Var.zzf = str;
    }

    public final String B() {
        return this.zzf;
    }

    public final boolean D() {
        return this.zzg;
    }

    public final boolean E() {
        return this.zzh;
    }

    public final boolean F() {
        return (this.zze & 2) != 0;
    }

    public final boolean G() {
        return (this.zze & 4) != 0;
    }

    public final boolean H() {
        return (this.zze & 8) != 0;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new nk3();
        }
        ck3 ck3Var = null;
        if (i2 == 4) {
            return new mk3(ck3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzi;
    }
}
