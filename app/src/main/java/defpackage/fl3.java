package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class fl3 extends br3 implements ns3 {
    private static final fl3 zza;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        fl3 fl3Var = new fl3();
        zza = fl3Var;
        br3.u(fl3.class, fl3Var);
    }

    private fl3() {
    }

    public static dl3 B() {
        return (dl3) zza.v();
    }

    static /* synthetic */ void D(fl3 fl3Var, int i) {
        fl3Var.zze |= 1;
        fl3Var.zzf = i;
    }

    static /* synthetic */ void E(fl3 fl3Var, long j) {
        fl3Var.zze |= 2;
        fl3Var.zzg = j;
    }

    public final long A() {
        return this.zzg;
    }

    public final boolean F() {
        return (this.zze & 2) != 0;
    }

    public final boolean G() {
        return (this.zze & 1) != 0;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new fl3();
        }
        wk3 wk3Var = null;
        if (i2 == 4) {
            return new dl3(wk3Var);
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
